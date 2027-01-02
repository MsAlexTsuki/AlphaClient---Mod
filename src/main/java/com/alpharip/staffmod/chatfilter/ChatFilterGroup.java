package com.alpharip.staffmod.chatfilter;

/** Named collection used to enable or disable a set of related filter rules. */
public final class ChatFilterGroup {
    private final String id;
    private final String name;
    private final boolean enabled;

    public ChatFilterGroup(String id, String name, boolean enabled) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Group ID must not be blank.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Group name must not be blank.");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.enabled = enabled;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isEnabled() { return enabled; }
}
