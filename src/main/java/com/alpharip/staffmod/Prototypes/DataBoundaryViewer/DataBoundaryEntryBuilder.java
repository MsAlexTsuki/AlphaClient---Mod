package com.alpharip.staffmod.prototypes.databoundaryviewer;

/** Builder keeps record construction readable and validates required fields. */
public final class DataBoundaryEntryBuilder {
    String id;
    String featureName;
    String description;
    DataBoundaryCategory category = DataBoundaryCategory.OTHER;
    DataStorageType storageType = DataStorageType.UNKNOWN;
    DataSyncDirection syncDirection = DataSyncDirection.UNKNOWN;
    DataSensitivity sensitivity = DataSensitivity.UNKNOWN;
    DataRetentionPolicy retentionPolicy = DataRetentionPolicy.UNKNOWN;
    DataAccessScope accessScope = DataAccessScope.UNKNOWN;
    DataBoundaryEvidence evidence = DataBoundaryEvidence.UNKNOWN;
    String sourceNote = "";

    public DataBoundaryEntryBuilder(String id, String featureName) {
        this.id = id;
        this.featureName = featureName;
        this.description = "";
    }

    public DataBoundaryEntryBuilder description(String value) { description = value; return this; }
    public DataBoundaryEntryBuilder category(DataBoundaryCategory value) { category = value; return this; }
    public DataBoundaryEntryBuilder storage(DataStorageType value) { storageType = value; return this; }
    public DataBoundaryEntryBuilder sync(DataSyncDirection value) { syncDirection = value; return this; }
    public DataBoundaryEntryBuilder sensitivity(DataSensitivity value) { sensitivity = value; return this; }
    public DataBoundaryEntryBuilder retention(DataRetentionPolicy value) { retentionPolicy = value; return this; }
    public DataBoundaryEntryBuilder access(DataAccessScope value) { accessScope = value; return this; }
    public DataBoundaryEntryBuilder evidence(DataBoundaryEvidence value) { evidence = value; return this; }
    public DataBoundaryEntryBuilder sourceNote(String value) { sourceNote = value; return this; }

    public DataBoundaryEntry build() {
        DataBoundaryEntry entry = new DataBoundaryEntry(this);
        DataBoundaryValidator.requireValid(entry);
        return entry;
    }
}
