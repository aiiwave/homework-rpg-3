package com.narxoz.rpg.loot;

public class IceLootTable extends LootTable {
    public IceLootTable() {
        super("Мұзды сфера");
    }

    @Override
    public LootTable clone() {
        return new IceLootTable();
    }
}