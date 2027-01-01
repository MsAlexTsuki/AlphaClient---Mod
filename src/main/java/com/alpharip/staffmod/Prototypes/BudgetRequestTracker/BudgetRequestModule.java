package com.alpharip.staffmod.prototypes.budget;

import java.time.Clock;

/** Composition root for a complete in-memory prototype. */
public final class BudgetRequestModule {
    private final BudgetRequestRepository requests = new InMemoryBudgetRequestRepository();
    private final BudgetAllocationRepository budgets = new InMemoryBudgetAllocationRepository();
    private final BudgetAuditRepository audit = new InMemoryBudgetAuditRepository();
    private final BudgetReviewerAuthorizer authorizer;
    private final BudgetRequestService requestService;
    private final BudgetReviewService reviewService;
    private final BudgetAdministrationService administration;
    private final BudgetExpenditureService expenditure;
    private final BudgetRequestQueryService queries;
    private final BudgetStatisticsService statistics;

    public BudgetRequestModule(BudgetReviewerAuthorizer authorizer, Clock clock) {
        if (authorizer == null || clock == null) throw new IllegalArgumentException("Authorization and clock are required.");
        this.authorizer = authorizer;
        requestService = new BudgetRequestService(requests, audit, clock);
        reviewService = new BudgetReviewService(requests, budgets, audit, authorizer,
                new DefaultBudgetApprovalPolicy(), clock);
        administration = new BudgetAdministrationService(budgets, audit, authorizer, clock);
        expenditure = new BudgetExpenditureService(budgets, audit, authorizer, clock);
        queries = new BudgetRequestQueryService(requests);
        statistics = new BudgetStatisticsService(requests);
    }

    public BudgetRequestRepository getRequestRepository() { return requests; }
    public BudgetAllocationRepository getBudgetRepository() { return budgets; }
    public BudgetAuditRepository getAuditRepository() { return audit; }
    public BudgetReviewerAuthorizer getAuthorizer() { return authorizer; }
    public BudgetRequestService getRequestService() { return requestService; }
    public BudgetReviewService getReviewService() { return reviewService; }
    public BudgetAdministrationService getAdministrationService() { return administration; }
    public BudgetExpenditureService getExpenditureService() { return expenditure; }
    public BudgetRequestQueryService getQueryService() { return queries; }
    public BudgetStatisticsService getStatisticsService() { return statistics; }
}
