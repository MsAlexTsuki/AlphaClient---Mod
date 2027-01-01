package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Parses recognized legacy codes without discarding unknown or incomplete sequences. */
public final class FormattingParser {
    public List<FormattingToken> parse(String input, boolean allowAmpersandPrefix) {
        if (input == null || input.isEmpty()) return Collections.emptyList();
        List<FormattingToken> tokens = new ArrayList<FormattingToken>();
        StringBuilder plain = new StringBuilder();
        for (int index = 0; index < input.length(); index++) {
            char prefix = input.charAt(index);
            boolean recognizedPrefix = prefix == '\u00a7' || (allowAmpersandPrefix && prefix == '&');
            if (recognizedPrefix && index + 1 < input.length()) {
                FormattingCode code = FormattingCode.fromCode(input.charAt(index + 1));
                if (code != null) {
                    flushText(tokens, plain);
                    tokens.add(FormattingToken.code(code));
                    index++;
                    continue;
                }
            }
            plain.append(prefix);
        }
        flushText(tokens, plain);
        return Collections.unmodifiableList(tokens);
    }

    private void flushText(List<FormattingToken> tokens, StringBuilder text) {
        if (text.length() > 0) {
            tokens.add(FormattingToken.text(text.toString()));
            text.setLength(0);
        }
    }
}
