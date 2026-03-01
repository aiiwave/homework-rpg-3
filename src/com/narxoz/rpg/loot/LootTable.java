package com.narxoz.rpg.loot;

public abstract class LootTable {
    protected String itemName;

    public LootTable(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public abstract LootTable clone();
}