package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time view of manager settings, modules and retained events. */
public final class ChatManagerSnapshot {
    private final ChatManagerSettings settings;
    private final List<ChatManagedModule> modules;
    private final List<ChatManagerEvent> events;
    public ChatManagerSnapshot(ChatManagerSettings settings, List<ChatManagedModule> modules,
                               List<ChatManagerEvent> events) {
        this.settings = settings;
        this.modules = Collections.unmodifiableList(new ArrayList<ChatManagedModule>(modules));
        this.events = Collections.unmodifiableList(new ArrayList<ChatManagerEvent>(events));
    }
    public ChatManagerSettings getSettings() { return settings; }
    public List<ChatManagedModule> getModules() { return modules; }
    public List<ChatManagerEvent> getEvents() { return events; }
}