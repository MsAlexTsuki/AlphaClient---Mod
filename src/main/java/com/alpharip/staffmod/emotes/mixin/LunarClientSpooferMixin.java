// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.emotes.mixin;

import io.netty.buffer.Unpooled;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.charset.StandardCharsets;

/**
 * Rewrites the legacy Minecraft 1.8.9 client-brand payload so the server
 * receives Lunar Client's registered plugin channel instead of AlphaClient's
 * normal MC|Brand announcement.
 *
 * This only changes the initial brand packet. It does not implement Apollo.
 */
@Mixin(NetworkManager.class)
public abstract class LunarClientSpooferMixin {

    private static final String VANILLA_BRAND_CHANNEL = "MC|Brand";
    private static final String LUNAR_REGISTER_CHANNEL = "REGISTER";
    private static final String LUNAR_PLUGIN_CHANNEL = "Lunar-Client";

    @Inject(
            method = "sendPacket(Lnet/minecraft/network/Packet;)V",
            at = @At("HEAD")
    )
    private void alphaclient$spoofLunarClientBrand(Packet<?> packet, CallbackInfo callbackInfo) {
        if (!(packet instanceof C17PacketCustomPayload)) {
            return;
        }

        C17PacketCustomPayload customPayload = (C17PacketCustomPayload) packet;
        if (!VANILLA_BRAND_CHANNEL.equals(customPayload.getChannelName())) {
            return;
        }

        customPayload.setChannel(LUNAR_REGISTER_CHANNEL);
        customPayload.setData(new PacketBuffer(
                Unpooled.wrappedBuffer(LUNAR_PLUGIN_CHANNEL.getBytes(StandardCharsets.UTF_8))
        ));
    }
}
