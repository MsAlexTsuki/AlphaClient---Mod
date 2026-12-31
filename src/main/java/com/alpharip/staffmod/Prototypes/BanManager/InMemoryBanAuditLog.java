package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Synchronized process-local audit log. */
public final class InMemoryBanAuditLog implements BanAuditLog {
    private final int limit; private final List<BanAuditEntry> entries=new ArrayList<BanAuditEntry>();
    public InMemoryBanAuditLog(int limit){if(limit<1)throw new IllegalArgumentException("limit");this.limit=limit;}
    public synchronized void append(BanAuditEntry entry){if(entry==null)return;entries.add(entry);while(entries.size()>limit)entries.remove(0);}
    public synchronized List<BanAuditEntry> snapshot(){return Collections.unmodifiableList(new ArrayList<BanAuditEntry>(entries));}
}
