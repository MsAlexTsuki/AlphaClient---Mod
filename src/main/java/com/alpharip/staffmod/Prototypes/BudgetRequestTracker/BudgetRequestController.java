package com.alpharip.staffmod.prototypes.budget;

/** Application-facing facade over request, review and query services. */
public final class BudgetRequestController {
    private final BudgetRequestService requests;
    private final BudgetReviewService reviews;
    private final BudgetRequestQueryService queries;
    private final BudgetCsvExporter exporter;

    public BudgetRequestController(BudgetRequestService requests, BudgetReviewService reviews,
                                   BudgetRequestQueryService queries, BudgetCsvExporter exporter) {
        if (requests == null || reviews == null || queries == null || exporter == null) {
            throw new IllegalArgumentException("Controller dependencies are required.");
        }
        this.requests = requests;
        this.reviews = reviews;
        this.queries = queries;
        this.exporter = exporter;
    }

    public BudgetRequestResult submit(BudgetRequestDraft draft) { return requests.create(draft); }

    public BudgetRequestResult review(String id, String actor, BudgetRequestStatus status,
                                      String budgetKey, String comment) {
        return reviews.transition(id, actor, status, budgetKey, comment);
    }

    public java.util.List<BudgetRequest> list(BudgetRequestQuery query) { return queries.find(query); }
    public String export(BudgetRequestQuery query) { return exporter.export(queries.find(query)); }
}
