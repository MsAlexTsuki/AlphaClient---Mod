package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** An anonymized training prompt, evidence set, and hidden reference answer. */
public final class CalibrationSample {
    private final String id, prompt;
    private final List<String> evidence;
    private final CalibrationReferenceAnswer reference;
    public CalibrationSample(String id, String prompt, List<String> evidence, CalibrationReferenceAnswer reference) {
        this.id = required(id, "id"); this.prompt = required(prompt, "prompt");
        if (evidence == null || reference == null) throw new IllegalArgumentException("evidence and reference required");
        List<String> copy = new ArrayList<String>();
        for (String line : evidence) if (line != null && !line.trim().isEmpty()) copy.add(line.trim());
        this.evidence = Collections.unmodifiableList(copy); this.reference = reference;
    }
    public String getSampleId() { return id; }
    public String getPrompt() { return prompt; }
    public List<String> getEvidence() { return evidence; }
    public CalibrationReferenceAnswer getReferenceAnswer() { return reference; }
    private static String required(String s, String n) {
        if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException(n + " is required");
        return s.trim();
    }
}