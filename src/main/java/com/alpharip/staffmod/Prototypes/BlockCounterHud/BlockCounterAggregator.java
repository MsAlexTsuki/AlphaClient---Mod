package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.LinkedHashMap;
import java.util.Map;

/** Builds per-item and per-category totals from a captured inventory snapshot. */
public final class BlockCounterAggregator {
    public BlockCounterAggregate aggregate(
            BlockCounterInventorySnapshot snapshot, BlockCounterFilter filter) {
        int total = 0;
        int fullStacks = 0;
        Map<String, Integer> items = new LinkedHashMap<String, Integer>();
        Map<String, Integer> categories = new LinkedHashMap<String, Integer>();

        if (snapshot != null) {
            for (BlockCounterItem item : snapshot.getItems()) {
                if (item == null || item.getItemId().isEmpty()
                        || (filter != null && !filter.accepts(item))) {
                    continue;
                }

                total = addSaturated(total, item.getCount());
                fullStacks = addSaturated(fullStacks, item.getFullStacks());

                Integer oldItemCount = items.get(item.getItemId());
                items.put(item.getItemId(),
                        Integer.valueOf(addSaturated(oldItemCount == null ? 0 : oldItemCount.intValue(),
                                item.getCount())));

                String category = item.getCategory().isEmpty() ? "OTHER" : item.getCategory();
                Integer oldCategoryCount = categories.get(category);
                categories.put(category,
                        Integer.valueOf(addSaturated(
                                oldCategoryCount == null ? 0 : oldCategoryCount.intValue(),
                                item.getCount())));
            }
        }

        return new BlockCounterAggregate(total, items.size(), fullStacks, categories, items);
    }

    private int addSaturated(int left, int right) {
        if (right <= 0) {
            return left;
        }
        if (left > Integer.MAX_VALUE - right) {
            return Integer.MAX_VALUE;
        }
        return left + right;
    }
}
