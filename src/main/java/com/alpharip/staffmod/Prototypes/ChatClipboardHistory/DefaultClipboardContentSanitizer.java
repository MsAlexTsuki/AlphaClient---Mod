package com.alpharip.staffmod.chatclipboardhistory;

import java.util.regex.Pattern;

/**
 * Conservative text redaction for common email, IPv4, and labelled secret values.
 * Pattern-based redaction is best-effort and is not a guarantee that all secrets are removed.
 */
public final class DefaultClipboardContentSanitizer implements ClipboardContentSanitizer {
    private static final Pattern EMAIL = Pattern.compile(
        "(?i)\\b[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}\\b");
    private static final Pattern IPV4 = Pattern.compile(
        "\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");
    private static final Pattern SECRET = Pattern.compile(
        "(?i)\\b(password|passwd|token|secret|api[_-]?key)\\s*[:=]\\s*[^\\s,;]+");

    @Override
    public String sanitize(String text) {
        if (text == null) return "";
        String value = SECRET.matcher(text).replaceAll("$1=[REDACTED]");
        value = EMAIL.matcher(value).replaceAll("[EMAIL]");
        return IPV4.matcher(value).replaceAll("[IP]");
    }
}
