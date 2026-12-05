package edu.kirkwood.model.sql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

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
    private double challengeRating;       // 0.125, 0.25, 0.5, 1, 2...

    private int xp;

    @Column(name = "image_url")
    private String imageUrl;

    protected MonsterEntity() {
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
    public String getName() { return name; }
    public String getSize() { return size; }
    public String getType() { return type; }
    public String getAlignment() { return alignment; }
    public int getArmorClass() { return armorClass; }
    public int getHitPoints() { return hitPoints; }
    public double getChallengeRating() { return challengeRating; }
    public int getXp() { return xp; }
    public String getImageUrl() { return imageUrl; }

}
