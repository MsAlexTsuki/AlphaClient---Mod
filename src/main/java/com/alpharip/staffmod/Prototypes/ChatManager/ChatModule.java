package com.alpharip.staffmod.chatmanager;

/** Contract implemented by a chat feature that can be coordinated by ChatManager. */
public interface ChatModule {
    String getId();
    String getDisplayName();
    int getOrder();
    ChatModuleResult process(ChatMessageContext context) throws Exception;
}