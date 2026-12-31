package com.alpharip.staffmod.prototypes.blockplacing;
/** Exports escaped CSV audit records. */
public final class PlacementCsvExporter  {
    public String export(java.util.List<PlacementAuditEntry> entries) {
        StringBuilder b=new StringBuilder("event,actor,item,world,x,y,z,decision,rule,reason\n");
        for(PlacementAuditEntry e:entries) {
            PlacementContext c=e.getContext();
            b.append(q(c.getEventId())).append(',').append(q(c.getActor().getId())).append(',').append(q(c.getItem().getId())).append(',').append(q(c.getLocation().getWorld())).append(',').append(c.getLocation().getX()).append(',').append(c.getLocation().getY()).append(',').append(c.getLocation().getZ()).append(',').append(q(e.getResult().getDecision().name())).append(',').append(q(e.getResult().getRuleId())).append(',').append(q(e.getResult().getReason())).append('\n');

        }
        return b.toString();

    }
    private String q(String s) {
        return "\""+(s==null?"":s).replace("\"","\"\"")+"\"";

    }

}
