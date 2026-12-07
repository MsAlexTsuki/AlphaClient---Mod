// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoof.apollo.mixin;

import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloConnection;
import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloHologramCache;
import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloNametagCache;
import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloWaypointCache;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.S01PacketJoinGame;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Starts the isolated Apollo channel registration for each server session. */
@Mixin(NetHandlerPlayClient.class)
public abstract class ApolloConnectionMixin {
    @Shadow
    @Final
    private NetworkManager netManager;

    @Inject(
            method = "handleJoinGame(Lnet/minecraft/network/play/server/S01PacketJoinGame;)V",
            at = @At("TAIL")
    )
    private void alphaclient$registerApolloChannel(S01PacketJoinGame packet, CallbackInfo callbackInfo) {
        ApolloNametagCache.clear();
        ApolloHologramCache.clear();
        ApolloWaypointCache.clearAll();
        ApolloConnection.register(netManager);
    }
}
