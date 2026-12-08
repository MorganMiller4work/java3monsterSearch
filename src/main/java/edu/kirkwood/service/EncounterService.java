package edu.kirkwood.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.kirkwood.dao.sql.EncounterRepository;
import edu.kirkwood.model.sql.EncounterEntity;
import edu.kirkwood.model.sql.EncounterMonsterEntity;
import edu.kirkwood.model.sql.MonsterEntity;

/**
 * EncounterService: the rules for encounters.
 * Creates encounters (keeping party size and level in range), adds a monster (raising the
 * quantity if it is already there), removes monsters, deletes encounters, and reads the XP
 * totals and difficulty from the encounter_summary view in the database.
 */
@Service
public class EncounterService {

    private final EncounterRepository encounterRepository;
    private final MonsterService monsterService;
    private final JdbcTemplate jdbc;

    public EncounterService(EncounterRepository encounterRepository,
                            MonsterService monsterService,
                            JdbcTemplate jdbc) {
        this.encounterRepository = encounterRepository;
        this.monsterService = monsterService;
        this.jdbc = jdbc;
    }

    public List<EncounterEntity> list() {
        return encounterRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public Optional<EncounterEntity> get(int id) {
        return encounterRepository.findById(id);
    }

    @Transactional
    public EncounterEntity create(String name, int partySize, int partyLevel, String notes) {
        String cleanName = (name == null || name.isBlank()) ? "Untitled encounter" : name.trim();
        int size = Math.max(1, Math.min(partySize, 20));
        int level = Math.max(1, Math.min(partyLevel, 20));
        return encounterRepository.save(new EncounterEntity(cleanName, size, level, notes));
    }

    /** Adds a monster; if it is already in the encounter, raises its quantity instead. */
    @Transactional
    public void addMonster(int encounterId, String monsterIndex, int quantity) throws IOException {
        EncounterEntity encounter = encounterRepository.findById(encounterId)
                .orElseThrow(() -> new IllegalArgumentException("Encounter not found"));
        MonsterEntity monster = monsterService.getMonster(monsterIndex)
                .orElseThrow(() -> new IllegalArgumentException("Monster not found"));
        int qty = Math.max(1, quantity);

        for (EncounterMonsterEntity em : encounter.getMonsters()) {
            if (em.getMonster().getId().equals(monster.getId())) {
                em.setQuantity(em.getQuantity() + qty);
                return;
            }
        }
        encounter.addMonster(monster, qty);
    }

    @Transactional
    public void removeMonster(int encounterId, int encounterMonsterId) {
        encounterRepository.findById(encounterId).ifPresent(e ->
                e.getMonsters().removeIf(em -> em.getId() != null && em.getId() == encounterMonsterId));
    }

    @Transactional
    public void delete(int id) {
        encounterRepository.deleteById(id);
    }

    /** Totals and difficulty, calculated by the encounter_summary view in your database. */
    public Map<String, Object> summary(int encounterId) {
        return jdbc.queryForMap(
                "SELECT monster_count, total_xp, adjusted_xp, difficulty "
                + "FROM encounter_summary WHERE encounter_id = ?", encounterId);
    }

    public List<Map<String, Object>> listSummaries() {
        return jdbc.queryForList(
                "SELECT encounter_id, name, party_size, party_level, monster_count, total_xp, difficulty "
                + "FROM encounter_summary ORDER BY encounter_id DESC");
    }
}
