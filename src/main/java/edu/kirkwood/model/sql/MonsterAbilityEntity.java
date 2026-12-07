package edu.kirkwood.model.sql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * JPA entity mapped to the monster_abilities table.
 * abilityType is one of SPECIAL, ACTION, REACTION or LEGENDARY.
 */

@Entity
@Table(name = "monster_abilities")
public class MonsterAbilityEntity {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ability_id")
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "monster_id")
    private MonsterEntity monster;

    @Column(name = "ability_type", nullable = false)
    private String abilityType;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    protected MonsterAbilityEntity() {
    }

    public MonsterAbilityEntity(MonsterEntity monster, String abilityType, String name,
                                String description, int sortOrder) {
        this.monster = monster;
        this.abilityType = abilityType;
        this.name = name;
        this.description = description;
        this.sortOrder = sortOrder;
    }

    public Integer getId() { return id; }
    public MonsterEntity getMonster() { return monster; }
    public String getAbilityType() { return abilityType; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getSortOrder() { return sortOrder; }
}
