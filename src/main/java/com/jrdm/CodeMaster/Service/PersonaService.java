package com.jrdm.CodeMaster.Service;

import com.jrdm.CodeMaster.Entity.PersonaEntity;
import com.jrdm.CodeMaster.Repository.PersonaRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public PersonaEntity addPersona(PersonaEntity persona) {
        return personaRepository.save(persona);
    }


}
