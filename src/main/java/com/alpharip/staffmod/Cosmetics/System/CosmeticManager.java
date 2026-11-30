package com.alpharip.staffmod.Cosmetics.System;

import java.io.File;
import java.io.IOException;

/**
 * Coordinates the registry, local ownership/equip data and persistence.
 *
 * Rendering, store purchases and remote account synchronization are intentionally
 * separate integration layers and are not activated by this foundation.
 */
public final class CosmeticManager {
    private final CosmeticRegistry registry;
    private final File profileFile;
    private CosmeticPlayerData playerData;

    public CosmeticManager(File profileFile) {
        if (profileFile == null) throw new IllegalArgumentException("Cosmetic profile file cannot be null.");
        this.profileFile = profileFile;
        this.registry = new CosmeticRegistry();
        this.playerData = CosmeticStorage.load(profileFile);
        removeUnknownOrInvalidSelections();
    }

    public CosmeticRegistry getRegistry() { return registry; }
    public synchronized CosmeticPlayerData getPlayerData() { return playerData; }

    public synchronized void register(CosmeticDefinition definition) {
        registry.register(definition);
        removeUnknownOrInvalidSelections();
    }

    /** Adds ownership to the local profile. Store/payment verification is not performed here. */
    public synchronized boolean grant(String cosmeticId) {
        CosmeticDefinition definition = registry.get(cosmeticId);
        if (definition == null) return false;
        boolean changed = playerData.addOwned(definition.getId());
        if (changed) save();
        return changed;
    }

    public synchronized boolean revoke(String cosmeticId) {
        boolean changed = playerData.removeOwned(cosmeticId);
        if (changed) save();
        return changed;
    }

    public synchronized boolean equip(String cosmeticId) {
        CosmeticDefinition definition = registry.get(cosmeticId);
        if (definition == null || !playerData.equip(definition)) return false;
        save();
        return true;
    }

    public synchronized void unequip(CosmeticType type) {
        if (type == null || playerData.getEquippedId(type) == null) return;
        playerData.unequip(type);
        save();
    }

    public synchronized CosmeticDefinition getEquipped(CosmeticType type) {
        String id = playerData.getEquippedId(type);
        return id == null ? null : registry.get(id);
    }

    public synchronized void reload() {
        playerData = CosmeticStorage.load(profileFile);
        removeUnknownOrInvalidSelections();
    }

    public synchronized void save() {
        try {
            CosmeticStorage.save(profileFile, playerData);
        } catch (IOException exception) {
            java.lang.System.err.println("[AlphaClient] Could not save cosmetic profile: " + exception.getMessage());
        }
    }

    private void removeUnknownOrInvalidSelections() {
        for (CosmeticType type : CosmeticType.values()) {
            String equippedId = playerData.getEquippedId(type);
            if (equippedId == null) continue;
            CosmeticDefinition definition = registry.get(equippedId);
            if (definition == null || definition.getType() != type || !playerData.owns(equippedId)) {
                playerData.unequip(type);
            }
        }
    }
}
