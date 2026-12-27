package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Integration boundary for real authorization; never infer rank from local prototype data. */
public interface CommunicationAccessPolicy {
    boolean canSend(CommunicationIdentity sender, CommunicationChannel channel);
}
