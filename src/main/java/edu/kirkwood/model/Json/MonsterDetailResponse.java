package edu.kirkwood.model.Json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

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

    public MonsterDetailResponse(){}

    public String getIndex() {
        return index;
    }
    public void setIndex(String index) {
        this.index = index;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getAlignment() {
        return alignment;
    }
    public void setAlignment(String alignment) {
        this.alignment = alignment;
    }
    public List<ArmorClass> getArmorClass() {
        return armorClass;
    }
    public void setArmorClass(List<ArmorClass> armorClass) {
        this.armorClass = armorClass;
    }
    public int getHitPoints() {
        return hitPoints;
    }
    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }
    public double getChallengeRating() {
        return challengeRating;
    }
    public void setChallengeRating(double challengeRating) {
        this.challengeRating = challengeRating;
    }
    public int getXp() {
        return xp;
    }
    public void setXp(int xp) {
        this.xp = xp;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
}
