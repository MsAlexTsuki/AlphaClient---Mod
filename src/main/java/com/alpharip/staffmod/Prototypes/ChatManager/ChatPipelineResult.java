package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable aggregate of module executions for one supplied chat message. */
public final class ChatPipelineResult {
    private final ChatMessage message;
    private final List<ChatModuleExecution> executions;
    private final String effectiveText;
    private final boolean consumed;
    public ChatPipelineResult(ChatMessage message, List<ChatModuleExecution> executions,
                              String effectiveText, boolean consumed) {
        if (message == null) throw new IllegalArgumentException("Message is required.");
        this.message = message;
        this.executions = Collections.unmodifiableList(new ArrayList<ChatModuleExecution>(executions));
        this.effectiveText = effectiveText == null ? message.getText() : effectiveText;
        this.consumed = consumed;
    }
    public ChatMessage getMessage() { return message; }
    public List<ChatModuleExecution> getExecutions() { return executions; }
    public String getEffectiveText() { return effectiveText; }
    public boolean isConsumed() { return consumed; }
    public int getExecutedModuleCount() { return executions.size(); }
}