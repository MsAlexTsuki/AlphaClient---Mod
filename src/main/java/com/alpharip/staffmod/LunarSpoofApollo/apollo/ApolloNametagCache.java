// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Stores server-provided Apollo nametag lines by target player UUID.
 * Network packet handling and nametag rendering use this cache independently.
 */
public final class ApolloNametagCache {
    private static final ConcurrentMap<UUID, List<String>> NAMETAGS =
            new ConcurrentHashMap<UUID, List<String>>();

    private ApolloNametagCache() {
    }

    public static void put(UUID playerUuid, List<String> adventureJsonLines) {
        if (playerUuid == null || adventureJsonLines == null || adventureJsonLines.isEmpty()) {
            return;
        }

        List<String> copy = new ArrayList<String>(adventureJsonLines.size());
        for (String line : adventureJsonLines) {
            if (line != null && !line.trim().isEmpty()) {
                copy.add(line);
            }
        }

        if (copy.isEmpty()) {
            NAMETAGS.remove(playerUuid);
        } else {
            NAMETAGS.put(playerUuid, Collections.unmodifiableList(copy));
        }
    }

    public static List<String> get(UUID playerUuid) {
        if (playerUuid == null) {
            return Collections.emptyList();
        }

        List<String> lines = NAMETAGS.get(playerUuid);
        return lines == null ? Collections.<String>emptyList() : lines;
    }

    public static void remove(UUID playerUuid) {
        if (playerUuid != null) {
            NAMETAGS.remove(playerUuid);
        }
    }

    public static void clear() {
        NAMETAGS.clear();
    }
}
