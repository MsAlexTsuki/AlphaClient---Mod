package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/**
 * Permissive policy for isolated local demonstrations only.
 * Replace with the approved authorization adapter before any production use.
 */
public class PrototypeCommunicationAccessPolicy implements CommunicationAccessPolicy {
    @Override public boolean canSend(CommunicationIdentity sender, CommunicationChannel channel) {
        return sender != null && channel != null;
    }
}
