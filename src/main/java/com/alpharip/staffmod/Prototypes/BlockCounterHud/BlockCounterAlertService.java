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

        for (Map.Entry<String, Integer> entry : previous.getByItem().entrySet()) {
            String itemId = entry.getKey();
            Integer currentValue = current.getByItem().get(itemId);
            int oldCount = entry.getValue() == null ? 0 : entry.getValue().intValue();
            int newCount = currentValue == null ? 0 : currentValue.intValue();

            if (oldCount > settings.getWarningThreshold()
                    && newCount <= settings.getWarningThreshold()) {
                alerts.add(new BlockCounterAlert(
                        itemId,
                        "Block count reached warning threshold.",
                        newCount,
                        now));
            }
        }
        return Collections.unmodifiableList(alerts);
    }
}
