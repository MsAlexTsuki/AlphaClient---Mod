package com.alpharip.staffmod.Cosmetics.System;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/**
 * Loads and updates the Cosmetics profile owned by one authenticated Alpha Account.
 * Ownership is read-only in the client; equipped selections are written through
 * the account-scoped Supabase methods and protected again by database RLS.
 */
public final class CosmeticAccountService {
    private final String accountId;
    private final CosmeticRegistry registry;
    private CosmeticPlayerData loadedData;

    public CosmeticAccountService(CosmeticRegistry registry) {
        if (registry == null) throw new IllegalArgumentException("Cosmetic registry cannot be null.");
        String signedInUserId = SupabaseCommunityService.getSignedInUserId();
        if (signedInUserId == null || signedInUserId.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account before opening Cosmetics.");
        }
        this.accountId = signedInUserId;
        this.registry = registry;
    }

    public String getAccountId() {
        return accountId;
    }

    /** Fetches ownership and equipped selections from the account's cloud profile. */
    public synchronized CosmeticPlayerData load() throws Exception {
        requireCurrentAccount();

        JsonArray ownershipRows = SupabaseCommunityService.getMyCosmeticOwnership(accountId);
        JsonArray equippedRows = SupabaseCommunityService.getMyEquippedCosmetics(accountId);
        requireCurrentAccount();

        CosmeticPlayerData data = new CosmeticPlayerData();

        // Founder receives every cosmetic registered by this client build without
        // creating ownership rows or granting this privilege to Owner.
        if (SupabaseCommunityService.isSignedInFounder()) {
            for (CosmeticDefinition definition : registry.getAll()) {
                data.addOwned(definition.getId());
            }
        }

        for (JsonElement element : ownershipRows) {
            if (element == null || !element.isJsonObject()) continue;
            JsonElement idElement = element.getAsJsonObject().get("cosmetic_id");
            if (idElement == null || idElement.isJsonNull()) continue;
            String storedId = idElement.getAsString();
            if (storedId != null && !storedId.trim().isEmpty()) {
                data.addOwned(toClientCosmeticId(storedId));
            }
        }

        Map<CosmeticType, String> equipped = new EnumMap<CosmeticType, String>(CosmeticType.class);
        for (JsonElement element : equippedRows) {
            if (element == null || !element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            JsonElement typeElement = row.get("cosmetic_type");
            JsonElement idElement = row.get("cosmetic_id");
            if (typeElement == null || typeElement.isJsonNull()
                    || idElement == null || idElement.isJsonNull()) continue;

            CosmeticType type;
            try {
                type = CosmeticType.valueOf(typeElement.getAsString().trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException invalidType) {
                continue;
            }

            String storedId = idElement.getAsString();
            String id = toClientCosmeticId(storedId);
            CosmeticDefinition definition = registry.get(id);
            if (definition != null && definition.getType() == type && data.owns(definition.getId())) {
                equipped.put(type, definition.getId());
            }
        }

        data.restoreEquipped(equipped);
        loadedData = data;
        return data;
    }

    /** Saves an equip selection only after confirming the item belongs to this Alpha Account. */
    public synchronized boolean equip(CosmeticPlayerData data, String cosmeticId) throws Exception {
        requireLoadedData(data);
        CosmeticDefinition definition = registry.get(cosmeticId);
        if (definition == null || !data.owns(definition.getId())) return false;

        SupabaseCommunityService.equipMyCosmetic(accountId, definition.getType().name(),
                toStoredCosmeticId(definition));
        return data.equip(definition);
    }

    /** Removes the equipped item for one type from the cloud profile. */
    public synchronized void unequip(CosmeticPlayerData data, CosmeticType type) throws Exception {
        requireLoadedData(data);
        if (type == null) throw new IllegalArgumentException("Cosmetic type cannot be null.");

        SupabaseCommunityService.unequipMyCosmetic(accountId, type.name());
        data.unequip(type);
    }

    /**
     * The Store keeps its own item IDs in cosmetic_ownership. The client uses
     * short built-in emote IDs internally, so translate only those two IDs at
     * the account boundary rather than creating duplicate ownership rows.
     */
    private static String toClientCosmeticId(String storedId) {
        String id = storedId == null ? "" : storedId.trim().toLowerCase(Locale.ROOT);
        if ("emote_fly".equals(id)) return "fly";
        if ("emote_wave".equals(id)) return "wave";
        return id;
    }

    private static String toStoredCosmeticId(CosmeticDefinition definition) {
        if (definition == null || definition.getType() != CosmeticType.EMOTE) {
            return definition == null ? "" : definition.getId();
        }
        String id = definition.getId().trim().toLowerCase(Locale.ROOT);
        if ("fly".equals(id)) return "emote_fly";
        if ("wave".equals(id)) return "emote_wave";
        return definition.getId();
    }

    private void requireLoadedData(CosmeticPlayerData data) {
        requireCurrentAccount();
        if (data == null || data != loadedData) {
            throw new IllegalStateException("Reload this Alpha Account's Cosmetics profile before changing equipment.");
        }
    }

    private void requireCurrentAccount() {
        String currentId = SupabaseCommunityService.getSignedInUserId();
        if (currentId == null || !accountId.equals(currentId)) {
            throw new IllegalStateException("The active Alpha Account changed. Reload the Cosmetics profile.");
        }
    }
}
