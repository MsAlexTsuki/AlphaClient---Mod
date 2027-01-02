package com.alpharip.staffmod.chatfilter;

/** UI-neutral operations for managing rules/groups and evaluating supplied chat lines. */
public final class ChatFilterController {
    private final ChatFilterService service;

    public ChatFilterController(ChatFilterService service) {
        if (service == null) throw new IllegalArgumentException("Service is required.");
        this.service = service;
    }

    public boolean addRule(ChatFilterRule rule) { return service.addRule(rule); }
    public boolean removeRule(String id) { return service.removeRule(id); }
    public boolean addGroup(ChatFilterGroup group) { return service.addGroup(group); }
    public boolean removeGroup(String id) { return service.removeGroup(id); }
    public ChatFilterDecision evaluate(ChatFilterRequest request) { return service.evaluate(request); }
    public ChatFilterSnapshot snapshot() { return new ChatFilterSnapshot(service.getSettings(), service.getRules(), service.getGroups()); }
}
