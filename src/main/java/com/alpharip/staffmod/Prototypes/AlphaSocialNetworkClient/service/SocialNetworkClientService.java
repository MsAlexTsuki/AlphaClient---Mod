package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.config.SocialClientSettings;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.event.SocialClientEventBus;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientSnapshot;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnection;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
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

    public SocialConnection updateConnection(String serviceId,
            com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnectionState state,
            long now, String detail) {
        SocialConnection connection = connections.setState(serviceId, state, now, detail);
        events.publish(new com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEvent(
                com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEventType.CONNECTION_CHANGED,
                serviceId, null, now, detail));
        return connection;
    }

    public SocialRequest enqueue(String serviceId, SocialRequestType type, String operation, String payload, long now) {
        SocialRequest request = requests.enqueue(serviceId, type, operation, payload, now);
        events.publish(new com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEvent(
                com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEventType.REQUEST_QUEUED,
                serviceId, request.getId(), now, operation));
        return request;
    }

    public SocialClientSnapshot snapshot() {
        List<SocialConnection> connectionList = connections.snapshot();
        return new SocialClientSnapshot(connectionList, requests.list());
    }
}
