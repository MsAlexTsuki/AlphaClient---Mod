package com.alpharip.staffmod.Prototypes.BanManager;

/** Produces plain-text diagnostics for a snapshot; no UI or command is registered. */
public final class BanReportFormatter {
    public String format(BanSnapshot snapshot){
        StringBuilder out=new StringBuilder("Ban Manager Snapshot\n");
        out.append("Captured at: ").append(snapshot.getCapturedAtMillis()).append('\n');
        BanSummary summary=new BanSummary(snapshot);
        out.append("Total: ").append(summary.getTotal()).append(" | Active: ").append(summary.getActive())
           .append(" | Revoked: ").append(summary.getRevoked()).append(" | Expired: ").append(summary.getExpired())
           .append(" | Permanent: ").append(summary.getPermanent()).append('\n');
        for(BanRecord r:snapshot.getRecords()){
            BanRequest q=r.getRequest();
            out.append("- ").append(q.getId()).append(" | ").append(q.getTargetName()).append(" (").append(q.getTargetId())
               .append(") | ").append(r.getStatus()).append(" | ").append(r.isPermanent()?"Permanent":q.getDuration().getSeconds()+" seconds")
               .append(" | Reason: ").append(q.getReason()).append('\n');
        } return out.toString();
    }
}
