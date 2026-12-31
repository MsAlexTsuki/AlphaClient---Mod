package com.alpharip.staffmod.prototypes.blockplacing;
/** Formats readable staff-facing placement reports. */
public final class PlacementReportFormatter  {
    public String format(java.util.List<PlacementAuditEntry> entries) {
        StringBuilder b=new StringBuilder("Block placement policy report\n");
        for(PlacementAuditEntry e:entries) {
            PlacementContext c=e.getContext();
            b.append(e.getResult().getDecision()).append(" | ").append(c.getActor().getName()).append(" | ").append(c.getItem().getId()).append(" | ").append(c.getLocation().getWorld()).append(" | ").append(e.getResult().getReason()).append('\n');

        }
        return b.toString();

    }

}
