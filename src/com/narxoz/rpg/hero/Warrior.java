package com.narxoz.rpg.hero;

public class Warrior extends Character {
    public Warrior(String name) {
        super(name);
        this.health = 150;
        this.strength = 80;
        this.intelligence = 10;
    }

    @Override
    public void displayStats() {
        System.out.println("Жауынгер: " + name + " | HP: " + health + " | Күші: " + strength);
    }

    @Override
    public String useSpecialAbility() {
        return "Жойқын соққы!";
    }

    @Override
    public String getCharacterClass() {
        return "Жауынгер";
    }
}