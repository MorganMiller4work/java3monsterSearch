package edu.kirkwood.dao.sql;

	
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.kirkwood.model.sql.MonsterEntity;

/**
 * MonsterRepository: database access for the monsters table.
 * Besides the built-in save/find/delete methods, it declares finders that Spring Data builds
 * from their names: search by part of a name, find by monster_index, find by challenge rating.
 */
public interface MonsterRepository extends JpaRepository<MonsterEntity, Integer> {
    List<MonsterEntity> findByNameContainingIgnoreCase(String name);
    Optional<MonsterEntity> findByMonsterIndex(String monsterIndex);
    List<MonsterEntity> findByChallengeRating(double challengeRating);
}
