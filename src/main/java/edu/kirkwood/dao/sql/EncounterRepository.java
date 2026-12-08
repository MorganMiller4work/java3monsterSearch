package edu.kirkwood.dao.sql;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.kirkwood.model.sql.EncounterEntity;

/**
 * EncounterRepository: database access for the encounters table.
 * Spring Data writes the code for save, findById, findAll, deleteById and more,
 * so no SQL is needed here.
 */
public interface EncounterRepository extends JpaRepository<EncounterEntity, Integer> {
}
