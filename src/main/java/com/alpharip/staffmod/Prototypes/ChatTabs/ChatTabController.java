package com.alpharip.staffmod.chattabs;

import java.util.List;

/** UI-neutral facade for a future tab screen or chat adapter. */
public final class ChatTabController {
    private final ChatTabService service;

    public ChatTabController(ChatTabService service) {
        if (service == null) {
            throw new IllegalArgumentException("service");
        }
        this.service = service;
    }

    public ChatTabResult create(String id, String name, int order) {
        return service.createTab(id, name, order);
    }

    public ChatTabResult rename(String id, String name) {
        return service.renameTab(id, name);
    }

    public ChatTabResult setOrder(String id, int order) {
        return service.setTabOrder(id, order);
    }

    public ChatTabResult setEnabled(String id, boolean enabled) {
        return service.setTabEnabled(id, enabled);
    }

    public ChatTabResult remove(String id) {
        return service.removeTab(id);
    }

    public ChatTabResult activate(String id) {
        return service.activate(id);
    }

    public ChatTabResult addRule(ChatTabRoutingRule rule) {
        return service.addRule(rule);
    }

    public ChatTabResult removeRule(String id) {
        return service.removeRule(id);
    }

    public ChatTabResult receive(ChatTabMessage message) {
        return service.accept(message);
    }

    public List<ChatTabMessage> messages(String id) {
        return service.getMessages(id);
    }

    public List<ChatTabSearchMatch> search(ChatTabSearchQuery query) {
        return service.search(query);
    }

    public ChatTabSnapshot snapshot() {
        return service.snapshot();
    }
}
