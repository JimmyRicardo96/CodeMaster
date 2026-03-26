package com.jrdm.CodeMaster.Repository;

import com.jrdm.CodeMaster.Entity.PersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<PersonaEntity, Long> {
}
