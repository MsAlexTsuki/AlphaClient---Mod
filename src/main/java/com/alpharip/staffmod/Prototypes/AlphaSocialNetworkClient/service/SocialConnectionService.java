package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.service;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnection;
import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialConnectionState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Tracks declared local connection state; it does not open sockets or verify remote reachability. */
public final class SocialConnectionService {
    private final Map<String, SocialConnection> connections = new LinkedHashMap<String, SocialConnection>();

    public synchronized SocialConnection setState(String serviceId, SocialConnectionState state, long now, String detail) {
        SocialConnection connection = new SocialConnection(serviceId, state, now, detail);
        connections.put(serviceId, connection);
        return connection;
    }

    public synchronized SocialConnection get(String serviceId) { return connections.get(serviceId); }

    public synchronized List<SocialConnection> snapshot() {
        return Collections.unmodifiableList(new ArrayList<SocialConnection>(connections.values()));
    }

    public synchronized void remove(String serviceId) { connections.remove(serviceId); }
    public synchronized void clear() { connections.clear(); }
}
