package edu.kirkwood.dao.sql;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.kirkwood.model.sql.EncounterEntity;

public interface EncounterRepository extends JpaRepository<EncounterEntity, Integer> {
}
