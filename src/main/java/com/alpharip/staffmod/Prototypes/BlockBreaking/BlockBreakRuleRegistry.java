package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Thread-safe rule registry with deterministic priority ordering. */
public final class BlockBreakRuleRegistry {
    private final Map<String, BlockBreakRule> rules = new LinkedHashMap<String, BlockBreakRule>();
    private final BlockBreakRuleValidator validator = new BlockBreakRuleValidator();
    public synchronized BlockBreakRuleValidation add(BlockBreakRule rule) {
        BlockBreakRuleValidation validation = validator.validate(rule);
        if (!validation.isValid()) {
            return validation;
        }
        if (rules.containsKey(rule.getId())) {
            return error("Duplicate rule ID: " + rule.getId());
        }
        rules.put(rule.getId(), rule);
        return validation;
    }
    public synchronized BlockBreakRuleValidation replaceAll(List<BlockBreakRule> replacements) {
        if (replacements == null) {
            return error("Replacement rule list is required.");
        }
        Map<String, BlockBreakRule> candidate = new LinkedHashMap<String, BlockBreakRule>();
        for (BlockBreakRule rule : replacements) {
            BlockBreakRuleValidation validation = validator.validate(rule);
            if (!validation.isValid()) {
                return validation;
            }
            if (candidate.containsKey(rule.getId())) {
                return error("Duplicate rule ID: " + rule.getId());
            }
            candidate.put(rule.getId(), rule);
        }
        rules.clear();
        rules.putAll(candidate);
        return new BlockBreakRuleValidation(Collections.<String>emptyList());
    }
    public synchronized boolean remove(String id) {
        return id != null && rules.remove(id) != null;
    }
    public synchronized BlockBreakRule get(String id) {
        return id == null ? null : rules.get(id);
    }
    public synchronized List<BlockBreakRule> ordered() {
        List<BlockBreakRule> ordered = new ArrayList<BlockBreakRule>(rules.values());
        Collections.sort(ordered, new Comparator<BlockBreakRule>() {
            @Override
            public int compare(BlockBreakRule left, BlockBreakRule right) {
                int priority = Integer.compare(right.getPriority(), left.getPriority());
                return priority != 0 ? priority : left.getId().compareTo(right.getId());
            }
        }
        );
        return Collections.unmodifiableList(ordered);
    }
    public synchronized int size() {
        return rules.size();
    }
    private BlockBreakRuleValidation error(String message) {
        return new BlockBreakRuleValidation(Collections.singletonList(message));
    }
}
