package edu.kirkwood.dao.sql;

	
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import edu.kirkwood.model.Monster;
import edu.kirkwood.model.sql.MonsterEntity;

@Component
public class SQLMonsterDAO {

    private final MonsterRepository monsterRepository;

    public SQLMonsterDAO(MonsterRepository monsterRepository) {
        this.monsterRepository = monsterRepository;
    }

    public List<MonsterEntity> search(String name) {
        return monsterRepository.findByNameContainingIgnoreCase(name);
    }

    public Optional<MonsterEntity> findByIndex(String monsterIndex) {
        return monsterRepository.findByMonsterIndex(monsterIndex);
    }

    public List<MonsterEntity> findByChallengeRating(double challengeRating) {
        return monsterRepository.findByChallengeRating(challengeRating);
    }

    public MonsterEntity save(Monster m) {
        MonsterEntity entity = new MonsterEntity(
                m.getMonsterIndex(), m.getName(), m.getSize(), m.getType(),
                m.getAlignment(), m.getArmorClass(), m.getHitPoints(),
                m.getChallengeRating(), m.getXp(), m.getImageUrl());
        return monsterRepository.save(entity);
    }
}
