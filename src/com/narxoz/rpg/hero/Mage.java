package com.narxoz.rpg.hero;

public class Mage extends Character {
    public Mage(String name) {
        super(name);
        this.health = 80;
        this.strength = 10;
        this.intelligence = 100;
    }

    @Override
    public void displayStats() {
        System.out.println("Сиқыршы: " + name + " | HP: " + health + " | Парасат: " + intelligence);
    }

    @Override
    public String useSpecialAbility() {
        return "Отты шар!";
    }

    @Override
    public String getCharacterClass() {
        return "Сиқыршы";
    }
}