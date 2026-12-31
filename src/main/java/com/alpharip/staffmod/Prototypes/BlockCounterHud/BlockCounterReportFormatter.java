package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Formats current block-counter settings, aggregate and retained history. */
public final class BlockCounterReportFormatter {
    public String format(BlockCounterService service) {
        if (service == null) {
            return "Block Counter unavailable.";
        }

        BlockCounterAggregate aggregate = service.getAggregate();
        StringBuilder report = new StringBuilder("Block Counter Report\n");
        report.append("Enabled: ").append(service.getSettings().isEnabled()).append('\n');
        report.append("Total blocks: ")
                .append(aggregate == null ? 0 : aggregate.getTotalItems()).append('\n');
        report.append("Unique block types: ")
                .append(aggregate == null ? 0 : aggregate.getUniqueTypes()).append('\n');
        report.append("Full stacks: ")
                .append(aggregate == null ? 0 : aggregate.getFullStacks()).append('\n');
        report.append("History entries: ").append(service.getHistory().size()).append('\n');
        return report.toString();
    }
}
