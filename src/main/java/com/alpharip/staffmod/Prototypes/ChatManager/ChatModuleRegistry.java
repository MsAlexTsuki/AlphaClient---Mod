package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe registry with deterministic insertion order and explicit module states. */
public final class ChatModuleRegistry {
    private final Map<String, ChatManagedModule> modules = new LinkedHashMap<String, ChatManagedModule>();
    private final int capacity;
    public ChatModuleRegistry(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive.");
        this.capacity = capacity;
    }
    public synchronized ChatManagerResult register(ChatModule module, long now) {
        if (module == null || module.getId() == null || module.getId().trim().isEmpty())
            return new ChatManagerResult(ChatManagerResultCode.INVALID_INPUT, "A module with a non-empty id is required.");
        String id = module.getId().trim();
        if (modules.containsKey(id)) return new ChatManagerResult(ChatManagerResultCode.DUPLICATE, "Module id is already registered.");
        if (modules.size() >= capacity) return new ChatManagerResult(ChatManagerResultCode.LIMIT_REACHED, "Module capacity reached.");
        modules.put(id, new ChatManagedModule(module, ChatModuleState.ENABLED, now));
        return new ChatManagerResult(ChatManagerResultCode.SUCCESS, "Module registered.");
    }
    public synchronized ChatManagerResult unregister(String id) {
        if (id == null || modules.remove(id) == null)
            return new ChatManagerResult(ChatManagerResultCode.NOT_FOUND, "Module was not registered.");
        return new ChatManagerResult(ChatManagerResultCode.SUCCESS, "Module unregistered.");
    }
    public synchronized ChatManagerResult setState(String id, ChatModuleState state) {
        ChatManagedModule entry = modules.get(id);
        if (entry == null) return new ChatManagerResult(ChatManagerResultCode.NOT_FOUND, "Module was not registered.");
        if (state == null) return new ChatManagerResult(ChatManagerResultCode.INVALID_INPUT, "Module state is required.");
        modules.put(id, entry.withState(state));
        return new ChatManagerResult(ChatManagerResultCode.SUCCESS, "Module state updated.");
    }
    public synchronized ChatManagedModule find(String id) { return modules.get(id); }
    public synchronized List<ChatManagedModule> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatManagedModule>(modules.values()));
    }
    public synchronized int size() { return modules.size(); }
    public synchronized void clear() { modules.clear(); }
}