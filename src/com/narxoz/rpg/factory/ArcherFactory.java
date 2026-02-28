package com.narxoz.rpg.factory;

import com.narxoz.rpg.hero.Archer;
import com.narxoz.rpg.hero.Character;

public class ArcherFactory implements CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Archer(name);
    }
}