package com.alpharip.staffmod.prototypes.databoundaryviewer;

/** Immutable description of one declared data boundary. */
public final class DataBoundaryEntry {
    private final String id;
    private final String featureName;
    private final String description;
    private final DataBoundaryCategory category;
    private final DataStorageType storageType;
    private final DataSyncDirection syncDirection;
    private final DataSensitivity sensitivity;
    private final DataRetentionPolicy retentionPolicy;
    private final DataAccessScope accessScope;
    private final DataBoundaryEvidence evidence;
    private final String sourceNote;

    DataBoundaryEntry(DataBoundaryEntryBuilder builder) {
        this.id = builder.id;
        this.featureName = builder.featureName;
        this.description = builder.description;
        this.category = builder.category;
        this.storageType = builder.storageType;
        this.syncDirection = builder.syncDirection;
        this.sensitivity = builder.sensitivity;
        this.retentionPolicy = builder.retentionPolicy;
        this.accessScope = builder.accessScope;
        this.evidence = builder.evidence;
        this.sourceNote = builder.sourceNote;
    }

    public String getId() { return id; }
    public String getFeatureName() { return featureName; }
    public String getDescription() { return description; }
    public DataBoundaryCategory getCategory() { return category; }
    public DataStorageType getStorageType() { return storageType; }
    public DataSyncDirection getSyncDirection() { return syncDirection; }
    public DataSensitivity getSensitivity() { return sensitivity; }
    public DataRetentionPolicy getRetentionPolicy() { return retentionPolicy; }
    public DataAccessScope getAccessScope() { return accessScope; }
    public DataBoundaryEvidence getEvidence() { return evidence; }
    public String getSourceNote() { return sourceNote; }
}
