package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.event;

public interface SocialClientSubscription extends AutoCloseable {
    @Override
    void close();
}
