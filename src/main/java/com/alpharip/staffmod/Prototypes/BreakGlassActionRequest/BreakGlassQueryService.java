package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Read-only request filtering, returned newest-first. */
public final class BreakGlassQueryService {
    private final BreakGlassStore store;

    public BreakGlassQueryService(BreakGlassStore store) {
        if (store == null) throw new IllegalArgumentException("store is required");
        this.store = store;
    }

    public List<BreakGlassRequestRecord> find(BreakGlassRequestQuery query) {
        List<BreakGlassRequestRecord> matches = new ArrayList<BreakGlassRequestRecord>();
        for (BreakGlassRequestRecord request : store.snapshot()) {
            if (query != null && query.getStatus() != null
                    && request.getStatus() != query.getStatus()) continue;
            if (query != null && query.getRequesterId() != null
                    && !query.getRequesterId().equals(request.getRequester().getAccountId())) continue;
            if (query != null && query.getScope() != null
                    && !request.getScopes().contains(query.getScope())) continue;
            matches.add(request);
        }
        Collections.sort(matches, new Comparator<BreakGlassRequestRecord>() {
            @Override
            public int compare(BreakGlassRequestRecord left, BreakGlassRequestRecord right) {
                return Long.compare(right.getCreatedAt(), left.getCreatedAt());
            }
        });
        return Collections.unmodifiableList(matches);
    }
}
