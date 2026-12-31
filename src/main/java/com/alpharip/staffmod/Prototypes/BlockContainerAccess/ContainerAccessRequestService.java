package com.alpharip.staffmod.prototypes.blockcontaineraccess;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** In-memory request queue; decisions require the configured management permission. */
public final class ContainerAccessRequestService {
    private final Map<String, ContainerAccessRequest> requests =
            new LinkedHashMap<String, ContainerAccessRequest>();
    private final Map<String, ContainerAccessRequestStatus> states =
            new LinkedHashMap<String, ContainerAccessRequestStatus>();
    private final ContainerAccessPermission permission;

    public ContainerAccessRequestService(ContainerAccessPermission permission) {
        if (permission == null) {
            throw new IllegalArgumentException("Permission provider is required.");
        }
        this.permission = permission;
    }

    public synchronized boolean submit(ContainerAccessRequest request) {
        if (request == null || !hasText(request.getId()) || !hasText(request.getRequester())
                || !hasText(request.getContainer()) || request.getAction() == null
                || requests.containsKey(request.getId())) {
            return false;
        }
        requests.put(request.getId(), request);
        states.put(request.getId(), ContainerAccessRequestStatus.PENDING);
        return true;
    }

    public synchronized boolean decide(String actorId, String requestId,
            ContainerAccessRequestStatus status) {
        if (!hasText(actorId) || !hasText(requestId) || !permission.canManage(actorId)
                || !requests.containsKey(requestId)
                || states.get(requestId) != ContainerAccessRequestStatus.PENDING
                || status == null || status == ContainerAccessRequestStatus.PENDING) {
            return false;
        }
        states.put(requestId, status);
        return true;
    }

    public synchronized ContainerAccessRequestStatus status(String id) {
        return id == null ? null : states.get(id);
    }

    public synchronized List<ContainerAccessRequest> pending() {
        List<ContainerAccessRequest> result = new ArrayList<ContainerAccessRequest>();
        for (ContainerAccessRequest request : requests.values()) {
            if (states.get(request.getId()) == ContainerAccessRequestStatus.PENDING) {
                result.add(request);
            }
        }
        return Collections.unmodifiableList(result);
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
