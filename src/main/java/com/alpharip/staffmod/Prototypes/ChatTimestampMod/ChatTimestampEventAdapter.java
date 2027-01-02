package com.alpharip.staffmod.chattimestampmod;
import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
/**
 * Forge 1.8.9 event bridge. Registration remains the responsibility of the caller.
 * The original Alpha module enabled/unlocked gate is retained.
 */
public final class ChatTimestampEventAdapter {
    private final ChatTimestampService service;
    public ChatTimestampEventAdapter(ChatTimestampService service) {
        if(service==null) throw new IllegalArgumentException("service");
        this.service=service;
    }
    @SubscribeEvent
    public void onChat(ClientChatReceivedEvent event) {
        Minecraft mc=Minecraft.getMinecraft();
        if(mc==null || mc.thePlayer==null || event==null || event.message==null) return;
        AlphaModule module=AlphaModuleRegistry.find("chat-timestamp");
        if(module==null || !module.isEnabled() || !module.isUnlocked()) return;
        ChatTimestampMessageType type;
        if(event.type==2) type=ChatTimestampMessageType.ACTION_BAR;
        else if(event.type==1) type=ChatTimestampMessageType.SYSTEM;
        else type=ChatTimestampMessageType.PLAYER;
        ChatTimestampRequest request=new ChatTimestampRequest(
                event.message.getFormattedText(),type,System.currentTimeMillis());
        ChatTimestampResult result=service.apply(request);
        if(result.isPrefixed()) event.message=new ChatComponentText(result.getOutput());
    }
}
