package com.alpharip.staffmod.chattimestampmod;
import java.util.regex.Pattern;
/** Detects a timestamp at the start of formatted or plain chat text. */
public final class ChatTimestampDuplicateDetector {
    private static final Pattern PREFIX = Pattern.compile(
        "^(?:§[0-9a-fk-or])?\\[(?:\\d{1,2}:)?\\d{1,2}:\\d{2}(?:\\s*[AP]M)?\\](?:\\s|$).*",
        Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    public boolean hasTimestamp(String message) {
        return message != null && PREFIX.matcher(message).matches();
    }
}
