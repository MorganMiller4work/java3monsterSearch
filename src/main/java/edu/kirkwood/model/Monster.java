package edu.kirkwood.model;

import java.util.ArrayList;
import java.util.List;

/** Clean monster model used by the app (the Json package holds the raw API shapes). */
public class Monster {
    private String monsterIndex;
    private String name;
    private String size;
    private String type;
    private String alignment;
    private int armorClass;
    private int hitPoints;
    private double challengeRating;
    private int xp;
    private String imageUrl;
    private Integer strength;
    private Integer dexterity;
    private Integer constitution;
    private Integer intelligence;
    private Integer wisdom;
    private Integer charisma;
    private Integer proficiencyBonus;
    private String hitDice;
    private String speed;
    private String senses;
    private String languages;
    private String damageVulnerabilities;
    private String damageResistances;
    private String damageImmunities;
    private String conditionImmunities;
    private List<MonsterAbility> abilities = new ArrayList<>();

    public Monster() {
    }

    public String getMonsterIndex() { return monsterIndex; }
    public void setMonsterIndex(String monsterIndex) { this.monsterIndex = monsterIndex; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getAlignment() { return alignment; }
    public void setAlignment(String alignment) { this.alignment = alignment; }

    public int getArmorClass() { return armorClass; }
    public void setArmorClass(int armorClass) { this.armorClass = armorClass; }

    public int getHitPoints() { return hitPoints; }
    public void setHitPoints(int hitPoints) { this.hitPoints = hitPoints; }

    public double getChallengeRating() { return challengeRating; }
    public void setChallengeRating(double challengeRating) { this.challengeRating = challengeRating; }

    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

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

    public Integer getProficiencyBonus() { return proficiencyBonus; }
    public void setProficiencyBonus(Integer proficiencyBonus) { this.proficiencyBonus = proficiencyBonus; }

    public String getHitDice() { return hitDice; }
    public void setHitDice(String hitDice) { this.hitDice = hitDice; }

    public String getSpeed() { return speed; }
    public void setSpeed(String speed) { this.speed = speed; }

    public String getSenses() { return senses; }
    public void setSenses(String senses) { this.senses = senses; }

    public String getLanguages() { return languages; }
    public void setLanguages(String languages) { this.languages = languages; }

    public String getDamageVulnerabilities() { return damageVulnerabilities; }
    public void setDamageVulnerabilities(String damageVulnerabilities) { this.damageVulnerabilities = damageVulnerabilities; }

    public String getDamageResistances() { return damageResistances; }
    public void setDamageResistances(String damageResistances) { this.damageResistances = damageResistances; }

    public String getDamageImmunities() { return damageImmunities; }
    public void setDamageImmunities(String damageImmunities) { this.damageImmunities = damageImmunities; }

    public String getConditionImmunities() { return conditionImmunities; }
    public void setConditionImmunities(String conditionImmunities) { this.conditionImmunities = conditionImmunities; }
    public List<MonsterAbility> getAbilities() { return abilities; }
    public void setAbilities(List<MonsterAbility> abilities) { this.abilities = abilities; }
}