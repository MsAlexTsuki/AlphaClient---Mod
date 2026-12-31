package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config.SocialClientSettings;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.event.SocialClientEventBus;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEvent;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEventType;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientSnapshot;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnection;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnectionState;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestStatus;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequestType;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue.SocialRequestQueue;
import java.util.List;

/** Composition root for local social-service state and queued operations. */
public final class SocialNetworkClientService {
    private final SocialClientSettings settings;
    private final SocialConnectionService connections = new SocialConnectionService();
    private final SocialRequestQueue queue;
    private final SocialRequestService requests;
    private final SocialClientEventBus events = new SocialClientEventBus();

    public SocialNetworkClientService(SocialClientSettings settings) {
        if (settings == null) throw new IllegalArgumentException("settings are required");
        this.settings = settings;
        this.queue = new SocialRequestQueue(settings);
        this.requests = new SocialRequestService(queue);
    }

    public SocialClientSettings getSettings() { return settings; }
    public SocialConnectionService getConnections() { return connections; }
    public SocialRequestService getRequests() { return requests; }
    public SocialClientEventBus getEvents() { return events; }

    public SocialConnection updateConnection(String serviceId, SocialConnectionState state, long now, String detail) {
        SocialConnection connection = connections.setState(serviceId, state, now, detail);
        publish(SocialClientEventType.CONNECTION_CHANGED, serviceId, null, now, detail);
        return connection;
    }

    public SocialRequest enqueue(String serviceId, SocialRequestType type, String operation, String payload, long now) {
        if (!settings.isEnabled()) throw new IllegalStateException("Social network client is disabled.");
        SocialRequest request = requests.enqueue(serviceId, type, operation, payload, now);
        publish(SocialClientEventType.REQUEST_QUEUED, serviceId, request.getId(), now, operation);
        return request;
    }

    public SocialRequest claimNext(long now) {
        SocialRequest request = requests.claimNext(now);
        if (request != null) publish(SocialClientEventType.REQUEST_CLAIMED, request.getServiceId(), request.getId(), now, "");
        return request;
    }

    public SocialRequest succeed(String requestId, long now) {
        SocialRequest request = requests.succeed(requestId);
        publish(SocialClientEventType.REQUEST_SUCCEEDED, request.getServiceId(), request.getId(), now, "");
        return request;
    }

    public SocialRequest fail(String requestId, String reason, long now) {
        SocialRequest request = requests.fail(requestId, reason, now);
        SocialClientEventType type = request.getStatus() == SocialRequestStatus.QUEUED
                ? SocialClientEventType.REQUEST_RETRIED : SocialClientEventType.REQUEST_FAILED;
        publish(type, request.getServiceId(), request.getId(), now, request.getLastError());
        return request;
    }

    public SocialRequest cancel(String requestId, long now) {
        SocialRequest request = requests.cancel(requestId);
        publish(SocialClientEventType.REQUEST_CANCELLED, request.getServiceId(), request.getId(), now, "");
        return request;
    }

    public SocialClientSnapshot snapshot() {
        List<SocialConnection> connectionList = connections.snapshot();
        return new SocialClientSnapshot(connectionList, requests.list());
    }

    private void publish(SocialClientEventType type, String serviceId, String requestId, long now, String detail) {
        events.publish(new SocialClientEvent(type, serviceId, requestId, now, detail));
    }
}
