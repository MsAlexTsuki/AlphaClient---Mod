package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Sorts display rows by count, name or category with deterministic tie-breakers. */
public final class BlockCounterSorter {
    public List<BlockCounterLine> sort(
            List<BlockCounterLine> input,
            final BlockCounterSortMode mode) {
        List<BlockCounterLine> result = new ArrayList<BlockCounterLine>();
        if (input != null) {
            for (BlockCounterLine line : input) {
                if (line != null) {
                    result.add(line);
                }
            }
        }

        final BlockCounterSortMode selectedMode =
                mode == null ? BlockCounterSortMode.COUNT_DESCENDING : mode;
        Collections.sort(result, new Comparator<BlockCounterLine>() {
            @Override
            public int compare(BlockCounterLine first, BlockCounterLine second) {
                if (selectedMode == BlockCounterSortMode.COUNT_ASCENDING) {
                    return Integer.compare(first.getCount(), second.getCount());
                }
                if (selectedMode == BlockCounterSortMode.NAME_ASCENDING) {
                    return first.getLabel().compareToIgnoreCase(second.getLabel());
                }
                if (selectedMode == BlockCounterSortMode.CATEGORY_THEN_NAME) {
                    int categoryOrder =
                            first.getKey().compareToIgnoreCase(second.getKey());
                    return categoryOrder != 0
                            ? categoryOrder
                            : first.getLabel().compareToIgnoreCase(second.getLabel());
                }
                return Integer.compare(second.getCount(), first.getCount());
            }
        });
        return Collections.unmodifiableList(result);
    }
}
