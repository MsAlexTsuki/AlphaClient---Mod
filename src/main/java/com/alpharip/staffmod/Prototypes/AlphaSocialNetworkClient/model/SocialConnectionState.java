package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model;

/** Local lifecycle state; CONNECTED is not proof of a live remote connection. */
public enum SocialConnectionState {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    DEGRADED,
    ERROR
}
