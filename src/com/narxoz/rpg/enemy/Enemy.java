package com.narxoz.rpg.enemy;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.loot.LootTable;

public abstract class Enemy {
    protected String name;
    protected int health;
    protected Ability ability;
    protected LootTable loot;

    public Enemy(String name, int health, Ability ability, LootTable loot) {
        this.name = name;
        this.health = health;
        this.ability = ability;
        this.loot = loot;
    }

    // ДОБАВЬ ЭТОТ МЕТОД:
    public String getName() {
        return this.name;
    }

    public LootTable getLoot() {
        return this.loot;
    }

    public abstract void attack();
    public abstract Enemy clone();
}