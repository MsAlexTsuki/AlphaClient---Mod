package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/** Thread-safe in-process event dispatcher. Listener failures are isolated. */
public class CommunicationEventBus {
    private final CopyOnWriteArrayList<Registration> listeners =
            new CopyOnWriteArrayList<Registration>();

    public CommunicationSubscription subscribe(CommunicationEventListener listener) {
        if (listener == null) throw new IllegalArgumentException("listener is required");
        final Registration registration = new Registration(listener);
        listeners.add(registration);
        return registration;
    }

    public void publish(CommunicationEvent event) {
        if (event == null) return;
        for (Registration registration : listeners) {
            if (!registration.isClosed()) {
                try { registration.listener.onCommunicationEvent(event); }
                catch (RuntimeException ignored) { /* One listener must not block others. */ }
            }
        }
    }

    public int getListenerCount() {
        int count = 0;
        for (Registration registration : listeners) if (!registration.isClosed()) count++;
        return count;
    }

    private final class Registration implements CommunicationSubscription {
        private final CommunicationEventListener listener;
        private final AtomicBoolean closed = new AtomicBoolean(false);

        private Registration(CommunicationEventListener listener) { this.listener = listener; }

        @Override public void close() {
            if (closed.compareAndSet(false, true)) listeners.remove(this);
        }

        @Override public boolean isClosed() { return closed.get(); }
    }
}
