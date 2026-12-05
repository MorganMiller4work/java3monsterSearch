package edu.kirkwood.dao.sql;

	
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.kirkwood.model.sql.MonsterEntity;

public interface MonsterRepository extends JpaRepository<MonsterEntity, Integer> {
    List<MonsterEntity> findByNameContainingIgnoreCase(String name);
    Optional<MonsterEntity> findByMonsterIndex(String monsterIndex);
    List<MonsterEntity> findByChallengeRating(double challengeRating);
}
