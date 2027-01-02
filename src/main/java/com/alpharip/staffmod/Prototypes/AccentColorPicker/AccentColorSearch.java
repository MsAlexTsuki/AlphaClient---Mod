package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class AccentColorSearch {
    public List<AccentColor> search(List<AccentColor> colors, String query) {
        String term = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<AccentColor> matches = new ArrayList<AccentColor>();
        for (AccentColor color : colors) {
            if (term.isEmpty() || color.getName().toLowerCase(Locale.ROOT).contains(term)
                    || color.getId().toLowerCase(Locale.ROOT).contains(term)) {
                matches.add(color);
            }
        }
        return Collections.unmodifiableList(matches);
    }
}