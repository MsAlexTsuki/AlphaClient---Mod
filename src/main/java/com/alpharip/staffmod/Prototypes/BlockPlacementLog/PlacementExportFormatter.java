package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.List;

/** Formats placement records as correctly quoted CSV rows. */
public final class PlacementExportFormatter {
    public String toCsv(List<PlacementRecord> records) {
        StringBuilder output = new StringBuilder(
                "event_id,player_id,player_name,block_id,block_name,world,dimension,x,y,z,timestamp,source\n");
        if (records == null) return output.toString();
        for (PlacementRecord record : records) {
            PlacementPosition position = record.getPosition();
            String[] values = {
                record.getEventId(), record.getPlayerId(), record.getPlayerName(),
                record.getBlockId(), record.getBlockName(), position.getWorld(),
                String.valueOf(position.getDimension()), String.valueOf(position.getX()),
                String.valueOf(position.getY()), String.valueOf(position.getZ()),
                String.valueOf(record.getTimestamp()), record.getSource()
            };
            for (int i = 0; i < values.length; i++) {
                if (i > 0) output.append(',');
                output.append(quote(values[i]));
            }
            output.append('\n');
        }
        return output.toString();
    }

    private String quote(String value) {
        String safe = value == null ? "" : value;
        return "\"" + safe.replace("\"", "\"\"") + "\"";
    }
}
