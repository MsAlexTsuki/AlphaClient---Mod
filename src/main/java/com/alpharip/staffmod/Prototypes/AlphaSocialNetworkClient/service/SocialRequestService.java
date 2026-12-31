package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestType;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue.SocialRequestFilter;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue.SocialRequestQueue;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue.SocialRequestSearchService;
import java.util.List;

/** Coordinates local queue operations without dispatching them to a remote service. */
public final class SocialRequestService {
    private final SocialRequestQueue queue;
    private final SocialRequestSearchService search = new SocialRequestSearchService();

    public SocialRequestService(SocialRequestQueue queue) {
        if (queue == null) throw new IllegalArgumentException("queue is required");
        this.queue = queue;
    }

    public SocialRequest enqueue(String serviceId, SocialRequestType type, String operation, String payload, long now) {
        return queue.enqueue(serviceId, type, operation, payload, now);
    }
    public SocialRequest claimNext(long now) { return queue.claimNext(now); }
    public SocialRequest succeed(String requestId) { return queue.markSucceeded(requestId); }
    public SocialRequest fail(String requestId, String reason, long now) { return queue.markFailed(requestId, reason, now); }
    public SocialRequest cancel(String requestId) { return queue.cancel(requestId); }
    public List<SocialRequest> list() { return queue.snapshot(); }
    public List<SocialRequest> search(SocialRequestFilter filter) { return search.filter(queue.snapshot(), filter); }
    public int activeCount() { return queue.activeCount(); }
    public void clear() { queue.clear(); }
}
