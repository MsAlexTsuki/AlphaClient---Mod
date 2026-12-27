package com.alpharip.staffmod.prototypes.assisttracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AssistStats {
    private AssistStats() { }

    public static List<AssistPlayerStats> summarize(List<AssistRecord> records) {
        Map<String, Mutable> totals = new LinkedHashMap<String, Mutable>();
        for (AssistRecord record : records) {
            Mutable value = totals.get(record.getAssistantId());
            if (value == null) {
                value = new Mutable(record.getAssistantName());
                totals.put(record.getAssistantId(), value);
            }
            value.assists++;
            value.damage += record.getContributedDamage();
        }
        List<AssistPlayerStats> result = new ArrayList<AssistPlayerStats>();
        for (Map.Entry<String, Mutable> entry : totals.entrySet()) {
            result.add(new AssistPlayerStats(entry.getKey(), entry.getValue().name,
                    entry.getValue().assists, entry.getValue().damage));
        }
        return Collections.unmodifiableList(result);
    }

    private static final class Mutable {
        private final String name;
        private int assists;
        private double damage;
        private Mutable(String name) { this.name = name; }
    }
}
