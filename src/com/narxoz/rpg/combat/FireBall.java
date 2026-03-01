package com.narxoz.rpg.combat;

public class FireBall implements Ability {
    @Override
    public String getName() {
        return "Отты шар";
    }

    @Override
    public String use() {
        return "Отты шар лақтырылды!";
    }
}