package com.jrdm.CodeMaster.Service;

import com.jrdm.CodeMaster.Entity.CursoEntity;
import com.jrdm.CodeMaster.Entity.EstudianteEntity;
import com.jrdm.CodeMaster.Entity.MatriculaEntity;
import com.jrdm.CodeMaster.Repository.CursoRepository;
import com.jrdm.CodeMaster.Repository.EstudianteRepository;
import com.jrdm.CodeMaster.Repository.MatriculaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Transactional
    public MatriculaEntity registrar(Long estudianteId, Long cursoId) {
        EstudianteEntity estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Estudiante no encontrado con ID: " + estudianteId
                ));

        CursoEntity curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Curso no encontrado con ID: " + cursoId
                ));

        long inscritos = matriculaRepository.countByCursoId(cursoId);
        if (inscritos >= curso.getCupoMaximo()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cupo agotado: El curso ya tiene " + curso.getCupoMaximo() + " estudiantes."
            );
        }

        if (matriculaRepository.existsByEstudianteIdAndCursoId(estudianteId, cursoId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El estudiante ya se encuentra registrado en este curso."
            );
        }

        MatriculaEntity matricula = new MatriculaEntity();
        matricula.setEstudiante(estudiante);
        matricula.setCurso(curso);
        matricula.setFechaMatricula(LocalDate.now());

        return matriculaRepository.save(matricula);
    }

    public List<MatriculaEntity> listarTodas() {
        return matriculaRepository.findAll();
    }

    public MatriculaEntity obtenerPorId(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Matrícula no encontrada con ID: " + id
                ));
    }

    public List<MatriculaEntity> listarPorEstudiante(Long estudianteId) {
        if (!estudianteRepository.existsById(estudianteId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Estudiante no encontrado con ID: " + estudianteId
            );
        }
        return matriculaRepository.findByEstudianteId(estudianteId);
    }

    public List<MatriculaEntity> listarPorCurso(Long cursoId) {
        if (!cursoRepository.existsById(cursoId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Curso no encontrado con ID: " + cursoId
            );
        }
        return matriculaRepository.findByCursoId(cursoId);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Matrícula no encontrada con ID: " + id
            );
        }
        matriculaRepository.deleteById(id);
    }
}