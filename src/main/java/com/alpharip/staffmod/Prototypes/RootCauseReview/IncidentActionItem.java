package com.alpharip.staffmod.prototypes.rootcausereview;

public final class IncidentActionItem {
    private final String id, description, owner;
    private final long createdAt;
    private IncidentActionStatus status;
    public IncidentActionItem(String id, String description, String owner, long createdAt) {
        this.id = IncidentReviewValidator.requireText(id, "id");
        this.description = IncidentReviewValidator.requireText(description, "description");
        this.owner = owner == null ? "Unassigned" : owner.trim();
        this.createdAt = createdAt;
        this.status = IncidentActionStatus.OPEN;
    }
    public String getId() { return id; }
    public String getDescription() { return description; }
    public String getOwner() { return owner; }
    public long getCreatedAt() { return createdAt; }
    public IncidentActionStatus getStatus() { return status; }
    public void setStatus(IncidentActionStatus status) { if (status == null) throw new IllegalArgumentException("status required"); this.status = status; }
}
