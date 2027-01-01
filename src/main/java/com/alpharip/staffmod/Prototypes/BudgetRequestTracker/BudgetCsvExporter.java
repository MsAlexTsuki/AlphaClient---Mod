package com.alpharip.staffmod.prototypes.budget;

import java.util.List;

/** Exports request records as CSV with quoted, escaped text cells. */
public final class BudgetCsvExporter {
    public String export(List<BudgetRequest> requests) {
        StringBuilder csv = new StringBuilder("id,requester,title,description,amount,currency,category,status,created_at,updated_at\n");
        if (requests == null) return csv.toString();
        for (BudgetRequest request : requests) {
            csv.append(cell(request.getId())).append(',')
                    .append(cell(request.getRequesterId())).append(',')
                    .append(cell(request.getTitle())).append(',')
                    .append(cell(request.getDescription())).append(',')
                    .append(request.getRequested().getAmount().toPlainString()).append(',')
                    .append(request.getRequested().getCurrency()).append(',')
                    .append(request.getCategory().name()).append(',')
                    .append(request.getStatus().name()).append(',')
                    .append(request.getCreatedAt()).append(',')
                    .append(request.getUpdatedAt()).append('\n');
        }
        return csv.toString();
    }

    private String cell(String value) {
        return "\"" + (value == null ? "" : value.replace("\"", "\"\"")) + "\"";
    }
}
