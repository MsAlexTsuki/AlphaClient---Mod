package com.alpharip.staffmod.prototypes.databoundaryviewer;

/** Immutable optional filters; null means that dimension is unrestricted. */
public final class DataBoundaryFilter {
    private final DataBoundaryCategory category;
    private final DataStorageType storageType;
    private final DataSyncDirection syncDirection;
    private final DataSensitivity sensitivity;
    private final DataBoundaryEvidence evidence;

    public DataBoundaryFilter(DataBoundaryCategory category, DataStorageType storageType,
            DataSyncDirection syncDirection, DataSensitivity sensitivity,
            DataBoundaryEvidence evidence) {
        this.category = category;
        this.storageType = storageType;
        this.syncDirection = syncDirection;
        this.sensitivity = sensitivity;
        this.evidence = evidence;
    }

    public static DataBoundaryFilter all() {
        return new DataBoundaryFilter(null, null, null, null, null);
    }

    public DataBoundaryFilter withCategory(DataBoundaryCategory value) {
        return new DataBoundaryFilter(value, storageType, syncDirection, sensitivity, evidence);
    }
    public DataBoundaryFilter withStorage(DataStorageType value) {
        return new DataBoundaryFilter(category, value, syncDirection, sensitivity, evidence);
    }
    public DataBoundaryFilter withSync(DataSyncDirection value) {
        return new DataBoundaryFilter(category, storageType, value, sensitivity, evidence);
    }
    public DataBoundaryFilter withSensitivity(DataSensitivity value) {
        return new DataBoundaryFilter(category, storageType, syncDirection, value, evidence);
    }
    public DataBoundaryFilter withEvidence(DataBoundaryEvidence value) {
        return new DataBoundaryFilter(category, storageType, syncDirection, sensitivity, value);
    }

    public boolean matches(DataBoundaryEntry entry) {
        return entry != null
                && (category == null || category == entry.getCategory())
                && (storageType == null || storageType == entry.getStorageType())
                && (syncDirection == null || syncDirection == entry.getSyncDirection())
                && (sensitivity == null || sensitivity == entry.getSensitivity())
                && (evidence == null || evidence == entry.getEvidence());
    }

    public DataBoundaryCategory getCategory() { return category; }
    public DataStorageType getStorageType() { return storageType; }
    public DataSyncDirection getSyncDirection() { return syncDirection; }
    public DataSensitivity getSensitivity() { return sensitivity; }
    public DataBoundaryEvidence getEvidence() { return evidence; }
}
