package com.jrdm.CodeMaster.Controller;

import com.jrdm.CodeMaster.Entity.PersonaEntity;
import com.jrdm.CodeMaster.Service.PersonaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/persona")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @PostMapping
    public ResponseEntity<PersonaEntity> addUser(@RequestBody PersonaEntity persona) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(personaService.addPersona(persona));
    }


}
