package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;

/** Future delivery boundary; no network implementation is included. */
public interface SocialRequestTransport {
    SocialRequestTransportResult execute(SocialRequest request);
}
