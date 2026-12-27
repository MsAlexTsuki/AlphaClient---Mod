package com.alpharip.staffmod.Prototypes.AlphaStaffCenter.event;

import com.alpharip.staffmod.Prototypes.AlphaStaffCenter.model.StaffCenterEvent;
import java.util.ArrayList; import java.util.List;

public final class StaffCenterEventBus {
    private final List<StaffCenterEventListener> listeners=new ArrayList<StaffCenterEventListener>();
    public synchronized StaffCenterSubscription subscribe(final StaffCenterEventListener listener) {
        if(listener==null) throw new IllegalArgumentException("Listener is required.");
        listeners.add(listener);
        return new StaffCenterSubscription() {
            private boolean closed;
            public void close() {
                synchronized(StaffCenterEventBus.this) {
                    if(!closed) { listeners.remove(listener); closed=true; }
                }
            }
        };
    }
    public void publish(StaffCenterEvent event) {
        if(event==null) return;
        List<StaffCenterEventListener> copy;
        synchronized(this) { copy=new ArrayList<StaffCenterEventListener>(listeners); }
        for(StaffCenterEventListener listener:copy) {
            try { listener.onStaffCenterEvent(event); } catch(RuntimeException ignored) { }
        }
    }
    public synchronized int listenerCount(){return listeners.size();}
}