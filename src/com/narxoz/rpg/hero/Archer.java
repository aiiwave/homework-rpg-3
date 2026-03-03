package com.narxoz.rpg.hero;

public class Archer extends Character {
    public Archer(String name) {
        super(name);
        this.health = 100;
        this.strength = 50;
        this.intelligence = 40;
    }

    @Override
    public void displayStats() {
        System.out.println("Мерген: " + name + " | HP: " + health + " | Ептілік: " + strength);
    }

    @Override
    public String useSpecialAbility() {
        return "Дәл көздеу!";
    }

    @Override
    public String getCharacterClass() {
        return "Мерген";
    }
}