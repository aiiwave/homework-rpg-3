package com.narxoz.rpg.enemy;

public interface EnemyActions {
    String getTitle();
    int getDamage();
    void applyDamage(int amount);
    boolean isDefeated();
}