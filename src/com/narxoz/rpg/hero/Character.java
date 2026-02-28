package com.narxoz.rpg.hero;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;

public abstract class Character implements Hero {
    protected String name;
    protected int health, mana, strength, intelligence;
    protected Weapon weapon;
    protected Armor armor;

    public Character(String name) {
        this.name = name;
    }

    public void setWeapon(Weapon weapon) { this.weapon = weapon; }
    public void setArmor(Armor armor) { this.armor = armor; }

    public abstract void displayStats();
    public abstract String useSpecialAbility();
    public abstract String getCharacterClass();

    @Override public String getName() { return name; }
    @Override public int getHealth() { return health; }
    @Override public boolean isAlive() { return health > 0; }

    @Override
    public void receiveDamage(int amount) {
        this.health -= amount;
        if (this.health < 0) this.health = 0;
    }

    public int getPower() {
        return Math.max(strength, intelligence);
    }
}