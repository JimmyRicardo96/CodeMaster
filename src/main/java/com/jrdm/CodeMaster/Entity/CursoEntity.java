package com.jrdm.CodeMaster.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="curso")
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String curso;
    private String descripcion;
    private Integer cupoMaximo = 20;


    @OneToOne
    @JoinColumn(name = "docente_id", unique = true)
    private DocenteEntity docente;

    @JsonIgnore
    @OneToMany(mappedBy = "curso")
    private List<MatriculaEntity> matricula;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(Integer cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public DocenteEntity getDocente() {
        return docente;
    }

    public void setDocente(DocenteEntity docente) {
        this.docente = docente;
    }

    public List<MatriculaEntity> getMatriculas() {
        return matricula;
    }

    public void setMatriculas(List<MatriculaEntity> matriculas) {
        this.matricula = matriculas;
    }
}
