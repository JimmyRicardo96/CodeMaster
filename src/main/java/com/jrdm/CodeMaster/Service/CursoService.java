package com.jrdm.CodeMaster.Service;

import com.jrdm.CodeMaster.Repository.CursoRepository;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;


    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }
}
