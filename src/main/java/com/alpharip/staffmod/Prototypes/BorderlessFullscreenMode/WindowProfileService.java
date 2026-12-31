package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Validates and applies stored window profiles through the transition service. */
public final class WindowProfileService {
    private final WindowProfileStore store;
    private final WindowTransitionService transitions;

    public WindowProfileService(WindowProfileStore store, WindowTransitionService transitions) {
        if (store == null || transitions == null) {
            throw new IllegalArgumentException("Profile store and transition service are required");
        }
        this.store = store;
        this.transitions = transitions;
    }

    public void save(WindowProfile profile) { store.save(profile); }

    public WindowTransitionResult apply(String profileId) {
        WindowProfile profile = store.get(profileId);
        if (profile == null) {
            return new WindowTransitionResult(WindowTransitionStatus.INVALID_REQUEST,
                    null, null, "Window profile not found");
        }
        return transitions.transition(profile.getRequest());
    }

    public boolean remove(String profileId) { return store.remove(profileId); }
}
