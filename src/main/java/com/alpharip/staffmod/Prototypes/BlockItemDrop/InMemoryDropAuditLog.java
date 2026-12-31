package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class InMemoryDropAuditLog implements DropAuditLog {
    private final int limit;
    private final java.util.Deque<DropAuditEntry> entries=new java.util.ArrayDeque<DropAuditEntry>();
    public InMemoryDropAuditLog(int n) {
        if(n<1)throw new IllegalArgumentException();
        limit=n;
    }
    public synchronized void append(DropAuditEntry e) {
        if(e!=null) {
            entries.addFirst(e);
            while(entries.size()>limit)entries.removeLast();
        }
    }
    public synchronized java.util.List<DropAuditEntry> snapshot() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<DropAuditEntry>(entries));
    }
    public synchronized void clear() {
        entries.clear();
    }
}
