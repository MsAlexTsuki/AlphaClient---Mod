// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.emotes.mixin;

import io.netty.buffer.Unpooled;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Rewrites the outgoing Minecraft 1.8.9 client-brand packet to use
 * Lunar Client's documented MC|Brand format.
 *
 * This changes only the brand packet. It does not implement Apollo or
 * make AlphaClient an actual Lunar Client installation.
 */
@Mixin(NetworkManager.class)
public abstract class LunarClientSpooferMixin {

    private static final String VANILLA_BRAND_CHANNEL = "MC|Brand";
    private static final String LUNAR_BRAND = "lunarclient:v2.12.0-2349";

    @ModifyVariable(
            method = "sendPacket(Lnet/minecraft/network/Packet;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private Packet<?> alphaclient$spoofLunarClientBrand(Packet<?> packet) {
        if (!(packet instanceof C17PacketCustomPayload)) {
            return packet;
        }

        C17PacketCustomPayload customPayload = (C17PacketCustomPayload) packet;
        if (!VANILLA_BRAND_CHANNEL.equals(customPayload.getChannelName())) {
            return packet;
        }

        PacketBuffer lunarBrandPayload = new PacketBuffer(Unpooled.buffer());
        lunarBrandPayload.writeString(LUNAR_BRAND);

        return new C17PacketCustomPayload(VANILLA_BRAND_CHANNEL, lunarBrandPayload);
    }
}
