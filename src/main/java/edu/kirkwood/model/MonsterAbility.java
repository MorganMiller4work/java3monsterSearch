package edu.kirkwood.model;

/** A special ability, action, reaction or legendary action of a monster. */
public class MonsterAbility {
    public static final String SPECIAL = "SPECIAL";
    public static final String ACTION = "ACTION";
    public static final String REACTION = "REACTION";
    public static final String LEGENDARY = "LEGENDARY";

    private String type;
    private String name;
    private String description;
    private int sortOrder;

    public MonsterAbility() {
    }

    public MonsterAbility(String type, String name, String description, int sortOrder) {
        this.type = type;
        this.name = name;
        this.description = description;
        this.sortOrder = sortOrder;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }
}