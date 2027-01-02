package com.alpharip.staffmod.chatmanager;

/** Registry-owned module entry, including manager-controlled enabled state. */
public final class ChatManagedModule {
    private final ChatModule module;
    private final ChatModuleState state;
    private final long registeredAt;

    public ChatManagedModule(ChatModule module, ChatModuleState state, long registeredAt) {
        if (module == null || state == null) throw new IllegalArgumentException("Module and state are required.");
        this.module = module;
        this.state = state;
        this.registeredAt = registeredAt;
    }
    public ChatModule getModule() { return module; }
    public ChatModuleState getState() { return state; }
    public long getRegisteredAt() { return registeredAt; }
    public ChatManagedModule withState(ChatModuleState value) {
        return new ChatManagedModule(module, value, registeredAt);
    }
}