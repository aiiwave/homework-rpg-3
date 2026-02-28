package com.narxoz.rpg.factory;

import com.narxoz.rpg.hero.Character;

public interface CharacterFactory {
    Character createCharacter(String name);
}