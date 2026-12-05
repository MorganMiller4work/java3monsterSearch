package edu.kirkwood.dao;

import edu.kirkwood.model.Json.MonsterSearchResult;
import edu.kirkwood.model.Monster;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface MonsterDAO {
    List<MonsterSearchResult> getMonsterList() throws IOException;
    Optional<Monster> getMonsterByIndex(String index) throws IOException;
    List<Monster> getMonstersByChallengeRating(double challengeRating) throws IOException;
}
