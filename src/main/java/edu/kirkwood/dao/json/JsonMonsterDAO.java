package edu.kirkwood.dao.json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.databind.ObjectMapper;

import edu.kirkwood.dao.MonsterDAO;
import edu.kirkwood.model.Json.AbilityResponse;
import edu.kirkwood.model.Json.MonsterDetailResponse;
import edu.kirkwood.model.Json.MonsterListResponse;
import edu.kirkwood.model.Json.MonsterSearchResult;
import edu.kirkwood.model.Monster;
import edu.kirkwood.model.MonsterAbility;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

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
        String cr = (challengeRating == Math.floor(challengeRating))
                ? String.valueOf((int) challengeRating)
                : String.valueOf(challengeRating);

        String body = get(apiURL + "/monsters?challenge_rating=" + cr);
        List<Monster> monsters = new ArrayList<>();
        if (body == null) {
            return monsters;
        }
        MonsterListResponse response = mapper.readValue(body, MonsterListResponse.class);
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
        m.setHitDice(r.getHitDice());
        m.setChallengeRating(r.getChallengeRating());
        m.setProficiencyBonus(r.getProficiencyBonus());
        m.setXp(r.getXp());
        m.setImageUrl(r.getImage() == null ? null : imageBaseURL + r.getImage());

        m.setStrength(r.getStrength());
        m.setDexterity(r.getDexterity());
        m.setConstitution(r.getConstitution());
        m.setIntelligence(r.getIntelligence());
        m.setWisdom(r.getWisdom());
        m.setCharisma(r.getCharisma());

        m.setSpeed(flatten(r.getSpeed()));
        m.setSenses(flatten(r.getSenses()));
        m.setLanguages(blankToNull(r.getLanguages()));

        m.setDamageVulnerabilities(joinList(r.getDamageVulnerabilities()));
        m.setDamageResistances(joinList(r.getDamageResistances()));
        m.setDamageImmunities(joinList(r.getDamageImmunities()));
        m.setConditionImmunities(flattenConditionImmunities(r.getConditionImmunities()));

        addAbilities(m, "SPECIAL", r.getSpecialAbilities());
        addAbilities(m, "ACTION", r.getActions());
        addAbilities(m, "LEGENDARY", r.getLegendaryActions());
        addAbilities(m, "REACTION", r.getReactions());
        return m;
    }

    private void addAbilities(Monster m, String type, List<AbilityResponse> items) {
        if (items == null) {
            return;
        }
        int order = m.getAbilities().size();
        for (AbilityResponse a : items) {
            if (a.getName() != null) {
                m.getAbilities().add(new MonsterAbility(type, a.getName(), a.getDesc(), order++));
            }
        }
    }

    /** {"walk":"50 ft.","fly":"60 ft."} becomes "walk 50 ft., fly 60 ft." (null if empty). */
    private String flatten(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, Object> e : map.entrySet()) {
            String key = e.getKey().replace('_', ' ');
            Object value = e.getValue();
            if (value instanceof Boolean flag) {
                if (flag) {
                    parts.add(key);          // e.g. "hover"
                }
            } else {
                parts.add(key + " " + value);
            }
        }
        return parts.isEmpty() ? null : String.join(", ", parts);
    }

    private String joinList(List<String> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return String.join(", ", items);
    }

    private String flattenConditionImmunities(List<Map<String, Object>> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Map<String, Object> item : items) {
            Object name = item.get("name");
            if (name != null) {
                names.add(String.valueOf(name));
            }
        }
        return names.isEmpty() ? null : String.join(", ", names);
    }

    private String blankToNull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}