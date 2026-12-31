package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterReportFormatter {
    public String format(BlockCounterService s) {
        if(s==null)return "Block Counter unavailable.";
        BlockCounterAggregate a=s.getAggregate();
        StringBuilder b=new StringBuilder("Block Counter Report\n");
        b.append("Enabled: ").append(s.getSettings().isEnabled()).append('\n');
        b.append("Total blocks: ").append(a==null?0:a.getTotalItems()).append('\n');
        b.append("Unique block types: ").append(a==null?0:a.getUniqueTypes()).append('\n');
        b.append("Full stacks: ").append(a==null?0:a.getFullStacks()).append('\n');
        b.append("History entries: ").append(s.getHistory().size()).append('\n');
        return b.toString();
    }
}
