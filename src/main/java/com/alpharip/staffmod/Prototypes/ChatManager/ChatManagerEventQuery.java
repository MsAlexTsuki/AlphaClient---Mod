package com.alpharip.staffmod.chatmanager;

/** Optional filters for manager execution-event searches. */
public final class ChatManagerEventQuery {
    private final String moduleId;
    private final ChatModuleAction action;
    private final long fromInclusive;
    private final long toInclusive;
    public ChatManagerEventQuery(String moduleId, ChatModuleAction action, long fromInclusive, long toInclusive) {
        if (fromInclusive < 0L || toInclusive < fromInclusive)
            throw new IllegalArgumentException("Invalid timestamp range.");
        this.moduleId = moduleId == null ? "" : moduleId.trim();
        this.action = action;
        this.fromInclusive = fromInclusive;
        this.toInclusive = toInclusive;
    }
    public String getModuleId() { return moduleId; }
    public ChatModuleAction getAction() { return action; }
    public long getFromInclusive() { return fromInclusive; }
    public long getToInclusive() { return toInclusive; }
}