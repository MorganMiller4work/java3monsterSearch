package edu.kirkwood.model.sql;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JPA entity mapped to the encounters table.
 */
@Entity
@Table(name = "encounters")
public class EncounterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "encounter_id")
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(name = "party_size", nullable = false)
    private int partySize;

    @Column(name = "party_level", nullable = false)
    private int partyLevel;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "encounter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EncounterMonsterEntity> monsters = new ArrayList<>();

    protected EncounterEntity() {
    }

    public EncounterEntity(String name, int partySize, int partyLevel, String notes) {
        this.name = name;
        this.partySize = partySize;
        this.partyLevel = partyLevel;
        this.notes = notes;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public int getPartySize() { return partySize; }
    public int getPartyLevel() { return partyLevel; }
    public String getNotes() { return notes; }
    public List<EncounterMonsterEntity> getMonsters() { return monsters; }

    public void setName(String name) { this.name = name; }
    public void setPartySize(int partySize) { this.partySize = partySize; }
    public void setPartyLevel(int partyLevel) { this.partyLevel = partyLevel; }
    public void setNotes(String notes) { this.notes = notes; }

    public void addMonster(MonsterEntity monster, int quantity) {
        monsters.add(new EncounterMonsterEntity(this, monster, quantity));
    }
}
