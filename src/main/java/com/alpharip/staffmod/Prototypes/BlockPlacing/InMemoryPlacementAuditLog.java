package com.alpharip.staffmod.prototypes.blockplacing;
/** Bounded synchronized newest-first process-local audit log. */
public final class InMemoryPlacementAuditLog implements PlacementAuditLog  {
    
     private final int capacity;
    private final java.util.LinkedList<PlacementAuditEntry> entries=new java.util.LinkedList<PlacementAuditEntry>();
    
     public InMemoryPlacementAuditLog(int capacity) {
        if(capacity<1)throw new IllegalArgumentException("capacity");
        this.capacity=capacity;

    }
    
     public synchronized void append(PlacementAuditEntry e) {
        if(e==null)throw new IllegalArgumentException("entry");
        entries.addFirst(e);
        while(entries.size()>capacity)entries.removeLast();

    }
    
     public synchronized java.util.List<PlacementAuditEntry> snapshot() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<PlacementAuditEntry>(entries));

    }
    

}
