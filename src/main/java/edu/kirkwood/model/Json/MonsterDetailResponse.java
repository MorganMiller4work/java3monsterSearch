package edu.kirkwood.model.Json;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** The full monster record from /api/2014/monsters/{index}. Unknown fields are ignored. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class MonsterDetailResponse {
    private String index;

    private String name;

    private String size;

    private String type;

    private String alignment;

    @JsonProperty("armor_class")
    private List<ArmorClass> armorClass;

    @JsonProperty("hit_points")
    private int hitPoints;

    @JsonProperty("challenge_rating")
    private double challengeRating;

    private int xp;

    private String image;

    private Integer strength;

    private Integer dexterity;

    private Integer constitution;

    private Integer intelligence;

    private Integer wisdom;

    private Integer charisma;

    private Map<String, Object> speed;

    private Map<String, Object> senses;

    private String languages;

    @JsonProperty("proficiency_bonus")
    private Integer proficiencyBonus;

    @JsonProperty("hit_dice")
    private String hitDice;

    @JsonProperty("damage_vulnerabilities")
    private List<String> damageVulnerabilities;

    @JsonProperty("damage_resistances")
    private List<String> damageResistances;

    @JsonProperty("damage_immunities")
    private List<String> damageImmunities;

    @JsonProperty("condition_immunities")
    private List<Map<String, Object>> conditionImmunities;

    @JsonProperty("special_abilities")
    private List<AbilityResponse> specialAbilities;

    private List<AbilityResponse> actions;

    private List<AbilityResponse> reactions;

    @JsonProperty("legendary_actions")
    private List<AbilityResponse> legendaryActions;

    public MonsterDetailResponse() {
    }

    public String getIndex() { return index; }
    public void setIndex(String index) { this.index = index; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getAlignment() { return alignment; }
    public void setAlignment(String alignment) { this.alignment = alignment; }

    public List<ArmorClass> getArmorClass() { return armorClass; }
    public void setArmorClass(List<ArmorClass> armorClass) { this.armorClass = armorClass; }

    public int getHitPoints() { return hitPoints; }
    public void setHitPoints(int hitPoints) { this.hitPoints = hitPoints; }

    public double getChallengeRating() { return challengeRating; }
    public void setChallengeRating(double challengeRating) { this.challengeRating = challengeRating; }

    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Integer getStrength() { return strength; }
    public void setStrength(Integer strength) { this.strength = strength; }

    public Integer getDexterity() { return dexterity; }
    public void setDexterity(Integer dexterity) { this.dexterity = dexterity; }

    public Integer getConstitution() { return constitution; }
    public void setConstitution(Integer constitution) { this.constitution = constitution; }

    public Integer getIntelligence() { return intelligence; }
    public void setIntelligence(Integer intelligence) { this.intelligence = intelligence; }

    public Integer getWisdom() { return wisdom; }
    public void setWisdom(Integer wisdom) { this.wisdom = wisdom; }

    public Integer getCharisma() { return charisma; }
    public void setCharisma(Integer charisma) { this.charisma = charisma; }

    public Map<String, Object> getSpeed() { return speed; }
    public void setSpeed(Map<String, Object> speed) { this.speed = speed; }

    public Map<String, Object> getSenses() { return senses; }
    public void setSenses(Map<String, Object> senses) { this.senses = senses; }

    public String getLanguages() { return languages; }
    public void setLanguages(String languages) { this.languages = languages; }

    public Integer getProficiencyBonus() { return proficiencyBonus; }
    public void setProficiencyBonus(Integer proficiencyBonus) { this.proficiencyBonus = proficiencyBonus; }

    public String getHitDice() { return hitDice; }
    public void setHitDice(String hitDice) { this.hitDice = hitDice; }

    public List<String> getDamageVulnerabilities() { return damageVulnerabilities; }
    public void setDamageVulnerabilities(List<String> damageVulnerabilities) { this.damageVulnerabilities = damageVulnerabilities; }

    public List<String> getDamageResistances() { return damageResistances; }
    public void setDamageResistances(List<String> damageResistances) { this.damageResistances = damageResistances; }

    public List<String> getDamageImmunities() { return damageImmunities; }
    public void setDamageImmunities(List<String> damageImmunities) { this.damageImmunities = damageImmunities; }

    public List<Map<String, Object>> getConditionImmunities() { return conditionImmunities; }
    public void setConditionImmunities(List<Map<String, Object>> conditionImmunities) { this.conditionImmunities = conditionImmunities; }

    public List<AbilityResponse> getSpecialAbilities() { return specialAbilities; }
    public void setSpecialAbilities(List<AbilityResponse> specialAbilities) { this.specialAbilities = specialAbilities; }

    public List<AbilityResponse> getActions() { return actions; }
    public void setActions(List<AbilityResponse> actions) { this.actions = actions; }

    public List<AbilityResponse> getReactions() { return reactions; }
    public void setReactions(List<AbilityResponse> reactions) { this.reactions = reactions; }

    public List<AbilityResponse> getLegendaryActions() { return legendaryActions; }
    public void setLegendaryActions(List<AbilityResponse> legendaryActions) { this.legendaryActions = legendaryActions; }
}