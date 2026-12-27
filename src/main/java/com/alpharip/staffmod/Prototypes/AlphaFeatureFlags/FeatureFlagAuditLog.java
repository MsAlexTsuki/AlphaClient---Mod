package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class FeatureFlagAuditLog {
    private final int limit; private final List<FeatureFlagAuditEntry> entries=new ArrayList<FeatureFlagAuditEntry>();
    public FeatureFlagAuditLog(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
    public synchronized void add(FeatureFlagAuditEntry entry){if(entry==null)return;entries.add(entry);while(entries.size()>limit)entries.remove(0);}
    public synchronized List<FeatureFlagAuditEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<FeatureFlagAuditEntry>(entries));}
    public synchronized void clear(){entries.clear();}
}
