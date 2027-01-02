package com.alpharip.staffmod.chatmentionalerts;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Calculates alert totals by type from a supplied history snapshot. */
public final class MentionAlertStatisticsService {
    public MentionAlertStatistics calculate(List<MentionAlert> alerts) {
        if (alerts == null) throw new IllegalArgumentException("Alerts are required.");
        Map<MentionAlertType, Integer> counts = new LinkedHashMap<MentionAlertType, Integer>();
        for (MentionAlertType type : MentionAlertType.values()) counts.put(type, Integer.valueOf(0));
        for (MentionAlert alert : alerts) {
            Integer count = counts.get(alert.getType());
            counts.put(alert.getType(), Integer.valueOf(count.intValue() + 1));
        }
        return new MentionAlertStatistics(alerts.size(), counts);
    }
}