package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Coordinates record operations; memory changes only after a successful disk save. */
final class CoachingRecordManager {
    private static final int MAX_RECORDS = 500;
    private final CoachingStorage storage;
    private List<CoachingRecord> records = new ArrayList<CoachingRecord>();
    private boolean loaded;

    CoachingRecordManager(CoachingStorage storage) { this.storage = storage; }

    synchronized void load() throws IOException {
        if (!loaded) {
            List<CoachingRecord> candidate = storage.load();
            records = candidate;
            loaded = true;
        }
    }

    synchronized boolean isLoaded() { return loaded; }

    synchronized List<CoachingRecord> list(CoachingRecordQuery query) {
        List<CoachingRecord> result = new ArrayList<CoachingRecord>();
        for (CoachingRecord record : records) {
            if (query == null || query.matches(record)) result.add(record);
        }
        Collections.sort(result, new Comparator<CoachingRecord>() {
            @Override public int compare(CoachingRecord a, CoachingRecord b) {
                String da = a.getFollowUpDate().isEmpty() ? "9999-12-31" : a.getFollowUpDate();
                String db = b.getFollowUpDate().isEmpty() ? "9999-12-31" : b.getFollowUpDate();
                int dateOrder = da.compareTo(db);
                return dateOrder != 0 ? dateOrder : Long.compare(b.getUpdatedAt(), a.getUpdatedAt());
            }
        });
        return Collections.unmodifiableList(result);
    }

    synchronized void put(CoachingRecord record) throws IOException {
        requireLoaded();
        if (record == null) throw new IllegalArgumentException("Record is required");
        List<CoachingRecord> updated = copyWithout(record.getId());
        if (updated.size() >= MAX_RECORDS) throw new IllegalArgumentException("Record limit reached");
        updated.add(record);
        commit(updated);
    }

    synchronized void delete(String id) throws IOException {
        requireLoaded();
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Record ID is required");
        List<CoachingRecord> updated = copyWithout(id);
        if (updated.size() == records.size()) throw new IllegalArgumentException("Record not found");
        commit(updated);
    }

    synchronized CoachingBoardSnapshot snapshot(CoachingRecordQuery query) {
        List<CoachingRecord> filtered = list(query);
        return new CoachingBoardSnapshot(filtered, new CoachingRecordSummary(filtered, LocalDate.now()));
    }

    private List<CoachingRecord> copyWithout(String id) {
        List<CoachingRecord> copy = new ArrayList<CoachingRecord>();
        for (CoachingRecord record : records) if (!record.getId().equals(id)) copy.add(record);
        return copy;
    }

    private void requireLoaded() throws IOException {
        if (!loaded) throw new IOException("Data has not loaded; refusing to overwrite it");
    }

    private void commit(List<CoachingRecord> updated) throws IOException {
        storage.save(updated);
        records = updated;
    }
}
