package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatkeywordalerts.ChatKeywordAlertController;
import com.alpharip.staffmod.chatkeywordalerts.ChatKeywordAlertSettings;
import com.alpharip.staffmod.chatkeywordalerts.ChatKeywordAlertService;
import com.alpharip.staffmod.chatkeywordalerts.InMemoryChatKeywordAlertHistoryRepository;
import com.alpharip.staffmod.chatkeywordalerts.InMemoryChatKeywordRuleRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade preserving the original ChatKeywordAlerts record API. */
public class ChatKeywordAlerts {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ChatKeywordAlertController controller;

    public ChatKeywordAlerts() {
        ChatKeywordAlertService service = new ChatKeywordAlertService(
                new InMemoryChatKeywordRuleRepository(),
                new InMemoryChatKeywordAlertHistoryRepository(),
                ChatKeywordAlertSettings.defaults());
        controller = new ChatKeywordAlertController(service);
    }

    public synchronized boolean isEnabled() {
        return enabled;
    }

    public synchronized void setEnabled(boolean enabled) {
        this.enabled = enabled;
        controller.setEnabled(enabled);
    }

    public synchronized void addRecord(String record) {
        if (record != null) {
            records.add(record);
        }
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() {
        records.clear();
    }

    /** Returns the expanded caller-driven alert controller. */
    public ChatKeywordAlertController getController() {
        return controller;
    }
}