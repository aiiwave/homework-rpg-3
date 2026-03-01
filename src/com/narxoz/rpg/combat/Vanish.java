package com.narxoz.rpg.combat;

public class Vanish implements Ability {
    @Override
    public String getName() {
        return "Көзге көрінбеу";
    }

    @Override
    public String use() {
        return "Батыр көзден ғайып болып, шабуылдан құтылды!";
    }
}