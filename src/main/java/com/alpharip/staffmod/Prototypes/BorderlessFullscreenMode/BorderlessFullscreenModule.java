package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/** Composition root with a simulated display and backend; no native window calls are made. */
public final class BorderlessFullscreenModule {
    private final WindowSettings settings = WindowSettings.defaults();
    private final StaticDisplayProvider displays;
    private final InMemoryWindowBackend backend;
    private final InMemoryWindowHistoryStore history = new InMemoryWindowHistoryStore(200);
    private final WindowTransitionService transitions;
    private final WindowTransitionCoordinator coordinator;
    private final WindowProfileStore profiles = new InMemoryWindowProfileStore();
    private final WindowProfileService profileService;
    private final WindowRecoveryService recovery;
    private final WindowModePolicy policy = new WindowModePolicy(settings);

    public BorderlessFullscreenModule() {
        WindowBounds displayBounds = new WindowBounds(0, 0, 1920, 1080);
        EnumSet<WindowMode> modes = EnumSet.allOf(WindowMode.class);
        List<DisplayInfo> initialDisplays = new ArrayList<DisplayInfo>();
        initialDisplays.add(new DisplayInfo("display-1", "Prototype Display",
                displayBounds, true, modes));
        displays = new StaticDisplayProvider(initialDisplays);
        WindowState initialState = new WindowState(WindowMode.WINDOWED, WindowStyle.DEFAULT,
                "display-1", new WindowBounds(100, 100, 1280, 720), true);
        backend = new InMemoryWindowBackend(initialState);
        transitions = new WindowTransitionService(displays, backend, settings,
                new WindowTransitionValidator(), history);
        coordinator = new WindowTransitionCoordinator(transitions);
        profileService = new WindowProfileService(profiles, transitions);
        recovery = new WindowRecoveryService(backend);
    }

    public WindowSettings getSettings() { return settings; }
    public StaticDisplayProvider getDisplays() { return displays; }
    public InMemoryWindowBackend getBackend() { return backend; }
    public WindowHistoryStore getHistory() { return history; }
    public WindowTransitionService getTransitions() { return transitions; }
    public WindowTransitionCoordinator getCoordinator() { return coordinator; }
    public WindowProfileStore getProfiles() { return profiles; }
    public WindowProfileService getProfileService() { return profileService; }
    public WindowRecoveryService getRecovery() { return recovery; }
    public WindowModePolicy getPolicy() { return policy; }
}
