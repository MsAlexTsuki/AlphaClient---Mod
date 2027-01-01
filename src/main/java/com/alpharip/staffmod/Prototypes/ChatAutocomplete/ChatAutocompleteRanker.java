package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Produces deterministic suggestions: score first, then original insertion order. */
public final class ChatAutocompleteRanker {
    public List<ChatAutocompleteMatch> rank(List<ChatAutocompleteMatch> matches,
                                            int maximum) {
        if (matches == null || maximum < 0) {
            throw new IllegalArgumentException("Invalid ranking input.");
        }
        List<ChatAutocompleteMatch> ranked =
            new ArrayList<ChatAutocompleteMatch>(matches);
        Collections.sort(ranked, new Comparator<ChatAutocompleteMatch>() {
            @Override
            public int compare(ChatAutocompleteMatch left,
                               ChatAutocompleteMatch right) {
                int scoreOrder = Integer.compare(
                    right.getScore(), left.getScore()
                );
                if (scoreOrder != 0) {
                    return scoreOrder;
                }
                return Long.compare(
                    left.getRecord().getInsertionOrder(),
                    right.getRecord().getInsertionOrder()
                );
            }
        });
        if (ranked.size() > maximum) {
            ranked = new ArrayList<ChatAutocompleteMatch>(
                ranked.subList(0, maximum)
            );
        }
        return Collections.unmodifiableList(ranked);
    }
}
