package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Coordinates rule management, group state and deterministic first-match evaluation. */
public final class ChatFilterService {
    private final ChatFilterSettings settings;
    private final ChatFilterRuleRepository rules;
    private final ChatFilterGroupRepository groups;
    private final ChatFilterRuleMatcher matcher;

    public ChatFilterService() {
        this(ChatFilterSettings.defaults(), new InMemoryChatFilterRuleRepository(),
                new InMemoryChatFilterGroupRepository(), new ChatFilterRuleMatcher());
    }

    public ChatFilterService(ChatFilterSettings settings, ChatFilterRuleRepository rules,
                             ChatFilterGroupRepository groups, ChatFilterRuleMatcher matcher) {
        ChatFilterSettingsValidation validation = new ChatFilterSettingsValidator().validate(settings);
        if (!validation.isValid()) {
            throw new IllegalArgumentException(validation.getErrors().toString());
        }
        if (rules == null || groups == null || matcher == null) {
            throw new IllegalArgumentException("Repositories and matcher are required.");
        }
        this.settings = settings;
        this.rules = rules;
        this.groups = groups;
        this.matcher = matcher;
    }

    public synchronized boolean addRule(ChatFilterRule rule) {
        if (!isValidRule(rule)) return false;
        if (rules.find(rule.getId()) == null && rules.size() >= settings.getMaximumRules()) return false;
        return rules.addOrReplace(rule);
    }

    public synchronized boolean removeRule(String id) { return rules.remove(id); }
    public synchronized boolean addGroup(ChatFilterGroup group) { return groups.addOrReplace(group); }
    public synchronized boolean removeGroup(String id) { return groups.remove(id); }
    public List<ChatFilterRule> getRules() { return rules.snapshot(); }
    public List<ChatFilterGroup> getGroups() { return groups.snapshot(); }
    public ChatFilterSettings getSettings() { return settings; }

    public ChatFilterDecision evaluate(ChatFilterRequest request) {
        if (!settings.isEnabled()) {
            return decision(ChatFilterResultCode.DISABLED, ChatFilterAction.SHOW, request, null, "Filter is disabled.");
        }
        if (request == null || request.getText() == null || request.getText().trim().isEmpty()) {
            return decision(ChatFilterResultCode.INVALID_INPUT, ChatFilterAction.SHOW, request, null, "Chat text is empty.");
        }
        if (request.getText().length() > settings.getMaximumInputLength()) {
            return decision(ChatFilterResultCode.INPUT_TOO_LONG, ChatFilterAction.SHOW, request, null, "Chat text exceeds the configured limit.");
        }

        List<ChatFilterRule> ordered = new ArrayList<ChatFilterRule>(rules.snapshot());
        Collections.sort(ordered, new Comparator<ChatFilterRule>() {
            public int compare(ChatFilterRule left, ChatFilterRule right) {
                return right.getPriority() < left.getPriority() ? -1
                        : right.getPriority() > left.getPriority() ? 1 : 0;
            }
        });

        for (ChatFilterRule rule : ordered) {
            if (!rule.isEnabled() || !isGroupEnabled(rule.getGroupId())) continue;
            ChatFilterMatch match = matcher.find(rule, request.getText());
            if (match == null) continue;
            String output = request.getText();
            if (rule.getAction() == ChatFilterAction.REPLACE) {
                output = output.substring(0, match.getStart()) + rule.getReplacement()
                        + output.substring(match.getEnd());
            }
            return new ChatFilterDecision(ChatFilterResultCode.MATCHED, rule.getAction(),
                    request.getText(), output, match, "Matched rule: " + rule.getId());
        }
        return decision(ChatFilterResultCode.NO_MATCH, ChatFilterAction.SHOW, request, null, "No enabled rule matched.");
    }

    private boolean isGroupEnabled(String groupId) {
        if (groupId == null || groupId.isEmpty()) return true;
        ChatFilterGroup group = groups.find(groupId);
        return group != null && group.isEnabled();
    }

    private boolean isValidRule(ChatFilterRule rule) {
        if (rule == null || rule.getPattern().length() > settings.getMaximumPatternLength()) return false;
        if (rule.getMatchMode() == ChatFilterMatchMode.REGEX) {
            try {
                int flags = rule.isCaseSensitive() ? 0 : java.util.regex.Pattern.CASE_INSENSITIVE;
                java.util.regex.Pattern.compile(rule.getPattern(), flags);
            } catch (java.util.regex.PatternSyntaxException exception) {
                return false;
            }
        }
        return true;
    }

    private ChatFilterDecision decision(ChatFilterResultCode code, ChatFilterAction action,
                                        ChatFilterRequest request, ChatFilterMatch match, String message) {
        String text = request == null || request.getText() == null ? "" : request.getText();
        return new ChatFilterDecision(code, action, text, text, match, message);
    }
}
