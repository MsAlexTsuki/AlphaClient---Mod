package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable detection output, including matched and cooldown-suppressed rules. */
public final class MentionDetectionResult {
    private final String messageId;
    private final List<MentionMatch> matches;
    private final List<String> suppressedRuleIds;
    public MentionDetectionResult(String messageId, List<MentionMatch> matches, List<String> suppressed) {
        this.messageId = messageId;
        this.matches = Collections.unmodifiableList(new ArrayList<MentionMatch>(matches));
        this.suppressedRuleIds = Collections.unmodifiableList(new ArrayList<String>(suppressed));
    }
    public String getMessageId() { return messageId; }
    public List<MentionMatch> getMatches() { return matches; }
    public List<String> getSuppressedRuleIds() { return suppressedRuleIds; }
    public boolean hasMatches() { return !matches.isEmpty(); }
}