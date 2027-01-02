package com.alpharip.staffmod.chatmentionalerts;

import java.util.HashSet;
import java.util.Set;

/** Tracks rule IDs already emitted for one message to avoid duplicate alert records. */
public final class MentionAlertDeduplicator {
    public Set<String> uniqueRuleIds(MentionDetectionResult result) {
        if (result == null) throw new IllegalArgumentException("Detection result is required.");
        Set<String> unique = new HashSet<String>();
        for (MentionMatch match : result.getMatches()) unique.add(match.getRuleId());
        return unique;
    }
}