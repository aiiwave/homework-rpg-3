package com.narxoz.rpg.factory;

import com.narxoz.rpg.hero.Character;
import com.narxoz.rpg.hero.Warrior;

public class WarriorFactory implements CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Warrior(name);
    }
}