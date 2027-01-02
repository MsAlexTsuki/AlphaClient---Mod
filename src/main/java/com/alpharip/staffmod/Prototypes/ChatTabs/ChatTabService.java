package com.alpharip.staffmod.chattabs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Coordinates tab lifecycle, routing, bounded history, unread state and search. */
public final class ChatTabService {
    private final ChatTabSettings settings;
    private final ChatTabRepository tabs = new InMemoryChatTabRepository();
    private final ChatTabMessageRepository messages = new InMemoryChatTabMessageRepository();
    private final ChatTabRuleRepository rules = new InMemoryChatTabRuleRepository();
    private final ChatTabUnreadTracker unread = new ChatTabUnreadTracker();
    private final ChatTabSearchService search = new ChatTabSearchService(messages);
    private final ChatTabRouter router = new ChatTabRouter();
    private String active;

    public ChatTabService() {
        this(ChatTabSettings.defaults());
    }

    public ChatTabService(ChatTabSettings settings) {
        if (settings == null) {
            throw new IllegalArgumentException("settings");
        }
        this.settings = settings;
        createTab("all", "All", 0);
    }

    public synchronized ChatTabResult createTab(String id, String name, int order) {
        if (blank(id) || blank(name) || name.length() > settings.getMaxNameLength()) {
            return result(ChatTabStatus.INVALID_INPUT, "Invalid tab ID or name");
        }
        if (tabs.get(id) != null) {
            return result(ChatTabStatus.DUPLICATE, "Tab ID already exists");
        }
        if (tabs.snapshot().size() >= settings.getMaxTabs()) {
            return result(ChatTabStatus.LIMIT_REACHED, "Tab limit reached");
        }
        tabs.put(new ChatTab(id, name, order, settings.getDefaultCapacity(), true, true));
        if (active == null) {
            active = id;
        }
        return result(ChatTabStatus.SUCCESS, "Tab created");
    }

    public synchronized ChatTabResult renameTab(String id, String name) {
        ChatTab tab = tabs.get(id);
        if (tab == null) {
            return result(ChatTabStatus.NOT_FOUND, "Tab not found");
        }
        if (blank(name) || name.length() > settings.getMaxNameLength()) {
            return result(ChatTabStatus.INVALID_INPUT, "Invalid tab name");
        }
        tabs.put(tab.withName(name));
        return result(ChatTabStatus.SUCCESS, "Tab renamed");
    }

    public synchronized ChatTabResult setTabOrder(String id, int order) {
        ChatTab tab = tabs.get(id);
        if (tab == null) {
            return result(ChatTabStatus.NOT_FOUND, "Tab not found");
        }
        tabs.put(tab.withOrder(order));
        return result(ChatTabStatus.SUCCESS, "Tab order updated");
    }

    public synchronized ChatTabResult setTabEnabled(String id, boolean enabled) {
        ChatTab tab = tabs.get(id);
        if (tab == null) {
            return result(ChatTabStatus.NOT_FOUND, "Tab not found");
        }
        tabs.put(tab.withEnabled(enabled));
        return result(ChatTabStatus.SUCCESS, "Tab state updated");
    }

    public synchronized ChatTabResult removeTab(String id) {
        if (tabs.get(id) == null) {
            return result(ChatTabStatus.NOT_FOUND, "Tab not found");
        }
        if (tabs.snapshot().size() == 1) {
            return result(ChatTabStatus.INVALID_INPUT, "At least one tab must remain");
        }
        tabs.remove(id);
        messages.clear(id);
        unread.remove(id);
        if (id.equals(active)) {
            active = tabs.snapshot().get(0).getId();
        }
        return result(ChatTabStatus.SUCCESS, "Tab removed");
    }

    public synchronized ChatTabResult activate(String id) {
        if (tabs.get(id) == null) {
            return result(ChatTabStatus.NOT_FOUND, "Tab not found");
        }
        active = id;
        unread.markRead(id);
        return result(ChatTabStatus.SUCCESS, "Active tab changed");
    }

    public synchronized ChatTabResult addRule(ChatTabRoutingRule rule) {
        if (rule == null || tabs.get(rule.getTabId()) == null) {
            return result(ChatTabStatus.INVALID_INPUT, "Invalid routing rule or destination");
        }
        rules.put(rule);
        return result(ChatTabStatus.SUCCESS, "Routing rule saved");
    }

    public synchronized ChatTabResult removeRule(String id) {
        return result(rules.remove(id) ? ChatTabStatus.SUCCESS : ChatTabStatus.NOT_FOUND,
                "Routing rule removal completed");
    }

    public synchronized ChatTabResult accept(ChatTabMessage message) {
        if (!settings.isEnabled()) {
            return result(ChatTabStatus.DISABLED, "Chat tabs are disabled");
        }
        if (message == null || message.getText().length() > settings.getMaxMessageLength()) {
            return result(ChatTabStatus.INVALID_INPUT, "Invalid or oversized message");
        }

        ChatTabRouteResult route = router.route(
                message, rules.snapshot(), "all", settings.isAllowMultipleRoutes());

        int routedCount = 0;
        for (String id : route.getTabIds()) {
            ChatTab tab = tabs.get(id);
            if (tab == null || !tab.isEnabled()) {
                continue;
            }
            messages.append(id, message, tab.getCapacity());
            if (!id.equals(active) && tab.isRetainUnread()) {
                unread.markUnread(id);
            }
            routedCount++;
        }

        return result(routedCount == 0 ? ChatTabStatus.NO_ROUTE : ChatTabStatus.SUCCESS,
                routedCount == 0 ? "No enabled destination tab" : "Message routed");
    }

    public synchronized List<ChatTabMessage> getMessages(String id) {
        return messages.get(id);
    }

    public synchronized List<ChatTabSearchMatch> search(ChatTabSearchQuery query) {
        return search.search(query, tabs.snapshot());
    }

    public synchronized ChatTabSnapshot snapshot() {
        List<ChatTab> ordered = new ArrayList<ChatTab>(tabs.snapshot());
        Collections.sort(ordered, new Comparator<ChatTab>() {
            @Override
            public int compare(ChatTab first, ChatTab second) {
                int order = Integer.compare(first.getOrder(), second.getOrder());
                return order != 0 ? order : first.getId().compareTo(second.getId());
            }
        });
        return new ChatTabSnapshot(ordered, unread.snapshot(), active);
    }

    private ChatTabResult result(ChatTabStatus status, String message) {
        return new ChatTabResult(status, message);
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
