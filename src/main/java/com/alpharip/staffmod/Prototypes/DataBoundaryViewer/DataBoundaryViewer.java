package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.List;

/** Standalone local prototype. No live feature scanner, persistence, or network adapter is attached. */
public final class DataBoundaryViewer {
    public static final String NAME = "Data Boundary Viewer";
    public static final String CATEGORY = "Security";
    public static final String STATUS = "PROTOTYPE";
    public static final boolean REQUIRES_SUPABASE = false;
    public static final boolean REQUIRES_SERVER_SUPPORT = false;

    private final DataBoundaryRegistry registry = new DataBoundaryRegistry();
    private DataBoundaryQuery query = DataBoundaryQuery.all();

    public DataBoundaryViewer() { DataBoundaryDemoData.populate(registry); }

    public DataBoundaryRegistry getRegistry() { return registry; }
    public DataBoundaryQuery getQuery() { return query; }
    public void setSearchText(String value) { query = query.withSearch(value); }
    public void setFilter(DataBoundaryFilter value) { query = query.withFilter(value); }
    public void setSortOrder(DataBoundarySortOrder value) { query = query.withSort(value); }

    public List<DataBoundaryEntry> getVisibleEntries() {
        return query.apply(registry.snapshot());
    }

    public DataBoundarySummary getSummary() {
        return DataBoundarySummary.from(registry.snapshot());
    }

    public DataBoundarySnapshot getSnapshot() { return registry.snapshot(); }
}
