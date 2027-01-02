package com.alpharip.staffmod.chatmanager;

/** Immutable audit event for a single module execution. */
public final class ChatManagerEvent {
    private final long id;
    private final long timestamp;
    private final String messageId;
    private final String moduleId;
    private final ChatModuleAction action;
    private final String detail;

    public ChatManagerEvent(long id, long timestamp, String messageId, String moduleId,
                            ChatModuleAction action, String detail) {
        if (id < 1L || timestamp < 0L) throw new IllegalArgumentException("Invalid event identity or timestamp.");
        if (messageId == null || moduleId == null || action == null)
            throw new IllegalArgumentException("Event fields are required.");
        this.id = id;
        this.timestamp = timestamp;
        this.messageId = messageId;
        this.moduleId = moduleId;
        this.action = action;
        this.detail = detail == null ? "" : detail;
    }
    public long getId() { return id; }
    public long getTimestamp() { return timestamp; }
    public String getMessageId() { return messageId; }
    public String getModuleId() { return moduleId; }
    public ChatModuleAction getAction() { return action; }
    public String getDetail() { return detail; }
}