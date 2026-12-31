package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates analysis inputs without redefining what the source collector accepts. */
public final class InventoryInteractionValidator {
    public InventoryInteractionValidation validate(InventoryInteractionSnapshot snapshot,
                                                   InventoryInteractionSettings settings) {
        List<String> messages = new ArrayList<String>();
        if (snapshot == null) { messages.add("Snapshot is missing."); }
        if (settings == null) { messages.add("Analysis settings are missing."); }
        if (settings != null && settings.getMaximumActions() <= 0) {
            messages.add("Maximum action count must be greater than zero.");
        }
        if (snapshot != null && settings != null && settings.getMaximumActions() > 0
                && snapshot.size() > settings.getMaximumActions()) {
            messages.add("Snapshot contains " + snapshot.size() + " actions; configured maximum is "
                    + settings.getMaximumActions() + ".");
        }
        if (snapshot != null) {
            for (int i = 0; i < snapshot.getActions().size(); i++) {
                if (snapshot.getActions().get(i) == null) {
                    messages.add("Snapshot contains a null action at index " + i + ".");
                }
            }
        }
        return new InventoryInteractionValidation(messages);
    }
}
