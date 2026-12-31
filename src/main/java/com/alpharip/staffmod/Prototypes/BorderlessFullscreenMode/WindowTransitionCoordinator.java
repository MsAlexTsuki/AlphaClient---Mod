package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Publishes transition results to registered listeners without owning the backend. */
public final class WindowTransitionCoordinator {
    private final WindowTransitionService transitions;
    private final List<WindowTransitionListener> listeners = new ArrayList<WindowTransitionListener>();

    public WindowTransitionCoordinator(WindowTransitionService transitions) {
        if (transitions == null) {
            throw new IllegalArgumentException("transition service is required");
        }
        this.transitions = transitions;
    }

    public synchronized void addListener(WindowTransitionListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public synchronized void removeListener(WindowTransitionListener listener) {
        listeners.remove(listener);
    }

    public WindowTransitionResult request(WindowRequest request) {
        WindowTransitionResult result = transitions.transition(request);
        if (result.isSuccessful()) {
            List<WindowTransitionListener> snapshot;
            synchronized (this) {
                snapshot = Collections.unmodifiableList(new ArrayList<WindowTransitionListener>(listeners));
            }
            for (WindowTransitionListener listener : snapshot) {
                listener.onTransition(result);
            }
        }
        return result;
    }
}
