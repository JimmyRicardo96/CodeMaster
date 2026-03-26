package com.jrdm.CodeMaster.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="estudiante")
public class EstudianteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "persona_id", unique = true)
    private PersonaEntity persona;

    @JsonIgnore
    @OneToMany(mappedBy = "estudiante")
    private List<MatriculaEntity> matricula;

    public List<MatriculaEntity> getMatricula() {
        return matricula;
    }

    public void setMatricula(List<MatriculaEntity> matricula) {
        this.matricula = matricula;
    }

    public PersonaEntity getPersona() {
        return persona;
    }

    public void setPersona(PersonaEntity persona) {
        this.persona = persona;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
