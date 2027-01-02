package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.List;

public final class SpamSettingsValidator {
    public SpamSettingsValidation validate(SpamSettings s) {
        List<String> errors = new ArrayList<String>();
        if (s == null) {
            errors.add("Settings are required.");
            return new SpamSettingsValidation(errors);
        }
        if (s.getScoreThreshold() < 1 || s.getScoreThreshold() > 100) errors.add("scoreThreshold must be 1..100.");
        if (s.getMaxMessageLength() < 1 || s.getMaxMessageLength() > 12000) errors.add("maxMessageLength must be 1..12000.");
        if (s.getMaxPlayers() < 1 || s.getMaxPlayers() > 100000) errors.add("maxPlayers must be 1..100000.");
        if (s.getHistoryCapacity() < 1 || s.getHistoryCapacity() > 100000) errors.add("historyCapacity must be 1..100000.");
        if (s.getFloodWindowMillis() < 1L || s.getFloodWindowMillis() > 3600000L) errors.add("floodWindowMillis is out of range.");
        if (s.getFloodMessageLimit() < 2 || s.getFloodMessageLimit() > 10000) errors.add("floodMessageLimit must be 2..10000.");
        if (s.getDuplicateWindowMillis() < 0L || s.getDuplicateWindowMillis() > 86400000L) errors.add("duplicateWindowMillis is out of range.");
        if (Double.isNaN(s.getSimilarityThreshold()) || Double.isInfinite(s.getSimilarityThreshold())
                || s.getSimilarityThreshold() < 0.0 || s.getSimilarityThreshold() > 1.0) errors.add("similarityThreshold must be 0..1.");
        if (s.getRepeatedCharacterLimit() < 2 || s.getRepeatedCharacterLimit() > 1000) errors.add("repeatedCharacterLimit must be 2..1000.");
        if (s.getCapsMinimumLetters() < 1 || s.getCapsMinimumLetters() > 12000) errors.add("capsMinimumLetters is out of range.");
        if (Double.isNaN(s.getCapsRatioThreshold()) || Double.isInfinite(s.getCapsRatioThreshold())
                || s.getCapsRatioThreshold() < 0.0 || s.getCapsRatioThreshold() > 1.0) errors.add("capsRatioThreshold must be 0..1.");
        if (s.getLinkLimit() < 1 || s.getLinkLimit() > 1000) errors.add("linkLimit must be 1..1000.");
        if (s.getCooldownMillis() < 0L || s.getCooldownMillis() > 86400000L) errors.add("cooldownMillis is out of range.");
        return new SpamSettingsValidation(errors);
    }
}