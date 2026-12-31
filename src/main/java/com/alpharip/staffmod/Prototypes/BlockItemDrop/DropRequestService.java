package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory request queue with permission-gated reviewer actions. */
public final class DropRequestService {
    private final DropPermission permission;
    private final Map<String, DropRequest> pending =
            new LinkedHashMap<String, DropRequest>();

    public DropRequestService(DropPermission permission) {
        if (permission == null) {
            throw new IllegalArgumentException("Permission provider is required.");
        }
        this.permission = permission;
    }

    public synchronized boolean submit(DropRequest request) {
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

    public synchronized List<DropRequest> pending() {
        return Collections.unmodifiableList(
                new ArrayList<DropRequest>(pending.values()));
    }
}
