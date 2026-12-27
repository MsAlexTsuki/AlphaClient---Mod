package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestStatus;

/** Optional criteria for browsing the local request queue. */
public final class SocialRequestFilter {
    private final String serviceId;
    private final SocialRequestStatus status;
    private final String text;

    public SocialRequestFilter(String serviceId, SocialRequestStatus status, String text) {
        this.serviceId = serviceId;
        this.status = status;
        this.text = text;
    }

    public String getServiceId() { return serviceId; }
    public SocialRequestStatus getStatus() { return status; }
    public String getText() { return text; }
}
