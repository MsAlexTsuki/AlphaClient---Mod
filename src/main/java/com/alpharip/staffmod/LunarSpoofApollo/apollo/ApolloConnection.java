// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;

/**
 * Opens the lightweight Apollo plugin channel for the current connection.
 *
 * The server detects this registration through Minecraft's REGISTER channel
 * and can then send Apollo module configuration and module packets.
 */
public final class ApolloConnection {
    public static final String APOLLO_CHANNEL = "lunar:apollo";
    private static final String REGISTER_CHANNEL = "REGISTER";

    private ApolloConnection() {
    }

    public static void register(NetworkManager networkManager) {
        if (networkManager == null) {
            return;
        }

        PacketBuffer registration = new PacketBuffer(
                Unpooled.copiedBuffer(APOLLO_CHANNEL, CharsetUtil.UTF_8)
        );
        networkManager.sendPacket(
                new C17PacketCustomPayload(REGISTER_CHANNEL, registration)
        );
    }
}
