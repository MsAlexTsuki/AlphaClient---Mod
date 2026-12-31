package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Read-only filtering of stored paths. */
public final class BreadcrumbPathQueryService {
    private final BreadcrumbPathStore store;
    public BreadcrumbPathQueryService(BreadcrumbPathStore store) {
        if (store == null) throw new IllegalArgumentException("store is required.");
        this.store = store;
    }
    public List<BreadcrumbPath> find(BreadcrumbPathQuery query) {
        List<BreadcrumbPath> result = new ArrayList<BreadcrumbPath>();
        for (BreadcrumbPath path : store.getAll()) {
            if (query != null && query.getServerKey() != null
                    && !query.getServerKey().equals(path.getWorld().getServerKey())) continue;
            if (query != null && query.getDimensionId() != null
                    && query.getDimensionId().intValue() != path.getWorld().getDimensionId()) continue;
            if (query != null && query.getNameContains() != null
                    && !path.getName().toLowerCase(Locale.ROOT).contains(query.getNameContains().toLowerCase(Locale.ROOT))) continue;
            result.add(path);
        }
        return Collections.unmodifiableList(result);
    }
}
