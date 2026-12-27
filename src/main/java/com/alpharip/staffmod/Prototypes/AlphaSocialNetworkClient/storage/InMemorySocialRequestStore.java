package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.storage;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe in-memory request store; contents are lost when the process exits. */
public final class InMemorySocialRequestStore implements SocialRequestStore {
    private final Map<String, SocialRequest> requests = new LinkedHashMap<String, SocialRequest>();

    public synchronized List<SocialRequest> loadAll() {
        return new ArrayList<SocialRequest>(requests.values());
    }

    public synchronized void save(SocialRequest request) {
        if (request == null) throw new IllegalArgumentException("request is required");
        requests.put(request.getId(), request);
    }

    public synchronized void remove(String requestId) { requests.remove(requestId); }
    public synchronized void clear() { requests.clear(); }
}
