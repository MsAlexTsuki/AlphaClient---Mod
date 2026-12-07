// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoof.apollo.mixin;

import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloConnection;
import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloPacketHandler;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Receives Apollo protobuf messages without touching other plugin channels. */
@Mixin(NetHandlerPlayClient.class)
public abstract class ApolloPacketMixin {
    @Inject(
            method = "handleCustomPayload(Lnet/minecraft/network/play/server/S3FPacketCustomPayload;)V",
            at = @At("HEAD")
    )
    private void alphaclient$receiveApolloPacket(S3FPacketCustomPayload packet, CallbackInfo callbackInfo) {
        if (packet != null && ApolloConnection.APOLLO_CHANNEL.equals(packet.getChannelName())) {
            ApolloPacketHandler.handle(packet.getBufferData());
        }
    }
}
