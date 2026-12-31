package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Converts aggregate values into display rows for the selected HUD mode. */
public final class BlockCounterFormatter {
    public List<BlockCounterLine> format(
            BlockCounterAggregate aggregate,
            BlockCounterSettings settings) {
        List<BlockCounterLine> lines = new ArrayList<BlockCounterLine>();
        if (aggregate == null || settings == null) {
            return lines;
        }

        switch (settings.getMode()) {
            case TOTAL_ITEMS:
                lines.add(new BlockCounterLine(
                        "total",
                        "Blocks",
                        aggregate.getTotalItems()));
                break;
            case UNIQUE_TYPES:
                lines.add(new BlockCounterLine(
                        "types",
                        "Block types",
                        aggregate.getUniqueTypes()));
                break;
            case FULL_STACKS:
                lines.add(new BlockCounterLine(
                        "stacks",
                        "Full stacks",
                        aggregate.getFullStacks()));
                break;
            case CATEGORY_BREAKDOWN:
                for (Map.Entry<String, Integer> entry
                        : aggregate.getByCategory().entrySet()) {
                    lines.add(new BlockCounterLine(
                            entry.getKey(),
                            entry.getKey(),
                            entry.getValue()));
                }
                break;
            default:
                lines.add(new BlockCounterLine(
                        "total",
                        "Blocks",
                        aggregate.getTotalItems()));
                lines.add(new BlockCounterLine(
                        "types",
                        "Types",
                        aggregate.getUniqueTypes()));
                break;
        }

        return new BlockCounterSorter().sort(lines, settings.getSort());
    }
}
