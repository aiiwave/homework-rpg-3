package com.narxoz.rpg.factory;

import com.narxoz.rpg.hero.Character;
import com.narxoz.rpg.hero.Mage;

public class MageFactory implements CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Mage(name);
    }
}