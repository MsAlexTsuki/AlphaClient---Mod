package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

import java.util.Locale;
import java.util.regex.Pattern;

final class PhishingTextMatcher {
    private static final Pattern SPACE = Pattern.compile("\\s+");
    private PhishingTextMatcher() { }

    static String normalize(String text) {
        return SPACE.matcher(text == null ? "" : text.toLowerCase(Locale.ROOT).trim()).replaceAll(" ");
    }

    static boolean containsAny(String text, String... terms) {
        for (String term : terms) if (text.contains(term)) return true;
        return false;
    }

    static boolean isRequesting(String text) {
        return containsAny(text, "send ", "share ", "give ", "provide ", "enter ",
                "type ", "reply with", "tell me", "submit ", "confirm with");
    }
}
