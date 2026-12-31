package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class UpdateCheckHistory {
    private final int limit;
    private final List<UpdateCheckResult> results = new ArrayList<UpdateCheckResult>();
    public UpdateCheckHistory(int limit) {
        if (limit < 1 || limit > 10000) throw new IllegalArgumentException("limit must be 1..10000");
        this.limit = limit;
    }
    public synchronized void add(UpdateCheckResult result) {
        if (result == null) return;
        results.add(result);
        while (results.size() > limit) results.remove(0);
    }
    public synchronized List<UpdateCheckResult> snapshot() {
        return Collections.unmodifiableList(new ArrayList<UpdateCheckResult>(results));
    }
    public synchronized void clear() { results.clear(); }
}
