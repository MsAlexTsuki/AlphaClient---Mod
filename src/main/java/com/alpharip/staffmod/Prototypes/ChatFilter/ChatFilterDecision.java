package com.alpharip.staffmod.chatfilter;

/** Immutable display decision; it never sends or edits a Minecraft chat message. */
public final class ChatFilterDecision {
    private final ChatFilterResultCode resultCode;
    private final ChatFilterAction action;
    private final String originalText;
    private final String outputText;
    private final ChatFilterMatch match;
    private final String message;

    public ChatFilterDecision(ChatFilterResultCode resultCode, ChatFilterAction action,
                              String originalText, String outputText,
                              ChatFilterMatch match, String message) {
        this.resultCode = resultCode;
        this.action = action;
        this.originalText = originalText == null ? "" : originalText;
        this.outputText = outputText == null ? "" : outputText;
        this.match = match;
        this.message = message == null ? "" : message;
    }

    public ChatFilterResultCode getResultCode() { return resultCode; }
    public ChatFilterAction getAction() { return action; }
    public String getOriginalText() { return originalText; }
    public String getOutputText() { return outputText; }
    public ChatFilterMatch getMatch() { return match; }
    public String getMessage() { return message; }
    public boolean isMatched() { return resultCode == ChatFilterResultCode.MATCHED; }
    public boolean shouldDisplay() { return action != ChatFilterAction.HIDE; }
}
