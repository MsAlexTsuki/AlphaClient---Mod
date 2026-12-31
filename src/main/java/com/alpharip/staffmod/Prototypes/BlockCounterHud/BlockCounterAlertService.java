package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/** Produces threshold-crossing alerts from consecutive aggregate snapshots. */
public final class BlockCounterAlertService {
    public List<BlockCounterAlert> evaluate(
            BlockCounterAggregate current,
            BlockCounterAggregate previous,
            BlockCounterSettings settings,
            long now) {
        List<BlockCounterAlert> alerts = new ArrayList<BlockCounterAlert>();
        if (current == null || previous == null || settings == null
                || !settings.showAlerts() || settings.getWarningThreshold() <= 0
                || now < 0L) {
            return Collections.unmodifiableList(alerts);
        }

        for (Map.Entry<String, Integer> entry : current.getByItem().entrySet()) {
            Integer previousValue = previous.getByItem().get(entry.getKey());
            int oldCount = previousValue == null ? 0 : previousValue.intValue();
            int newCount = entry.getValue().intValue();
            if (oldCount > settings.getWarningThreshold()
                    && newCount <= settings.getWarningThreshold()) {
                alerts.add(new BlockCounterAlert(
                        entry.getKey(),
                        "Block count reached warning threshold.",
                        newCount,
                        now));
            }
        }
        return Collections.unmodifiableList(alerts);
    }
}
