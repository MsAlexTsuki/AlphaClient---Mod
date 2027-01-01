package com.alpharip.staffmod.prototypes.breakglass;

import java.util.List;

/** Exports request metadata using escaped CSV cells. */
public final class BreakGlassCsvExporter {
    public String export(List<BreakGlassRequestRecord> requests) {
        StringBuilder csv = new StringBuilder(
                "id,requester,reason,status,scopes,created_at,updated_at,decision_count\n");
        if (requests == null) return csv.toString();
        for (BreakGlassRequestRecord request : requests) {
            csv.append(cell(request.getId())).append(',')
                    .append(cell(request.getRequester().getAccountId())).append(',')
                    .append(cell(request.getReason())).append(',')
                    .append(cell(request.getStatus().name())).append(',')
                    .append(cell(request.getScopes().toString())).append(',')
                    .append(request.getCreatedAt()).append(',')
                    .append(request.getUpdatedAt()).append(',')
                    .append(request.getDecisions().size()).append('\n');
        }
        return csv.toString();
    }

    private String cell(String value) {
        String escaped = value == null ? "" : value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }
}
