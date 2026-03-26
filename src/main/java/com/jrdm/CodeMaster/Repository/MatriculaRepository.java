package com.jrdm.CodeMaster.Repository;

import com.jrdm.CodeMaster.Entity.MatriculaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<MatriculaEntity, Long> {
    long countByCursoId(Long cursoId);

    boolean existsByEstudianteIdAndCursoId(Long estudianteId, Long cursoId);

    List<MatriculaEntity> findByEstudianteId(Long estudianteId);

    List<MatriculaEntity> findByCursoId(Long cursoId);
}
