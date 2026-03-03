package com.narxoz.rpg.hero;

public interface Hero {
    String getName();
    int getHealth();
    void receiveDamage(int amount);
    boolean isAlive();
}