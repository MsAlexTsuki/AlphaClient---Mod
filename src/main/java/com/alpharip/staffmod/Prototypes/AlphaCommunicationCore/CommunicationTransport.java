package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Delivery boundary. The prototype implementation is local-only. */
public interface CommunicationTransport {
    CommunicationTransportResult deliver(CommunicationMessage message);
}
