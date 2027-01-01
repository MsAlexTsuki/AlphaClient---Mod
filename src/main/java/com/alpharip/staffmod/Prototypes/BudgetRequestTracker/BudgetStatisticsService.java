package com.alpharip.staffmod.prototypes.budget;

import java.math.BigDecimal;
import java.util.List;

/** Computes totals only within the requested currency; no implicit FX conversion occurs. */
public final class BudgetStatisticsService {
    private final BudgetRequestRepository requests;

    public BudgetStatisticsService(BudgetRequestRepository requests) {
        if (requests == null) throw new IllegalArgumentException("requests is required.");
        this.requests = requests;
    }

    public BudgetStatistics summarize(String currency) {
        BudgetMoney requested = new BudgetMoney(BigDecimal.ZERO, currency);
        BudgetMoney approved = new BudgetMoney(BigDecimal.ZERO, currency);
        int count = 0;
        int approvedCount = 0;
        int rejectedCount = 0;
        List<BudgetRequest> all = requests.findAll();
        for (BudgetRequest request : all) {
            if (!request.getRequested().getCurrency().equalsIgnoreCase(currency)) continue;
            count++;
            requested = requested.add(request.getRequested());
            if (request.getStatus() == BudgetRequestStatus.APPROVED) {
                approvedCount++;
                approved = approved.add(request.getRequested());
            }
            if (request.getStatus() == BudgetRequestStatus.REJECTED) rejectedCount++;
        }
        return new BudgetStatistics(count, approvedCount, rejectedCount, requested, approved);
    }
}
