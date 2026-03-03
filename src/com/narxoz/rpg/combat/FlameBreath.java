package com.narxoz.rpg.combat;

public class FlameBreath implements Ability {
    @Override
    public String getName() {
        return "Жалынды тыныс";
    }

    @Override
    public String use() {
        return "Айдаһардың жалынды тынысы бәрін өртеп жатыр!";
    }
}