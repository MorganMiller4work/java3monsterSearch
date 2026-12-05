package edu.kirkwood.model.sql;

import jakarta.persistence.*;

/**
 * JPA entity mapped to the encounter_monsters table.
 */
@Entity
@Table(name = "encounter_monsters")
public class EncounterMonsterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "encounter_monster_id")
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "encounter_id")
    private EncounterEntity encounter;

    @ManyToOne(optional = false)
    @JoinColumn(name = "monster_id")
    private MonsterEntity monster;

    @Column(nullable = false)
    private int quantity;

    protected EncounterMonsterEntity() {
    }

    public EncounterMonsterEntity(EncounterEntity encounter, MonsterEntity monster, int quantity) {
        this.encounter = encounter;
        this.monster = monster;
        this.quantity = quantity;
    }

    public Integer getId() { return id; }
    public EncounterEntity getEncounter() { return encounter; }
    public MonsterEntity getMonster() { return monster; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}