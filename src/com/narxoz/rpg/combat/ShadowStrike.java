package com.narxoz.rpg.combat;

public class ShadowStrike implements Ability {
    @Override
    public String getName() {
        return "Көлеңке соққысы";
    }

    @Override
    public String use() {
        return "Қара көлеңке күтпеген жерден соққы берді!";
    }
}