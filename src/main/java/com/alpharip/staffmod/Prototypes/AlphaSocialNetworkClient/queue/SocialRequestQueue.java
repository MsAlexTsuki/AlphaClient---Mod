package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config.SocialClientSettings;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestStatus;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.storage.InMemorySocialRequestStore;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.storage.SocialRequestStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Local request lifecycle manager. Claiming a request does not execute or transmit it. */
public final class SocialRequestQueue {
    private final SocialRequestStore store;
    private final SocialClientSettings settings;
    private final SocialRequestValidator validator;
    private final SocialRetryPolicy retryPolicy;

    public SocialRequestQueue(SocialClientSettings settings) {
        this(settings, new InMemorySocialRequestStore());
    }

    public SocialRequestQueue(SocialClientSettings settings, SocialRequestStore store) {
        if (settings == null || store == null) throw new IllegalArgumentException("settings and store are required");
        this.settings = settings;
        this.store = store;
        this.validator = new SocialRequestValidator();
        this.retryPolicy = new SocialRetryPolicy(settings);
    }

    public synchronized SocialRequest enqueue(String serviceId, com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestType type,
            String operation, String payload, long now) {
        String error = validator.validate(serviceId, operation, payload);
        if (error != null) throw new IllegalArgumentException(error);
        if (type == null) throw new IllegalArgumentException("Request type is required.");
        if (activeCount() >= settings.getMaximumQueuedRequests()) throw new IllegalStateException("Social request queue is full.");
        SocialRequest request = SocialRequest.queued(serviceId, type, operation, payload, now);
        store.save(request);
        return request;
    }

    public synchronized SocialRequest claimNext(long now) {
        for (SocialRequest request : store.loadAll()) {
            if (request.getStatus() == SocialRequestStatus.QUEUED && request.getNextAttemptAt() <= now) {
                SocialRequest claimed = request.withStatus(SocialRequestStatus.IN_FLIGHT, request.getAttempts() + 1, 0L, "");
                store.save(claimed);
                return claimed;
            }
        }
        return null;
    }

    public synchronized SocialRequest markSucceeded(String requestId) {
        return update(requestId, SocialRequestStatus.IN_FLIGHT, SocialRequestStatus.SUCCEEDED, 0L, "");
    }

    public synchronized SocialRequest markFailed(String requestId, String reason, long now) {
        SocialRequest request = require(requestId);
        if (request.getStatus() != SocialRequestStatus.IN_FLIGHT) throw new IllegalStateException("Only in-flight requests can fail.");
        String detail = reason == null ? "Unspecified failure." : reason;
        if (retryPolicy.canRetry(request.getAttempts())) {
            SocialRequest retry = request.withStatus(SocialRequestStatus.QUEUED, request.getAttempts(),
                    retryPolicy.nextAttemptAt(request.getAttempts(), now), detail);
            store.save(retry);
            return retry;
        }
        SocialRequest failed = request.withStatus(SocialRequestStatus.FAILED, request.getAttempts(), 0L, detail);
        store.save(failed);
        return failed;
    }

    public synchronized SocialRequest cancel(String requestId) {
        SocialRequest request = require(requestId);
        if (request.getStatus() == SocialRequestStatus.SUCCEEDED || request.getStatus() == SocialRequestStatus.CANCELLED)
            throw new IllegalStateException("Request can no longer be cancelled.");
        SocialRequest cancelled = request.withStatus(SocialRequestStatus.CANCELLED, request.getAttempts(), 0L, request.getLastError());
        store.save(cancelled);
        return cancelled;
    }

    public synchronized List<SocialRequest> snapshot() {
        return Collections.unmodifiableList(new ArrayList<SocialRequest>(store.loadAll()));
    }

    public synchronized int activeCount() {
        int count = 0;
        for (SocialRequest request : store.loadAll())
            if (request.getStatus() == SocialRequestStatus.QUEUED || request.getStatus() == SocialRequestStatus.IN_FLIGHT) count++;
        return count;
    }

    public synchronized void clear() { store.clear(); }

    private SocialRequest update(String id, SocialRequestStatus expected, SocialRequestStatus next, long retryAt, String error) {
        SocialRequest request = require(id);
        if (request.getStatus() != expected) throw new IllegalStateException("Unexpected request state: " + request.getStatus());
        SocialRequest updated = request.withStatus(next, request.getAttempts(), retryAt, error);
        store.save(updated);
        return updated;
    }

    private SocialRequest require(String id) {
        if (id == null) throw new IllegalArgumentException("requestId is required");
        for (SocialRequest request : store.loadAll()) if (id.equals(request.getId())) return request;
        throw new IllegalArgumentException("Unknown request: " + id);
    }
}
