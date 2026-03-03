package com.narxoz.rpg;

import com.narxoz.rpg.hero.*;
import com.narxoz.rpg.enemy.*;
import com.narxoz.rpg.prototype.*;
import com.narxoz.rpg.combat.*;
import com.narxoz.rpg.loot.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ұлы Дала Жолдары шайқасы ===");

        EnemyRegistry registry = new EnemyRegistry();

        Enemy wolfPrototype = new GoblinMinion(
                "Көк Бөрі",
                150,
                new FlameBreath(),
                new FireLootTable()
        );

        Enemy shadowPrototype = new GoblinMinion(
                "Қара Көлеңке",
                100,
                new ShadowStrike(),
                new ShadowLootTable()
        );

        registry.addPrototype("wolf", wolfPrototype);
        registry.addPrototype("shadow", shadowPrototype);

        // Кейіпкерлердің есімдерін жаңарту
        com.narxoz.rpg.hero.Character warrior = new Warrior("Ер Төстік");
        com.narxoz.rpg.hero.Character mage = new Mage("Сиқыршы Адам");

        System.out.println("\n--- Сіздің жасағыңыз: ---");
        warrior.displayStats();
        mage.displayStats();

        System.out.println("\n--- Шайқас алаңы ---");

        Enemy enemy1 = registry.getPrototype("wolf");
        Enemy enemy2 = registry.getPrototype("shadow");

        if (enemy1 != null) {
            enemy1.attack();
            System.out.println(warrior.getName() + " шабуылға шықты: " + warrior.useSpecialAbility());
            if (enemy1.getLoot() != null) {
                System.out.println("Жеңіс! Табылған олжа: " + enemy1.getLoot().getItemName());
            }
        }

        System.out.println("---------------------------");

        if (enemy2 != null) {
            enemy2.attack();
            System.out.println(mage.getName() + " тылсым күшін қолданды: " + mage.useSpecialAbility());
            if (enemy2.getLoot() != null) {
                System.out.println("Жеңіс! Табылған олжа: " + enemy2.getLoot().getItemName());
            }
        }

        System.out.println("\n=== Ойын аяқталды. ===");
    }
}