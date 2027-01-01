package com.alpharip.staffmod.prototypes.budget;

import java.time.Instant;

/** Immutable request data and current workflow state. */
public final class BudgetRequest {
    private final String id;
    private final String requesterId;
    private final String title;
    private final String description;
    private final BudgetMoney requested;
    private final BudgetCategory category;
    private final Instant createdAt;
    private final Instant updatedAt;
    private final BudgetRequestStatus status;
    private final String reviewerId;
    private final String reviewComment;

    public BudgetRequest(String id, String requesterId, String title, String description,
                         BudgetMoney requested, BudgetCategory category, Instant createdAt,
                         Instant updatedAt, BudgetRequestStatus status, String reviewerId,
                         String reviewComment) {
        this.id = required(id, "id");
        this.requesterId = required(requesterId, "requesterId");
        this.title = required(title, "title");
        this.description = required(description, "description");
        if (requested == null || requested.isNegative() || category == null
                || createdAt == null || updatedAt == null || status == null) {
            throw new IllegalArgumentException("Request amount, category, timestamps and status are required.");
        }
        this.requested = requested;
        this.category = category;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
        this.reviewerId = reviewerId;
        this.reviewComment = reviewComment == null ? "" : reviewComment;
    }

    public BudgetRequest withStatus(BudgetRequestStatus next, String reviewer, String comment, Instant now) {
        return new BudgetRequest(id, requesterId, title, description, requested, category,
                createdAt, now, next, reviewer, comment);
    }

    private static String required(String value, String name) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(name + " is required.");
        return value.trim();
    }

    public String getId() { return id; }
    public String getRequesterId() { return requesterId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public BudgetMoney getRequested() { return requested; }
    public BudgetCategory getCategory() { return category; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public BudgetRequestStatus getStatus() { return status; }
    public String getReviewerId() { return reviewerId; }
    public String getReviewComment() { return reviewComment; }
}
