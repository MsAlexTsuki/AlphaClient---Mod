package com.alpharip.staffmod.Prototypes.ArmorUpgradeComparison;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the Armor Upgrade Comparison prototype. */
public class ArmorUpgradeComparison {
    public boolean enabled = true;
    public boolean compareProtection = true;
    public boolean compareDurability = true;
    private final ArmorComparisonService service = new ArmorComparisonService();

    public ArmorComparisonService getService() { return service; }
    public ArmorComparisonResult compare(ArmorLoadout current, ArmorLoadout candidate, ArmorComparisonSettings settings) {
        if (!enabled) return ArmorComparisonResult.failure(ArmorComparisonStatus.DISABLED, "Comparison is disabled.");
        return service.compare(current, candidate, settings, compareProtection, compareDurability);
    }
    public List<ArmorComparisonResult> getHistory() { return service.getHistory(); }
    public void clearHistory() { service.clearHistory(); }
}