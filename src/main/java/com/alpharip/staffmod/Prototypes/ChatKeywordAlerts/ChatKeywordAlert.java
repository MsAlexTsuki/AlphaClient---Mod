package com.alpharip.staffmod.chatkeywordalerts;

/** Immutable alert event created when a keyword rule matches a chat line. */
public final class ChatKeywordAlert {
    private final long id;
    private final String ruleId;
    private final String keyword;
    private final String message;
    private final String sender;
    private final String source;
    private final long timestamp;
    private final int matchStart;
    private final int matchEnd;
    private final ChatKeywordAlertAction action;

    public ChatKeywordAlert(long id, ChatKeywordMatch match, ChatKeywordAlertRequest request) {
        if (id <= 0L || match == null || request == null) {
            throw new IllegalArgumentException("Positive ID, match and request are required.");
        }
        this.id = id;
        this.ruleId = match.getRule().getId();
        this.keyword = match.getRule().getKeyword();
        this.message = request.getMessage();
        this.sender = request.getSender();
        this.source = request.getSource();
        this.timestamp = request.getTimestamp();
        this.matchStart = match.getStart();
        this.matchEnd = match.getEnd();
        this.action = match.getRule().getAction();
    }

    public long getId() { return id; }
    public String getRuleId() { return ruleId; }
    public String getKeyword() { return keyword; }
    public String getMessage() { return message; }
    public String getSender() { return sender; }
    public String getSource() { return source; }
    public long getTimestamp() { return timestamp; }
    public int getMatchStart() { return matchStart; }
    public int getMatchEnd() { return matchEnd; }
    public ChatKeywordAlertAction getAction() { return action; }
}