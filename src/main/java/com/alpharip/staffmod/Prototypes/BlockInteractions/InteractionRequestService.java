package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory request queue with permission-gated reviewer removal. */
public final class InteractionRequestService {
    private final InteractionPermission permission;
    private final Map<String, InteractionRequest> pending =
            new LinkedHashMap<String, InteractionRequest>();

    public InteractionRequestService(InteractionPermission permission) {
        if (permission == null) {
            throw new IllegalArgumentException("Permission provider is required.");
        }
        this.permission = permission;
    }

    public synchronized boolean submit(InteractionRequest request) {
        if (request == null || request.getId() == null || request.getId().trim().isEmpty()
                || pending.containsKey(request.getId())) {
            return false;
        }
        pending.put(request.getId(), request);
        return true;
    }

    public synchronized boolean remove(String reviewer, String id) {
        return permission.canManage(reviewer) && id != null && pending.remove(id) != null;
    }

    public synchronized List<InteractionRequest> pending() {
        return Collections.unmodifiableList(
                new ArrayList<InteractionRequest>(pending.values()));
    }
}
