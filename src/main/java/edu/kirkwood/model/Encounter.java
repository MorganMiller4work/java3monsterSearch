package edu.kirkwood.model;

import java.util.ArrayList;
import java.util.List;

public class Encounter {
    private int encounterId;
    private String name;
    private int partySize;
    private int partyLevel;
    private String notes;
    private List<EncounterMonster> monsters = new ArrayList<>();

    public Encounter() {
    }

    public int getEncounterId() { return encounterId; }
    public String getName() { return name; }
    public int getPartySize() { return partySize; }
    public int getPartyLevel() { return partyLevel; }
    public String getNotes() { return notes; }
    public List<EncounterMonster> getMonsters() { return monsters; }

    public void setEncounterId(int encounterId) { this.encounterId = encounterId; }
    public void setName(String name) { this.name = name; }
    public void setPartySize(int partySize) { this.partySize = partySize; }
    public void setPartyLevel(int partyLevel) { this.partyLevel = partyLevel; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setMonsters(List<EncounterMonster> monsters) { this.monsters = monsters; }

    // Handy calculation for your pages
    public int getTotalXp() {
        int total = 0;
        for (EncounterMonster em : monsters) {
            if (em.getMonster() != null) {
                total += em.getMonster().getXp() * em.getQuantity();
            }
        }
        return total;
    }

}
