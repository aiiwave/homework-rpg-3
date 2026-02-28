package com.narxoz.rpg.enemy;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.loot.LootTable;

public class DragonBoss extends Enemy {
    public DragonBoss(String name, int health, Ability ability, LootTable loot) {
        super(name, health, ability, loot);
    }

    @Override
    public void attack() {
        System.out.println("Азулы айдаһар " + name + " от шашуда! Денсаулығы: " + health);
        if (ability != null) {
            System.out.println("Қолданылған әдіс: " + ability.getName());
        }
    }

    @Override
    public Enemy clone() {
        return new DragonBoss(this.name, this.health, this.ability, this.loot);
    }
}