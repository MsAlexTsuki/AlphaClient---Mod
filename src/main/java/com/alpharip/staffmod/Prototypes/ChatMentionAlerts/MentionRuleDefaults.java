package com.alpharip.staffmod.chatmentionalerts;

/** Small explicit factory for common mention rules; no player identity is inferred. */
public final class MentionRuleDefaults {
    private MentionRuleDefaults() { }
    public static MentionRule playerName(String id, String playerName) {
        return new MentionRule(id, playerName, playerName, MentionMatchMode.EXACT_TOKEN,
                MentionAlertType.DIRECT_MENTION, 100, true, false, 1500L);
    }
    public static MentionRule alias(String id, String alias) {
        return new MentionRule(id, alias, "", MentionMatchMode.EXACT_TOKEN,
                MentionAlertType.ALIAS_MENTION, 50, true, false, 1500L);
    }
}