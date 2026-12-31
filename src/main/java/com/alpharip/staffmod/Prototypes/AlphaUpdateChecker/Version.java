package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

import java.util.ArrayList;
import java.util.List;

/** Numeric dotted-version comparison with optional prerelease suffix ordering. */
public final class Version implements Comparable<Version> {
    private final List<Integer> parts;
    private final String prerelease;
    private Version(List<Integer> parts, String prerelease) { this.parts = parts; this.prerelease = prerelease; }
    public static Version parse(String input) {
        if (input == null) throw new IllegalArgumentException("Version is required");
        String value = input.trim();
        if (value.startsWith("v") || value.startsWith("V")) value = value.substring(1);
        String[] split = value.split("-", 2);
        String[] numbers = split[0].split("\\.", -1);
        if (numbers.length == 0) throw new IllegalArgumentException("Invalid version");
        List<Integer> parts = new ArrayList<Integer>();
        for (String number : numbers) {
            if (number.isEmpty() || !number.matches("[0-9]+")) throw new IllegalArgumentException("Invalid version: " + input);
            try { parts.add(Integer.valueOf(number)); }
            catch (NumberFormatException ex) { throw new IllegalArgumentException("Version component is too large", ex); }
        }
        String pre = split.length > 1 ? split[1] : null;
        if (pre != null && !pre.matches("[0-9A-Za-z.-]+")) throw new IllegalArgumentException("Invalid prerelease suffix");
        return new Version(parts, pre);
    }
    public int compareTo(Version other) {
        int count = Math.max(parts.size(), other.parts.size());
        for (int i = 0; i < count; i++) {
            int a = i < parts.size() ? parts.get(i).intValue() : 0;
            int b = i < other.parts.size() ? other.parts.get(i).intValue() : 0;
            if (a != b) return a < b ? -1 : 1;
        }
        if (prerelease == null) return other.prerelease == null ? 0 : 1;
        if (other.prerelease == null) return -1;
        return prerelease.compareToIgnoreCase(other.prerelease);
    }
    public String toString() {
        StringBuilder out = new StringBuilder();
        for (Integer part : parts) { if (out.length() > 0) out.append('.'); out.append(part); }
        if (prerelease != null) out.append('-').append(prerelease);
        return out.toString();
    }
}
