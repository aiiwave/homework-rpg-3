package com.narxoz.rpg.loot;

public class ShadowLootTable extends LootTable {
    public ShadowLootTable() {
        super("Көлеңке мәні");
    }

    @Override
    public LootTable clone() {
        return new ShadowLootTable();
    }
}