// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.lunarclient.apollo.hologram.v1.DisplayHologramMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/** Stores the latest server-provided Apollo holograms by their unique IDs. */
public final class ApolloHologramCache {
    private static final ConcurrentMap<String, DisplayHologramMessage> HOLOGRAMS =
            new ConcurrentHashMap<String, DisplayHologramMessage>();

    private ApolloHologramCache() {
    }

    public static void put(DisplayHologramMessage message) {
        if (message == null || message.getId().isEmpty() || !message.hasLocation()) {
            return;
        }
        HOLOGRAMS.put(message.getId(), message);
    }

    public static void remove(String id) {
        if (id != null && !id.isEmpty()) {
            HOLOGRAMS.remove(id);
        }
    }

    public static List<DisplayHologramMessage> snapshot() {
        return Collections.unmodifiableList(
                new ArrayList<DisplayHologramMessage>(HOLOGRAMS.values())
        );
    }

    public static void clear() {
        HOLOGRAMS.clear();
    }
}
