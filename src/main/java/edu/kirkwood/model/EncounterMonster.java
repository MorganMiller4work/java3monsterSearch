package edu.kirkwood.model;

public class EncounterMonster {
    private int encounterId;
    private String monsterIndex; 
    private int quantity;
    private Monster monster; 

    public EncounterMonster() {
    }

    public int getEncounterId() { return encounterId; }
    public String getMonsterIndex() { return monsterIndex; }
    public int getQuantity() { return quantity; }
    public Monster getMonster() { return monster; }

    public void setEncounterId(int encounterId) { this.encounterId = encounterId; }
    public void setMonsterIndex(String monsterIndex) { this.monsterIndex = monsterIndex; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setMonster(Monster monster) { this.monster = monster; }

}
