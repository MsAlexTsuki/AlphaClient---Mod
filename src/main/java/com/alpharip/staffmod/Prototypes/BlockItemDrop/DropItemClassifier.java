package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.Locale;

/**
 * Provides a conservative registry-ID heuristic for prototype demonstrations.
 * Production item categories must be supplied by the Minecraft item adapter.
 */
public final class DropItemClassifier {
    public DropItemCategory classify(String itemId) {
        if (itemId == null || itemId.trim().isEmpty()) {
            return DropItemCategory.OTHER;
        }

        String id = itemId.toLowerCase(Locale.ROOT);
        if (containsAny(id, "sword", "bow", "crossbow")) {
            return DropItemCategory.WEAPON;
        }
        if (containsAny(id, "pickaxe", "axe", "shovel", "hoe")) {
            return DropItemCategory.TOOL;
        }
        if (containsAny(id, "helmet", "chestplate", "leggings", "boots")) {
            return DropItemCategory.ARMOR;
        }
        if (containsAny(id, "food", "apple", "bread", "beef", "pork", "chicken")) {
            return DropItemCategory.FOOD;
        }
        if (id.contains("potion")) {
            return DropItemCategory.POTION;
        }
        if (containsAny(id, "ore", "ingot", "gem")) {
            return DropItemCategory.RESOURCE;
        }
        if (containsAny(id, "stone", "dirt", "planks", "cobblestone")) {
            return DropItemCategory.BLOCK;
        }
        return DropItemCategory.ITEM;
    }

    private boolean containsAny(String value, String... fragments) {
        for (String fragment : fragments) {
            if (value.contains(fragment)) {
                return true;
            }
        }
        return false;
    }
}
