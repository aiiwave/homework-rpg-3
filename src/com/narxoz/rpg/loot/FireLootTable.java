package com.narxoz.rpg.loot;

public class FireLootTable extends LootTable {
    public FireLootTable() {
        super("Отты кристалл");
    }

    @Override
    public LootTable clone() {
        return new FireLootTable();
    }
}