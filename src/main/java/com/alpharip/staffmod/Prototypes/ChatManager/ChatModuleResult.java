package com.alpharip.staffmod.chatmanager;

/** Immutable result returned by one module invocation. */
public final class ChatModuleResult {
    private final ChatModuleAction action;
    private final String message;
    private final String replacementText;

    public ChatModuleResult(ChatModuleAction action, String message, String replacementText) {
        if (action == null) throw new IllegalArgumentException("Action is required.");
        if (action == ChatModuleAction.TRANSFORM && replacementText == null)
            throw new IllegalArgumentException("Transform results require replacement text.");
        this.action = action;
        this.message = message == null ? "" : message;
        this.replacementText = replacementText;
    }

    public static ChatModuleResult pass(String message) {
        return new ChatModuleResult(ChatModuleAction.PASS, message, null);
    }

    public static ChatModuleResult consume(String message) {
        return new ChatModuleResult(ChatModuleAction.CONSUME, message, null);
    }

    public static ChatModuleResult transform(String replacement) {
        return new ChatModuleResult(ChatModuleAction.TRANSFORM, "Message transformed.", replacement);
    }

    public static ChatModuleResult alert(String message) {
        return new ChatModuleResult(ChatModuleAction.ALERT, message, null);
    }

    public ChatModuleAction getAction() { return action; }
    public String getMessage() { return message; }
    public String getReplacementText() { return replacementText; }
}