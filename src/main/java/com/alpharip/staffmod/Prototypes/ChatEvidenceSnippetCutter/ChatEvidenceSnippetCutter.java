package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatevidencesnippetcutter.EvidenceSnippetRequest;
import com.alpharip.staffmod.chatevidencesnippetcutter.EvidenceSnippetResult;
import com.alpharip.staffmod.chatevidencesnippetcutter.EvidenceSnippetService;
import com.alpharip.staffmod.chatevidencesnippetcutter.EvidenceSnippetSettings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original ChatEvidenceSnippetCutter idea.
 * Chat capture remains caller-driven; this class does not register Minecraft events.
 */
public final class ChatEvidenceSnippetCutter {
    public static final String NAME = "Chat Evidence Snippet Cutter";
    public static final String CATEGORY = "StaffMods";
    public static final String STATUS = "NEW";
    public static final String REQUIRED_ACCESS = "Unconfirmed";

    private final EvidenceSnippetService service;

    public ChatEvidenceSnippetCutter() {
        this(500);
    }

    public ChatEvidenceSnippetCutter(int max) {
        if (max < 1) {
            throw new IllegalArgumentException("max must be positive");
        }
        EvidenceSnippetSettings defaults = EvidenceSnippetSettings.defaults();
        this.service = new EvidenceSnippetService(
                new com.alpharip.staffmod.chatevidencesnippetcutter.InMemoryEvidenceSnippetRepository(),
                new EvidenceSnippetSettings(true, max,
                        Integer.MAX_VALUE,
                        max,
                        defaults.isRetainSourceLabels()),
                new com.alpharip.staffmod.chatevidencesnippetcutter.SystemEvidenceSnippetClock());
    }

    /** Appends one caller-supplied chat line; null input is ignored for compatibility. */
    public synchronized void append(String line) {
        if (line != null) {
            service.append(line);
        }
    }

    /** Returns the requested zero-based, end-exclusive range joined with newline characters. */
    public synchronized String cut(int startInclusive, int endExclusive) {
        EvidenceSnippetResult result = service.select(
                EvidenceSnippetRequest.byIndex(startInclusive, endExclusive));
        if (!result.isSuccessful()) {
            throw new IndexOutOfBoundsException("Invalid snippet range");
        }
        return result.getSnippet().toPlainText();
    }

    /** Returns an immutable copy of the current text lines. */
    public synchronized List<String> snapshot() {
        List<String> result = new ArrayList<String>();
        for (com.alpharip.staffmod.chatevidencesnippetcutter.EvidenceLine line
                : service.snapshot().getLines()) {
            result.add(line.getText());
        }
        return Collections.unmodifiableList(result);
    }

    /** Exposes the expanded service without changing the original facade methods. */
    public EvidenceSnippetService getService() {
        return service;
    }
}
