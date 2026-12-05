package edu.kirkwood.model;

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

    public Monster() {}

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
}
