package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.List;

/** UI-neutral facade for a future timer screen, HUD or keybind adapter. */
public final class ChatEventTimersController {
    private final ChatEventTimersService service;

    public ChatEventTimersController(ChatEventTimersService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
    }

    public ChatEventTimersResult start(String name, long durationMillis) {
        return service.start(name, durationMillis);
    }
    public ChatEventTimersResult pause(String name) { return service.pause(name); }
    public ChatEventTimersResult resume(String name) { return service.resume(name); }
    public ChatEventTimersResult adjust(String name, long deltaMillis) {
        return service.adjust(name, deltaMillis);
    }
    public ChatEventTimersResult get(String name) { return service.get(name); }
    public boolean remove(String name) { return service.remove(name); }
    public List<ChatEventTimersTimer> listActive() { return service.listActive(); }
    public List<ChatEventTimersTimer> listActive(ChatEventTimersSortOrder order) {
        return service.listActive(System.currentTimeMillis(), order);
    }
    public ChatEventTimersSnapshot snapshot() { return service.snapshot(); }
    public int cleanupExpired() { return service.cleanupExpired(); }
}
