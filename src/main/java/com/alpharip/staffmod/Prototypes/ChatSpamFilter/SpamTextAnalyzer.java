package com.alpharip.staffmod.chatspamfilter;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SpamTextAnalyzer {
    private static final Pattern LINK = Pattern.compile("(?i)(https?://\\S+|www\\.\\S+)");
    private SpamTextAnalyzer() { }

    public int countLinks(String text) {
        Matcher matcher = LINK.matcher(text);
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }

    public int longestRepeatedRun(String text) {
        int longest = 0;
        int run = 0;
        char previous = 0;
        for (int i = 0; i < text.length(); i++) {
            char current = Character.toLowerCase(text.charAt(i));
            run = current == previous ? run + 1 : 1;
            previous = current;
            if (run > longest) longest = run;
        }
        return longest;
    }

    public double uppercaseRatio(String text) {
        int letters = 0;
        int upper = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                letters++;
                if (Character.isUpperCase(c)) upper++;
            }
        }
        return letters == 0 ? 0.0 : (double) upper / (double) letters;
    }

    public String normalize(String text) {
        return text.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
    }
}