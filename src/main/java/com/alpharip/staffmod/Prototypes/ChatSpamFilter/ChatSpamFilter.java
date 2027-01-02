package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatspamfilter.InMemorySpamHistoryRepository;
import com.alpharip.staffmod.chatspamfilter.InMemorySpamRuleRepository;
import com.alpharip.staffmod.chatspamfilter.SpamController;
import com.alpharip.staffmod.chatspamfilter.SpamHistoryEntry;
import com.alpharip.staffmod.chatspamfilter.SpamRequest;
import com.alpharip.staffmod.chatspamfilter.SpamService;
import com.alpharip.staffmod.chatspamfilter.SpamSettings;
import com.alpharip.staffmod.chatspamfilter.SpamSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original ChatSpamFilter idea. */
public class ChatSpamFilter {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final SpamController controller;

    public ChatSpamFilter() {
        SpamSettings defaults = SpamSettings.defaults();
        SpamService service = new SpamService(defaults, new InMemorySpamRuleRepository(),
            new InMemorySpamHistoryRepository(defaults.getHistoryCapacity()));
        controller = new SpamController(service);
    }

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean value) {
        enabled = value;
        controller.setEnabled(value);
    }
    public synchronized void addRecord(String record) {
        if (record == null) return;
        records.add(record);
        controller.process(new SpamRequest("legacy-record", record, System.currentTimeMillis()));
    }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() {
        records.clear();
        controller.clearHistory();
    }
    public SpamController getController() { return controller; }
    public SpamSnapshot getSnapshot() { return controller.snapshot(); }
}