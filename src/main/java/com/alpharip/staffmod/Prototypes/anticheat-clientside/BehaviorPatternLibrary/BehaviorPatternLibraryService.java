package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates pattern definitions and caller-supplied behavior-label observations. */
public final class BehaviorPatternLibraryService {
    private final BehaviorPatternLibrary library;
    private final BehaviorPatternMatcher matcher;
    private final Map<String, BehaviorPatternDefinition> definitions =
            new LinkedHashMap<String, BehaviorPatternDefinition>();

    public BehaviorPatternLibraryService() {
        this(new BehaviorPatternLibrary(), new BehaviorPatternMatcher());
    }

    public BehaviorPatternLibraryService(
            BehaviorPatternLibrary library,
            BehaviorPatternMatcher matcher) {
        if (library == null || matcher == null) {
            throw new IllegalArgumentException("Library and matcher are required.");
        }
        this.library = library;
        this.matcher = matcher;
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
        library.add(label);
        return true;
    }

    public synchronized List<BehaviorPatternMatch> findMatches() {
        List<BehaviorPatternMatch> matches = new ArrayList<BehaviorPatternMatch>();
        List<String> observations = library.snapshot();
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
        return library.snapshot();
    }

    public synchronized void clearObservations() {
        library.clear();
    }
}
