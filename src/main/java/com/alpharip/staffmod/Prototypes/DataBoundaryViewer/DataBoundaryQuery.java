package com.alpharip.staffmod.prototypes.databoundaryviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Applies text matching, structured filters, and deterministic sorting. */
public final class DataBoundaryQuery {
    private final String searchText;
    private final DataBoundaryFilter filter;
    private final DataBoundarySortOrder sortOrder;

    public DataBoundaryQuery(String searchText, DataBoundaryFilter filter,
            DataBoundarySortOrder sortOrder) {
        this.searchText = searchText == null ? "" : searchText.trim();
        this.filter = filter == null ? DataBoundaryFilter.all() : filter;
        this.sortOrder = sortOrder == null ? DataBoundarySortOrder.NAME : sortOrder;
    }

    public static DataBoundaryQuery all() {
        return new DataBoundaryQuery("", DataBoundaryFilter.all(), DataBoundarySortOrder.NAME);
    }

    public DataBoundaryQuery withSearch(String value) {
        return new DataBoundaryQuery(value, filter, sortOrder);
    }
    public DataBoundaryQuery withFilter(DataBoundaryFilter value) {
        return new DataBoundaryQuery(searchText, value, sortOrder);
    }
    public DataBoundaryQuery withSort(DataBoundarySortOrder value) {
        return new DataBoundaryQuery(searchText, filter, value);
    }

    public List<DataBoundaryEntry> apply(DataBoundarySnapshot snapshot) {
        List<DataBoundaryEntry> result = new ArrayList<DataBoundaryEntry>();
        if (snapshot == null) return Collections.unmodifiableList(result);
        for (DataBoundaryEntry entry : snapshot.getEntries()) {
            if (filter.matches(entry) && matchesText(entry)) result.add(entry);
        }
        Collections.sort(result, comparator());
        return Collections.unmodifiableList(result);
    }

    private boolean matchesText(DataBoundaryEntry entry) {
        if (searchText.isEmpty()) return true;
        String needle = searchText.toLowerCase(Locale.ROOT);
        return contains(entry.getId(), needle) || contains(entry.getFeatureName(), needle)
                || contains(entry.getDescription(), needle) || contains(entry.getSourceNote(), needle);
    }

    private boolean contains(String value, String needle) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(needle);
    }

    private Comparator<DataBoundaryEntry> comparator() {
        return new Comparator<DataBoundaryEntry>() {
            @Override public int compare(DataBoundaryEntry left, DataBoundaryEntry right) {
                String a;
                String b;
                switch (sortOrder) {
                    case CATEGORY:
                        a = left.getCategory().getLabel(); b = right.getCategory().getLabel(); break;
                    case STORAGE:
                        a = left.getStorageType().getLabel(); b = right.getStorageType().getLabel(); break;
                    case SYNC:
                        a = left.getSyncDirection().getLabel(); b = right.getSyncDirection().getLabel(); break;
                    default:
                        a = left.getFeatureName(); b = right.getFeatureName(); break;
                }
                int primary = a.compareToIgnoreCase(b);
                return primary != 0 ? primary : left.getId().compareToIgnoreCase(right.getId());
            }
        };
    }

    public String getSearchText() { return searchText; }
    public DataBoundaryFilter getFilter() { return filter; }
    public DataBoundarySortOrder getSortOrder() { return sortOrder; }
}
