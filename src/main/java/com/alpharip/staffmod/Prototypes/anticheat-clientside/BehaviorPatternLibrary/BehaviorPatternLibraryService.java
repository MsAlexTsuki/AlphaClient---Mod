package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates bounded pattern definitions and caller-supplied behavior-label observations. */
public final class BehaviorPatternLibraryService {
    private BehaviorPatternLibrary library;
    private final BehaviorPatternMatcher matcher;
    private final Map<String, BehaviorPatternDefinition> definitions =
            new LinkedHashMap<String, BehaviorPatternDefinition>();
    private final List<String> observations = new ArrayList<String>();
    private final int maximumObservations;

    public BehaviorPatternLibraryService() {
        this(new BehaviorPatternLibrary(), new BehaviorPatternMatcher(), 5000);
    }

    public BehaviorPatternLibraryService(
            BehaviorPatternLibrary library,
            BehaviorPatternMatcher matcher) {
        this(library, matcher, 5000);
    }

    public BehaviorPatternLibraryService(
            BehaviorPatternLibrary library,
            BehaviorPatternMatcher matcher,
            int maximumObservations) {
        if (library == null || matcher == null || maximumObservations < 1) {
            throw new IllegalArgumentException("Library, matcher and positive capacity are required.");
        }
        this.library = library;
        this.matcher = matcher;
        this.maximumObservations = maximumObservations;
        observations.addAll(library.snapshot());
        trim();
    }

    public synchronized boolean register(BehaviorPatternDefinition definition) {
        if (definition == null || definitions.containsKey(definition.getId())) {
            return false;
        }
        definitions.put(definition.getId(), definition);
        return true;
    }

    public synchronized boolean remove(String patternId) {
        return patternId != null && definitions.remove(patternId) != null;
    }

    public synchronized boolean record(String label) {
        if (label == null || label.trim().isEmpty()) {
            return false;
        }
        observations.add(label.trim());
        trim();
        rebuildLibrary();
        return true;
    }

    public synchronized List<BehaviorPatternMatch> findMatches() {
        List<BehaviorPatternMatch> matches = new ArrayList<BehaviorPatternMatch>();
        for (BehaviorPatternDefinition definition : definitions.values()) {
            matches.addAll(matcher.find(observations, definition));
        }
        return Collections.unmodifiableList(matches);
    }

    public synchronized List<BehaviorPatternDefinition> definitions() {
        return Collections.unmodifiableList(
                new ArrayList<BehaviorPatternDefinition>(definitions.values()));
    }

    public synchronized List<String> observations() {
        return Collections.unmodifiableList(new ArrayList<String>(observations));
    }

    public synchronized void clearObservations() {
        observations.clear();
        library.clear();
    }

    private void trim() {
        while (observations.size() > maximumObservations) {
            observations.remove(0);
        }
    }

    private void rebuildLibrary() {
        library.clear();
        for (String observation : observations) {
            library.add(observation);
        }
    }
}
