// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoofApollo.apollo;

import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.nametag.v1.OverrideNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagMessage;
import com.lunarclient.apollo.nametag.v1.ResetNametagsMessage;
import io.netty.buffer.ByteBuf;
import java.util.UUID;

/**
 * Decodes Apollo's protobuf envelope and handles only nametag module messages.
 * Other Apollo modules remain untouched and are not mixed into this feature.
 */
public final class ApolloPacketHandler {
    private static boolean parseErrorLogged;

    private ApolloPacketHandler() {
    }

    public static void handle(ByteBuf payload) {
        if (payload == null || !payload.isReadable()) {
            return;
        }

        byte[] bytes = new byte[payload.readableBytes()];
        payload.getBytes(payload.readerIndex(), bytes);

        try {
            Any message = Any.parseFrom(bytes);

            if (message.is(OverrideNametagMessage.class)) {
                handleOverride(message.unpack(OverrideNametagMessage.class));
            } else if (message.is(ResetNametagMessage.class)) {
                handleReset(message.unpack(ResetNametagMessage.class));
            } else if (message.is(ResetNametagsMessage.class)) {
                ApolloNametagCache.clear();
            }
        } catch (InvalidProtocolBufferException exception) {
            if (!parseErrorLogged) {
                parseErrorLogged = true;
                System.err.println("[AlphaClient] Could not decode an Apollo protobuf packet.");
                exception.printStackTrace();
            }
        }
    }

    private static void handleOverride(OverrideNametagMessage message) {
        UUID playerUuid = toJavaUuid(message.getPlayerUuid());
        ApolloNametagCache.put(playerUuid, message.getAdventureJsonLinesList());
    }

    private static void handleReset(ResetNametagMessage message) {
        ApolloNametagCache.remove(toJavaUuid(message.getPlayerUuid()));
    }

    private static UUID toJavaUuid(Uuid uuid) {
        return new UUID(uuid.getHigh64(), uuid.getLow64());
    }
}
