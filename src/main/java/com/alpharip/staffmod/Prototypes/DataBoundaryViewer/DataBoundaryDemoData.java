package com.alpharip.staffmod.prototypes.databoundaryviewer;

/** Synthetic examples only; none of these entries asserts a real Alpha data flow. */
public final class DataBoundaryDemoData {
    private DataBoundaryDemoData() { }

    public static void populate(DataBoundaryRegistry registry) {
        if (registry == null) throw new IllegalArgumentException("registry is required");
        registry.register(entry("profile-display", "Profile display preferences",
                "Illustrative example of locally selected profile presentation options.",
                DataBoundaryCategory.ACCOUNT, DataStorageType.GAME_CONFIG, DataSyncDirection.NONE,
                DataSensitivity.PERSONAL, DataRetentionPolicy.CONFIGURATION_LIFETIME,
                DataAccessScope.CLIENT_ONLY));
        registry.register(entry("hud-layout", "HUD layout",
                "Illustrative example of HUD positions and visibility settings.",
                DataBoundaryCategory.CONFIGURATION, DataStorageType.LOCAL_FILE, DataSyncDirection.NONE,
                DataSensitivity.PERSONAL, DataRetentionPolicy.UNTIL_CLEARED,
                DataAccessScope.CLIENT_ONLY));
        registry.register(entry("session-counters", "Session counters",
                "Illustrative example of counters held only while a session is active.",
                DataBoundaryCategory.GAMEPLAY, DataStorageType.MEMORY, DataSyncDirection.NONE,
                DataSensitivity.PERSONAL, DataRetentionPolicy.SESSION_ONLY,
                DataAccessScope.CLIENT_ONLY));
        registry.register(entry("staff-case-record", "Staff case record",
                "Illustrative server-managed staff record; actual Alpha implementation is not asserted.",
                DataBoundaryCategory.STAFF, DataStorageType.SERVER, DataSyncDirection.BIDIRECTIONAL,
                DataSensitivity.STAFF_ONLY, DataRetentionPolicy.SERVER_MANAGED,
                DataAccessScope.CLIENT_AND_SERVER));
        registry.register(entry("cosmetic-selection", "Cosmetic selection",
                "Illustrative example of a cosmetic selection associated with an account.",
                DataBoundaryCategory.COSMETIC, DataStorageType.SERVER, DataSyncDirection.DOWNLOAD,
                DataSensitivity.PERSONAL, DataRetentionPolicy.SERVER_MANAGED,
                DataAccessScope.CLIENT_AND_SERVER));
        registry.register(entry("diagnostic-buffer", "Diagnostic buffer",
                "Illustrative temporary diagnostic information retained in memory.",
                DataBoundaryCategory.DIAGNOSTIC, DataStorageType.MEMORY, DataSyncDirection.NONE,
                DataSensitivity.UNKNOWN, DataRetentionPolicy.SESSION_ONLY,
                DataAccessScope.CLIENT_ONLY));
    }

    private static DataBoundaryEntry entry(String id, String name, String description,
            DataBoundaryCategory category, DataStorageType storage, DataSyncDirection sync,
            DataSensitivity sensitivity, DataRetentionPolicy retention, DataAccessScope access) {
        return new DataBoundaryEntryBuilder(id, name).description(description)
                .category(category).storage(storage).sync(sync).sensitivity(sensitivity)
                .retention(retention).access(access).evidence(DataBoundaryEvidence.ILLUSTRATIVE)
                .sourceNote("Synthetic demonstration record; replace with source-verified metadata.")
                .build();
    }
}
