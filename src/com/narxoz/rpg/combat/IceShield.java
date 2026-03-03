package com.narxoz.rpg.combat;

public class IceShield implements Ability {
    @Override
    public String getName() {
        return "Мұзды қалқан";
    }

    @Override
    public String use() {
        return "Мұзды қалқан батырды соққыдан қорғауда!";
    }
}