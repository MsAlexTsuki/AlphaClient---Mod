package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.List;

public final class AssistGuiModel {
    private final AssistService service;

    public AssistGuiModel(AssistService service) {
        if (service == null) throw new IllegalArgumentException("service must not be null");
        this.service = service;
    }

    public AssistSnapshot snapshot() {
        List<AssistRecord> records = service.getHistory();
        List<AssistRecord> recent = records.subList(Math.max(0, records.size() - 6), records.size());
        return new AssistSnapshot(recent, service.getPlayerStats(), service.getTrackedVictimCount());
    }

    public String getRecentText() {
        List<AssistRecord> records = service.getHistory();
        if (records.isEmpty()) return "No assists recorded";
        AssistRecord last = records.get(records.size() - 1);
        return AssistFormatter.summary(last);
    }
}
