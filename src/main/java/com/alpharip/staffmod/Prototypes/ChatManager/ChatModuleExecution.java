package com.alpharip.staffmod.chatmanager;

/** Immutable execution record returned as part of a pipeline result. */
public final class ChatModuleExecution {
    private final String moduleId;
    private final ChatModuleAction action;
    private final String detail;
    private final long durationMillis;
    public ChatModuleExecution(String moduleId, ChatModuleAction action, String detail, long durationMillis) {
        if (moduleId == null || action == null || durationMillis < 0L)
            throw new IllegalArgumentException("Invalid module execution.");
        this.moduleId = moduleId;
        this.action = action;
        this.detail = detail == null ? "" : detail;
        this.durationMillis = durationMillis;
    }
    public String getModuleId() { return moduleId; }
    public ChatModuleAction getAction() { return action; }
    public String getDetail() { return detail; }
    public long getDurationMillis() { return durationMillis; }
}