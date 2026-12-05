package edu.kirkwood.dao.json;

	
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.kirkwood.model.Json.MonsterDetailResponse;
import edu.kirkwood.model.Json.MonsterListResponse;
import edu.kirkwood.model.Json.MonsterSearchResult;
import edu.kirkwood.model.Monster;
import edu.kirkwood.dao.MonsterDAO;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class JsonMonsterDAO implements MonsterDAO {
    private final String apiURL;        // e.g. https://www.dnd5eapi.co/api/2014
    private final String imageBaseURL;  // e.g. https://www.dnd5eapi.co
    private final OkHttpClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    public JsonMonsterDAO(String apiURL, String imageBaseURL) {
        this.apiURL = apiURL;
        this.imageBaseURL = imageBaseURL;
        this.client = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build();
    }

    @Override
    public List<MonsterSearchResult> getMonsterList() throws IOException {
        String body = get(apiURL + "/monsters");
        if (body == null) {
            return new ArrayList<>();
        }
        MonsterListResponse response = mapper.readValue(body, MonsterListResponse.class);
        return response.getResults();
    }

    @Override
    public Optional<Monster> getMonsterByIndex(String index) throws IOException {
        String body = get(apiURL + "/monsters/" + index);
        if (body == null) {
            return Optional.empty();   // 404: no monster with that index
        }
        MonsterDetailResponse detail = mapper.readValue(body, MonsterDetailResponse.class);
        return Optional.of(toMonster(detail));
    }

    @Override
    public List<Monster> getMonstersByChallengeRating(double challengeRating) throws IOException {
        // Whole numbers must be sent as "1", not "1.0"
        String cr = (challengeRating == Math.floor(challengeRating))
                ? String.valueOf((int) challengeRating)
                : String.valueOf(challengeRating);

        String body = get(apiURL + "/monsters?challenge_rating=" + cr);
        List<Monster> monsters = new ArrayList<>();
        if (body == null) {
            return monsters;
        }
        MonsterListResponse response = mapper.readValue(body, MonsterListResponse.class);

        // The list only has index/name/url, so fetch full details for each
        for (MonsterSearchResult result : response.getResults()) {
            getMonsterByIndex(result.getIndex()).ifPresent(monsters::add);
        }
        return monsters;
    }

    /** Makes a GET request. Returns the body, or null on 404. */
    private String get(String url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.code() == 404) {
                return null;
            }
            if (!response.isSuccessful()) {
                throw new IOException("D&D API returned HTTP " + response.code() + " for " + url);
            }
            return response.body().string();
        }
    }

    /** Converts the raw API shape into your clean Monster model. */
    private Monster toMonster(MonsterDetailResponse r) {
        Monster m = new Monster();
        m.setMonsterIndex(r.getIndex());
        m.setName(r.getName());
        m.setSize(r.getSize());
        m.setType(r.getType());
        m.setAlignment(r.getAlignment());
        m.setArmorClass(r.getArmorClass() == null || r.getArmorClass().isEmpty()
                ? 0 : r.getArmorClass().get(0).getValue());
        m.setHitPoints(r.getHitPoints());
        m.setChallengeRating(r.getChallengeRating());
        m.setXp(r.getXp());
        m.setImageUrl(r.getImage() == null ? null : imageBaseURL + r.getImage());
        return m;
    }
}
