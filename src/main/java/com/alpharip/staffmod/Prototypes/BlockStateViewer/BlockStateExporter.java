package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.List;

/** CSV export for captured block-state snapshots. */
public final class BlockStateExporter {
    public String toCsv(List<BlockStateSnapshot> snapshots) {
        StringBuilder out = new StringBuilder(
            "registry_id,display_name,world,dimension,x,y,z,metadata,hardness,light,properties\n");
        if (snapshots == null) {
            return out.toString();
        }

        for (BlockStateSnapshot state : snapshots) {
            if (state == null) {
                continue;
            }

            StringBuilder properties = new StringBuilder();
            for (BlockStateProperty property : state.getProperties()) {
                if (properties.length() > 0) {
                    properties.append("; ");
                }
                properties.append(property);
            }

            out.append(cell(state.getRegistryId())).append(',')
                .append(cell(state.getDisplayName())).append(',')
                .append(cell(state.getWorldId())).append(',')
                .append(cell(state.getDimensionId())).append(',')
                .append(state.getX()).append(',')
                .append(state.getY()).append(',')
                .append(state.getZ()).append(',')
                .append(state.getMetadata()).append(',')
                .append(state.getHardness()).append(',')
                .append(state.getLight()).append(',')
                .append(cell(properties.toString())).append('\n');
        }
        return out.toString();
    }

    private String cell(String value) {
        String text = value == null ? "" : value;
        return "\"" + text.replace("\"", "\"\"") + "\"";
    }
}
