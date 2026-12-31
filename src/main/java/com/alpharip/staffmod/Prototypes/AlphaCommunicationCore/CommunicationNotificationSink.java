package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** UI adapter boundary; this interface does not display Minecraft notifications itself. */
public interface CommunicationNotificationSink {
    void onMessage(CommunicationMessage message);
}
