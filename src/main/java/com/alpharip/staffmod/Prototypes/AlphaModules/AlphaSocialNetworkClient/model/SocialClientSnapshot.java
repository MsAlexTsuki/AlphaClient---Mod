package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable UI-facing snapshot of local connection and queue state. */
public final class SocialClientSnapshot {
    private final List<SocialConnection> connections;
    private final List<SocialRequest> requests;
    private final int queuedCount;
    private final int inFlightCount;
    private final int failedCount;

    public SocialClientSnapshot(List<SocialConnection> connections, List<SocialRequest> requests) {
        this.connections = Collections.unmodifiableList(new ArrayList<SocialConnection>(connections));
        this.requests = Collections.unmodifiableList(new ArrayList<SocialRequest>(requests));
        int queued = 0, inFlight = 0, failed = 0;
        for (SocialRequest request : requests) {
            if (request.getStatus() == SocialRequestStatus.QUEUED) queued++;
            else if (request.getStatus() == SocialRequestStatus.IN_FLIGHT) inFlight++;
            else if (request.getStatus() == SocialRequestStatus.FAILED) failed++;
        }
        this.queuedCount = queued;
        this.inFlightCount = inFlight;
        this.failedCount = failed;
    }

    public List<SocialConnection> getConnections() { return connections; }
    public List<SocialRequest> getRequests() { return requests; }
    public int getQueuedCount() { return queuedCount; }
    public int getInFlightCount() { return inFlightCount; }
    public int getFailedCount() { return failedCount; }
}
