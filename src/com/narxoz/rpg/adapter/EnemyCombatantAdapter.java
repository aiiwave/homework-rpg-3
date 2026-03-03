package com.narxoz.rpg.adapter;

import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.combat.Ability;

public class EnemyCombatantAdapter implements Ability {
    private Enemy enemy;

    public EnemyCombatantAdapter(Enemy enemy) {
        this.enemy = enemy;
    }

    @Override
    public String getName() {
        return "Жау: " + enemy.getName();
    }

    @Override
    public String use() {
        enemy.attack();
        return enemy.getName() + " өз қабілетін қолданды!";
    }
}