package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Exports audit entries as CSV rows with escaped field values. */
public final class DropAuditExport {
    public List<String> export(List<DropAuditEntry> entries) {
        List<String> rows = new ArrayList<String>();
        rows.add("timestamp,actor,item,amount,world,x,y,z,action,cause,decision,reason,rule");

        if (entries == null) {
            return Collections.unmodifiableList(rows);
        }

        for (DropAuditEntry entry : entries) {
            if (entry == null) {
                continue;
            }
            rows.add(entry.getTimestamp()
                    + "," + csv(entry.getActorId())
                    + "," + csv(entry.getItemId())
                    + "," + entry.getAmount()
                    + "," + csv(entry.getWorld())
                    + "," + entry.getX()
                    + "," + entry.getY()
                    + "," + entry.getZ()
                    + "," + csv(String.valueOf(entry.getAction()))
                    + "," + csv(String.valueOf(entry.getCause()))
                    + "," + csv(String.valueOf(entry.getDecision()))
                    + "," + csv(String.valueOf(entry.getReason()))
                    + "," + csv(entry.getRuleId()));
        }
        return Collections.unmodifiableList(rows);
    }

    private String csv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace(""", """");
        return """ + escaped + """;
    }
}
