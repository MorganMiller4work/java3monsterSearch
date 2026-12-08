package edu.kirkwood.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import edu.kirkwood.dao.MonsterDAO;
import edu.kirkwood.dao.sql.SQLMonsterDAO;
import edu.kirkwood.model.Json.MonsterSearchResult;
import edu.kirkwood.model.Monster;
import edu.kirkwood.model.sql.MonsterEntity;

/**
 * MonsterService: the rules for monster data.
 * Searches the saved monsters, gets one monster (database first, then the API if it is missing
 * or incomplete), imports new monsters from the API, and refreshes older ones with full stats.
 */
@Service
public class MonsterService {

    private final MonsterDAO jsonDAO;
    private final SQLMonsterDAO sqlDAO;

    public MonsterService(MonsterDAO jsonDAO, SQLMonsterDAO sqlDAO) {
        this.jsonDAO = jsonDAO;
        this.sqlDAO = sqlDAO;
    }

    /** Searches YOUR database by name (blank text returns everything), sorted by CR then name. */
    public List<MonsterEntity> search(String text) {
        String needle = (text == null) ? "" : text.trim();
        return sqlDAO.search(needle).stream()
                .sorted(Comparator.comparingDouble(MonsterEntity::getChallengeRating)
                        .thenComparing(MonsterEntity::getName))
                .toList();
    }

    /** Database first; if it isn't there, fetch from the API and save it. */
    public Optional<MonsterEntity> getMonster(String index) throws IOException {
    Optional<MonsterEntity> cached = sqlDAO.findByIndex(index);
    if (cached.isPresent()) {
        MonsterEntity entity = cached.get();
        if (entity.getStrength() == null) {
            Optional<Monster> fetched = jsonDAO.getMonsterByIndex(index);
            if (fetched.isPresent()) {
                sqlDAO.updateDetails(entity.getId(), fetched.get());
                return sqlDAO.findByIndex(index);
            }
        }
        return cached;
    }
    Optional<Monster> fetched = jsonDAO.getMonsterByIndex(index);
    if (fetched.isEmpty()) {
        return Optional.empty();
    }
    return Optional.of(sqlDAO.save(fetched.get()));
}

    /** Imports monsters from the API that are not in the database yet. */
    public String importMonsters(int limit) throws IOException {
        int added = 0;
        List<String> failed = new ArrayList<>();

        for (MonsterSearchResult r : jsonDAO.getMonsterList()) {
            if (added >= limit) break;
            if (sqlDAO.findByIndex(r.getIndex()).isPresent()) continue;

            try {
                Optional<Monster> monster = jsonDAO.getMonsterByIndex(r.getIndex());
                if (monster.isPresent()) {
                    sqlDAO.save(monster.get());
                    added++;
                }
            } catch (Exception e) {
                System.err.println("Import failed for " + r.getIndex() + ": " + e.getMessage());
                failed.add(r.getIndex());
            }
        }
        return "Imported " + added + " new monsters. Failed: " + (failed.isEmpty() ? "none" : failed);
    }

    /**
     * Fills in stats and actions for monsters imported before those were stored.
     * A monster counts as "not refreshed" while its proficiency bonus is 0.
     */
    public String refreshMonsters(int limit) {
        int updated = 0;
        List<String> failed = new ArrayList<>();

        for (MonsterEntity e : sqlDAO.findAll()) {
            if (updated >= limit) break;
            if (e.getProficiencyBonus() > 0) continue;

            try {
                Optional<Monster> monster = jsonDAO.getMonsterByIndex(e.getMonsterIndex());
                if (monster.isPresent()) {
                    sqlDAO.updateDetails(e.getId(), monster.get());
                    updated++;
                }
            } catch (Exception ex) {
                System.err.println("Refresh failed for " + e.getMonsterIndex() + ": " + ex.getMessage());
                failed.add(e.getMonsterIndex());
            }
        }
        return "Refreshed " + updated + " monsters. Failed: " + (failed.isEmpty() ? "none" : failed);
    }
}