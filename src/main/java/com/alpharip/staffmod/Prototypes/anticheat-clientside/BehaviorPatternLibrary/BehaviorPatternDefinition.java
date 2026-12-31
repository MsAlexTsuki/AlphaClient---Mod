package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable named ordered-label pattern definition. */
public final class BehaviorPatternDefinition {
    private final String id;
    private final String name;
    private final List<String> labels;

    public BehaviorPatternDefinition(String id, String name, List<String> labels) {
        if (id == null || id.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || labels == null || labels.isEmpty()) {
            throw new IllegalArgumentException("Pattern ID, name and labels are required.");
        }

        List<String> normalized = new ArrayList<String>();
        for (String label : labels) {
            if (label == null || label.trim().isEmpty()) {
                throw new IllegalArgumentException("Pattern labels cannot be blank.");
            }
            normalized.add(label.trim());
        }

        this.id = id.trim();
        this.name = name.trim();
        this.labels = Collections.unmodifiableList(normalized);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getLabels() { return labels; }
}
