package com.alpharip.staffmod.Prototypes.BestMomentMarker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Thread-safe, caller-driven marker management. No recording or gameplay hooks
 * are connected; callers supply timestamps and labels.
 */
public final class MomentMarkerService {
    private final MomentMarkerStore store;
    private final MomentMarkerValidator validator = new MomentMarkerValidator();
    private final List<MomentMarkerEntry> entries = new ArrayList<MomentMarkerEntry>();

    private long nextId = 1L;
    private long revision;

    public MomentMarkerService(MomentMarkerStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store required");
        }
        this.store = store;

        MomentMarkerSnapshot stored = store.loadLatest();
        if (stored == null) {
            store.save(snapshot());
        } else {
            restore(stored);
        }
    }

    public synchronized MomentMarkerResult mark(long timestamp, String label) {
        if (nextId == Long.MAX_VALUE) {
            return result(false, "ID_EXHAUSTED", emptyValidation());
        }
        if (revision == Long.MAX_VALUE) {
            return result(false, "REVISION_EXHAUSTED", emptyValidation());
        }

        MomentMarkerEntry entry = new MomentMarkerEntry(nextId, timestamp, label, nextId);
        MomentMarkerValidation validation = validator.validate(entry);
        if (!validation.isValid()) {
            return result(false, "VALIDATION_FAILED", validation);
        }

        List<MomentMarkerEntry> updated = new ArrayList<MomentMarkerEntry>(entries);
        updated.add(entry);
        MomentMarkerSnapshot candidate = new MomentMarkerSnapshot(updated, revision + 1L);

        // Persist the candidate before publishing it to the live state.
        store.save(candidate);
        entries.clear();
        entries.addAll(updated);
        nextId++;
        revision++;

        return new MomentMarkerResult(true, "OK", validation, candidate);
    }

    public synchronized MomentMarkerResult remove(long id) {
        if (revision == Long.MAX_VALUE) {
            return result(false, "REVISION_EXHAUSTED", emptyValidation());
        }

        List<MomentMarkerEntry> updated = new ArrayList<MomentMarkerEntry>(entries);
        boolean removed = false;

        for (int index = 0; index < updated.size(); index++) {
            if (updated.get(index).getId() == id) {
                updated.remove(index);
                removed = true;
                break;
            }
        }

        if (!removed) {
            return result(false, "MARKER_NOT_FOUND", emptyValidation());
        }

        MomentMarkerSnapshot candidate = new MomentMarkerSnapshot(updated, revision + 1L);
        store.save(candidate);
        entries.clear();
        entries.addAll(updated);
        revision++;

        return new MomentMarkerResult(true, "OK", emptyValidation(), candidate);
    }

    public synchronized MomentMarkerResult removeAt(int index) {
        if (index < 0 || index >= entries.size()) {
            return result(false, "INDEX_OUT_OF_RANGE", emptyValidation());
        }
        return remove(entries.get(index).getId());
    }

    public synchronized MomentMarkerResult clear() {
        if (revision == Long.MAX_VALUE) {
            return result(false, "REVISION_EXHAUSTED", emptyValidation());
        }

        List<MomentMarkerEntry> empty = Collections.emptyList();
        MomentMarkerSnapshot candidate = new MomentMarkerSnapshot(empty, revision + 1L);
        store.save(candidate);
        entries.clear();
        revision++;

        return new MomentMarkerResult(true, "OK", emptyValidation(), candidate);
    }

    public synchronized MomentMarkerSnapshot snapshot() {
        return new MomentMarkerSnapshot(entries, revision);
    }

    public synchronized MomentMarkerSnapshot loadLatest() {
        return store.loadLatest();
    }

    public synchronized List<MomentMarkerEntry> findBetween(
            long startInclusive,
            long endInclusive) {
        List<MomentMarkerEntry> found = new ArrayList<MomentMarkerEntry>();
        if (startInclusive > endInclusive) {
            return Collections.unmodifiableList(found);
        }

        for (MomentMarkerEntry entry : entries) {
            if (entry.getTimestamp() >= startInclusive
                    && entry.getTimestamp() <= endInclusive) {
                found.add(entry);
            }
        }
        return Collections.unmodifiableList(found);
    }

    private void restore(MomentMarkerSnapshot stored) {
        if (stored.getRevision() < 0L) {
            throw new IllegalStateException("Stored marker revision cannot be negative");
        }

        Set<Long> ids = new HashSet<Long>();
        long highestId = 0L;
        for (MomentMarkerEntry entry : stored.getEntries()) {
            MomentMarkerValidation validation = validator.validate(entry);
            if (!validation.isValid()) {
                throw new IllegalStateException(
                        "Stored marker snapshot contains an invalid entry");
            }
            if (!ids.add(Long.valueOf(entry.getId()))) {
                throw new IllegalStateException(
                        "Stored marker snapshot contains duplicate IDs");
            }
            highestId = Math.max(highestId, entry.getId());
        }

        nextId = highestId == Long.MAX_VALUE ? Long.MAX_VALUE : highestId + 1L;
        entries.addAll(stored.getEntries());
        revision = stored.getRevision();
    }

    private MomentMarkerResult result(
            boolean success,
            String code,
            MomentMarkerValidation validation) {
        return new MomentMarkerResult(success, code, validation, snapshot());
    }

    private MomentMarkerValidation emptyValidation() {
        return new MomentMarkerValidation(Collections.<MomentMarkerIssue>emptyList());
    }
}
