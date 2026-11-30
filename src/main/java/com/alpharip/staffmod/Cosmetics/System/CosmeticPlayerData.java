package com.alpharip.staffmod.Cosmetics.System;

import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** Ownership and equipped selections for one locally stored cosmetic profile. */
public final class CosmeticPlayerData {
    private final Set<String> ownedCosmeticIds = new LinkedHashSet<String>();
    private final Map<CosmeticType, String> equippedByType = new EnumMap<CosmeticType, String>(CosmeticType.class);

    public synchronized boolean owns(String cosmeticId) {
        return cosmeticId != null && ownedCosmeticIds.contains(normalizeId(cosmeticId));
    }

    public synchronized boolean addOwned(String cosmeticId) {
        if (cosmeticId == null || cosmeticId.trim().isEmpty()) throw new IllegalArgumentException("Cosmetic id cannot be empty.");
        return ownedCosmeticIds.add(normalizeId(cosmeticId));
    }

    public synchronized boolean removeOwned(String cosmeticId) {
        if (cosmeticId == null) return false;
        String id = normalizeId(cosmeticId);
        boolean removed = ownedCosmeticIds.remove(id);
        if (removed) {
            for (CosmeticType type : CosmeticType.values()) {
                if (id.equals(equippedByType.get(type))) equippedByType.remove(type);
            }
        }
        return removed;
    }

    public synchronized boolean equip(CosmeticDefinition definition) {
        if (definition == null || !owns(definition.getId())) return false;
        equippedByType.put(definition.getType(), definition.getId());
        return true;
    }

    public synchronized void unequip(CosmeticType type) {
        if (type != null) equippedByType.remove(type);
    }

    public synchronized String getEquippedId(CosmeticType type) {
        return type == null ? null : equippedByType.get(type);
    }

    public synchronized Set<String> getOwnedCosmeticIds() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(ownedCosmeticIds));
    }

    public synchronized Map<CosmeticType, String> getEquippedByType() {
        return Collections.unmodifiableMap(new EnumMap<CosmeticType, String>(equippedByType));
    }

    synchronized void restoreOwned(Iterable<String> ids) {
        ownedCosmeticIds.clear();
        if (ids != null) for (String id : ids) {
            if (id != null && !id.trim().isEmpty()) ownedCosmeticIds.add(normalizeId(id));
        }
    }

    synchronized void restoreEquipped(Map<CosmeticType, String> equipped) {
        equippedByType.clear();
        if (equipped != null) equippedByType.putAll(equipped);
    }

    private static String normalizeId(String id) {
        return id.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
