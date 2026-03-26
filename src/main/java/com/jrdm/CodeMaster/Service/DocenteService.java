package com.jrdm.CodeMaster.Service;

import com.jrdm.CodeMaster.Repository.DocenteRepository;
import org.springframework.stereotype.Service;

@Service
public class DocenteService {

    private final DocenteRepository docenteRepository;

    public DocenteService(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;

    }
}
