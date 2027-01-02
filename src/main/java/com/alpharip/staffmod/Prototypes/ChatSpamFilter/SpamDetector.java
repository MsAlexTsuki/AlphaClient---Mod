package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.List;

public final class SpamDetector {
    private final SpamTextAnalyzer analyzer = new SpamTextAnalyzer();
    private final SpamSimilarity similarity = new SpamSimilarity();

    public List<SpamSignal> analyze(SpamRequest request, SpamPlayerState state, SpamSettings settings) {
        List<SpamSignal> signals = new ArrayList<SpamSignal>();
        String message = request.getMessage();
        if (state.getPreviousTimestamp() >= 0L) {
            long delta = request.getTimestamp() - state.getPreviousTimestamp();
            if (delta >= 0L && delta <= settings.getDuplicateWindowMillis()
                    && analyzer.normalize(message).equals(analyzer.normalize(state.getPreviousMessage()))) {
                signals.add(new SpamSignal(SpamCategory.DUPLICATE, 100, "Repeated the previous message."));
            } else if (delta >= 0L && delta <= settings.getDuplicateWindowMillis()
                    && similarity.score(message, state.getPreviousMessage()) >= settings.getSimilarityThreshold()) {
                signals.add(new SpamSignal(SpamCategory.SIMILARITY, 85, "Message is highly similar to the previous message."));
            }
        }
        if (state.getMessagesInWindow() + 1 > settings.getFloodMessageLimit()) {
            signals.add(new SpamSignal(SpamCategory.FLOOD, 90, "Message rate exceeded the configured window limit."));
        }
        int repeated = analyzer.longestRepeatedRun(message);
        if (repeated >= settings.getRepeatedCharacterLimit()) {
            signals.add(new SpamSignal(SpamCategory.REPEATED_CHARACTERS, 75, "Repeated character run: " + repeated));
        }
        int letters = 0;
        for (int i = 0; i < message.length(); i++) if (Character.isLetter(message.charAt(i))) letters++;
        double caps = analyzer.uppercaseRatio(message);
        if (letters >= settings.getCapsMinimumLetters() && caps >= settings.getCapsRatioThreshold()) {
            signals.add(new SpamSignal(SpamCategory.EXCESSIVE_CAPS, 65, "Uppercase letter ratio: " + caps));
        }
        int links = analyzer.countLinks(message);
        if (links > settings.getLinkLimit()) {
            signals.add(new SpamSignal(SpamCategory.LINK_FLOOD, 80, "Link count: " + links));
        }
        return signals;
    }
}