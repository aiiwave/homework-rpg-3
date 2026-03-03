package com.narxoz.rpg.enemy;

import com.narxoz.rpg.combat.Ability;
import com.narxoz.rpg.loot.LootTable;

public class GoblinMinion extends Enemy {
    public GoblinMinion(String name, int health, Ability ability, LootTable loot) {
        super(name, health, ability, loot);
    }

    @Override
    public void attack() {
        System.out.println(name + " айлакерлікпен шабуылдауда! Денсаулығы: " + health);
        if (ability != null) {
            System.out.println("Қолданылған әдіс: " + ability.getName());
        }
    }

    @Override
    public Enemy clone() {
        return new GoblinMinion(this.name, this.health, this.ability, this.loot);
    }
}