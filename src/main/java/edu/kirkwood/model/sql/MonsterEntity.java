package edu.kirkwood.model.sql;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

/**
 * JPA entity mapped to the monsters table. Caches data from the D&D 5e API.
 */
@Entity
@Table(name = "monsters")
public class MonsterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "monster_id")
    private Integer id;

    @Column(name = "monster_index", nullable = false, unique = true)
    private String monsterIndex;

    @Column(nullable = false)
    private String name;

    @Column(name = "monster_size")
    private String size;

    @Column(name = "monster_type")
    private String type;

    private String alignment;

    @Column(name = "armor_class")
    private int armorClass;

    @Column(name = "hit_points")
    private int hitPoints;

    @Column(name = "challenge_rating", nullable = false)
    private double challengeRating;

    private int xp;

    @Column(name = "image_url")
    private String imageUrl;

    private Integer strength;

    private Integer dexterity;

    private Integer constitution;

    private Integer intelligence;

    private Integer wisdom;

    private Integer charisma;

    @Column(name = "proficiency_bonus")
    private Integer proficiencyBonus;

    @Column(name = "hit_dice")
    private String hitDice;

    @Column(columnDefinition = "TEXT")
    private String speed;

    @Column(columnDefinition = "TEXT")
    private String senses;

    @Column(columnDefinition = "TEXT")
    private String languages;

    @Column(name = "damage_vulnerabilities", columnDefinition = "TEXT")
    private String damageVulnerabilities;

    @Column(name = "damage_resistances", columnDefinition = "TEXT")
    private String damageResistances;

    @Column(name = "damage_immunities", columnDefinition = "TEXT")
    private String damageImmunities;

    @Column(name = "condition_immunities", columnDefinition = "TEXT")
    private String conditionImmunities;

    @OneToMany(mappedBy = "monster", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    private List<MonsterAbilityEntity> abilities = new ArrayList<>();

    public MonsterEntity() {
    }

    public MonsterEntity(String monsterIndex, String name, String size, String type,
                         String alignment, int armorClass, int hitPoints,
                         double challengeRating, int xp, String imageUrl) {
        this.monsterIndex = monsterIndex;
        this.name = name;
        this.size = size;
        this.type = type;
        this.alignment = alignment;
        this.armorClass = armorClass;
        this.hitPoints = hitPoints;
        this.challengeRating = challengeRating;
        this.xp = xp;
        this.imageUrl = imageUrl;
    }

    public Integer getId() { return id; }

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

    public List<MonsterAbilityEntity> getAbilities() { return abilities; }

    public void addAbility(String abilityType, String name, String description, int sortOrder) {
        abilities.add(new MonsterAbilityEntity(this, abilityType, name, description, sortOrder));
    }

    // ---- Helpers used by the monster page (not stored in the database) ----

    private static String modifier(Integer score) {
        if (score == null) {
            return "";
        }
        int mod = Math.floorDiv(score - 10, 2);
        return (mod >= 0 ? "+" : "") + mod;
    }

    public String getStrengthModifier() { return modifier(strength); }
    public String getDexterityModifier() { return modifier(dexterity); }
    public String getConstitutionModifier() { return modifier(constitution); }
    public String getIntelligenceModifier() { return modifier(intelligence); }
    public String getWisdomModifier() { return modifier(wisdom); }
    public String getCharismaModifier() { return modifier(charisma); }

    private List<MonsterAbilityEntity> ofType(String abilityType) {
        return abilities.stream().filter(a -> abilityType.equals(a.getAbilityType())).toList();
    }

    public List<MonsterAbilityEntity> getSpecialAbilities() { return ofType("SPECIAL"); }
    public List<MonsterAbilityEntity> getActions() { return ofType("ACTION"); }
    public List<MonsterAbilityEntity> getReactions() { return ofType("REACTION"); }
    public List<MonsterAbilityEntity> getLegendaryActions() { return ofType("LEGENDARY"); }
}