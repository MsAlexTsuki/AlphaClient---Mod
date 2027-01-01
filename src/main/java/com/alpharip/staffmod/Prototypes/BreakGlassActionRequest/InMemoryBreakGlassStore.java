package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized process-local request store for prototype execution. */
public final class InMemoryBreakGlassStore implements BreakGlassStore {
    private final Map<String, BreakGlassRequestRecord> requests =
            new LinkedHashMap<String, BreakGlassRequestRecord>();

    @Override
    public synchronized BreakGlassRequestRecord findById(String requestId) {
        return requests.get(requestId);
    }

    @Override
    public synchronized void insert(BreakGlassRequestRecord request) {
        if (request == null) throw new IllegalArgumentException("request is required");
        if (requests.containsKey(request.getId())) throw new IllegalStateException("duplicate request ID");
        requests.put(request.getId(), request);
    }

    @Override
    public synchronized void update(BreakGlassRequestRecord request) {
        if (request == null || !requests.containsKey(request.getId())) {
            throw new IllegalStateException("request does not exist");
        }
        requests.put(request.getId(), request);
    }

    @Override
    public synchronized List<BreakGlassRequestRecord> snapshot() {
        return Collections.unmodifiableList(new ArrayList<BreakGlassRequestRecord>(requests.values()));
    }
}
