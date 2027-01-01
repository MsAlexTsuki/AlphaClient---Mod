package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.event;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialClientEvent;
import java.util.ArrayList;
import java.util.List;

/** Thread-safe local event dispatcher. */
public final class SocialClientEventBus {
    private final List<SocialClientEventListener> listeners = new ArrayList<SocialClientEventListener>();

    public synchronized SocialClientSubscription subscribe(final SocialClientEventListener listener) {
        if (listener == null) throw new IllegalArgumentException("listener is required");
        listeners.add(listener);
        return new SocialClientSubscription() {
            private boolean closed;
            @Override
            public void close() {
                synchronized (SocialClientEventBus.this) {
                    if (!closed) {
                        listeners.remove(listener);
                        closed = true;
                    }
                }
            }
        };
    }

    public void publish(SocialClientEvent event) {
        if (event == null) return;
        List<SocialClientEventListener> copy;
        synchronized (this) { copy = new ArrayList<SocialClientEventListener>(listeners); }
        for (SocialClientEventListener listener : copy) {
            try { listener.onSocialClientEvent(event); }
            catch (RuntimeException ignored) { /* Isolate observer failures. */ }
        }
    }

    public synchronized int listenerCount() { return listeners.size(); }
    public synchronized void clear() { listeners.clear(); }
}
