package edu.kirkwood.dao.sql;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import edu.kirkwood.model.Monster;
import edu.kirkwood.model.MonsterAbility;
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

    public List<MonsterEntity> findAll() {
        return monsterRepository.findAll();
    }

    /** Saves a new monster with all its stats and traits. */
    @Transactional
    public MonsterEntity save(Monster m) {
        MonsterEntity entity = new MonsterEntity(
                m.getMonsterIndex(), m.getName(), m.getSize(), m.getType(),
                m.getAlignment(), m.getArmorClass(), m.getHitPoints(),
                m.getChallengeRating(), m.getXp(), m.getImageUrl());
        applyDetails(entity, m);
        return monsterRepository.save(entity);
    }

    /** Fills in the extra stats and traits of a monster that is already saved. */
    @Transactional
    public void updateDetails(int monsterId, Monster m) {
        MonsterEntity entity = monsterRepository.findById(monsterId)
                .orElseThrow(() -> new IllegalArgumentException("Monster not found"));
        applyDetails(entity, m);
        monsterRepository.save(entity);
    }

    private void applyDetails(MonsterEntity e, Monster m) {
        e.setHitDice(m.getHitDice());
        e.setProficiencyBonus(m.getProficiencyBonus());
        e.setStrength(m.getStrength());
        e.setDexterity(m.getDexterity());
        e.setConstitution(m.getConstitution());
        e.setIntelligence(m.getIntelligence());
        e.setWisdom(m.getWisdom());
        e.setCharisma(m.getCharisma());
        e.setSpeed(m.getSpeed());
        e.setSenses(m.getSenses());
        e.setLanguages(m.getLanguages());
        e.setDamageVulnerabilities(m.getDamageVulnerabilities());
        e.setDamageResistances(m.getDamageResistances());
        e.setDamageImmunities(m.getDamageImmunities());
        e.setConditionImmunities(m.getConditionImmunities());

        e.getAbilities().clear();
        int order = 0;
        for (MonsterAbility a : m.getAbilities()) {
            e.addAbility(a.getType(), a.getName(), a.getDescription(), order++);
        }
    }
}