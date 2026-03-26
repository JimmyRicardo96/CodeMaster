package com.jrdm.CodeMaster.Controller;

import com.jrdm.CodeMaster.Entity.MatriculaEntity;
import com.jrdm.CodeMaster.Service.MatriculaService;
import com.jrdm.CodeMaster.Dto.MatriculaRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @PostMapping
    public ResponseEntity<MatriculaEntity> registrar(@RequestBody MatriculaRequest request) {
        MatriculaEntity nuevaMatricula = matriculaService.registrar(
                request.getEstudianteId(),
                request.getCursoId()
        );
        return new ResponseEntity<>(nuevaMatricula, HttpStatus.CREATED);
    }

    @GetMapping
    public List<MatriculaEntity> listar() {
        return matriculaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatriculaEntity> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(matriculaService.obtenerPorId(id));
    }

    @GetMapping("/curso/{cursoId}")
    public List<MatriculaEntity> listarPorCurso(@PathVariable Long cursoId) {
        return matriculaService.listarPorCurso(cursoId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        matriculaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}