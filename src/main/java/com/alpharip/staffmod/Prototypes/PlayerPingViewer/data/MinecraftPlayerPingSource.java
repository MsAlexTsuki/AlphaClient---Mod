package com.alpharip.staffmod.Prototypes.PlayerPingViewer.data;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic.PlayerNameSanitizer;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.PlayerPing;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import java.util.*;
/** Reads the current client tab-list data; sends no packets. */
public final class MinecraftPlayerPingSource implements PlayerPingSource {
    public PingSnapshot read() {
        NetHandlerPlayClient handler=Minecraft.getMinecraft().getNetHandler();
        if(handler==null) return PingSnapshot.disconnected();
        List<PlayerPing> players=new ArrayList<PlayerPing>();
        for(NetworkPlayerInfo info:handler.getPlayerInfoMap()) {
            if(info==null) continue;
            GameProfile profile=info.getGameProfile();
            if(profile==null) continue;
            String name=PlayerNameSanitizer.clean(profile.getName());
            if(!name.isEmpty()) players.add(new PlayerPing(profile.getId(),name,info.getResponseTime()));
        }
        return PingSnapshot.of(players);
    }
}
