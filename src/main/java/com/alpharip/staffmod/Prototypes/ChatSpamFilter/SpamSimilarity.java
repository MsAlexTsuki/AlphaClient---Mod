package com.alpharip.staffmod.chatspamfilter;

import java.util.HashSet;
import java.util.Set;

public final class SpamSimilarity {
    public double score(String first, String second) {
        if (first == null || second == null) return 0.0;
        String a = normalize(first);
        String b = normalize(second);
        if (a.equals(b)) return 1.0;
        Set<String> left = tokens(a);
        Set<String> right = tokens(b);
        if (left.isEmpty() || right.isEmpty()) return 0.0;
        Set<String> intersection = new HashSet<String>(left);
        intersection.retainAll(right);
        Set<String> union = new HashSet<String>(left);
        union.addAll(right);
        return union.isEmpty() ? 0.0 : (double) intersection.size() / (double) union.size();
    }

    private String normalize(String text) { return text.trim().toLowerCase(java.util.Locale.ROOT).replaceAll("\\s+", " "); }
    private Set<String> tokens(String text) {
        Set<String> result = new HashSet<String>();
        for (String token : text.split("[^a-z0-9_]+")) if (!token.isEmpty()) result.add(token);
        return result;
    }
}