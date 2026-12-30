package com.alpharip.staffmod.detectioncenter.eventdeduplicator;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/** Produces a SHA-256 fingerprint from normalized event type and payload values. */
public final class EventDeduplicatorEngine {
    public String fingerprint(String eventType, String payload) {
        String type = eventType == null ? "" : eventType.trim().toLowerCase(java.util.Locale.ROOT);
        String body = payload == null ? "" : payload.trim().replaceAll("\\s+", " ").toLowerCase(java.util.Locale.ROOT);
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest((type + "|" + body).getBytes(StandardCharsets.UTF_8));
            char[] hex = new char[digest.length * 2];
            final char[] alphabet = "0123456789abcdef".toCharArray();
            for (int i = 0; i < digest.length; i++) {
                int value = digest[i] & 0xff;
                hex[i * 2] = alphabet[value >>> 4];
                hex[i * 2 + 1] = alphabet[value & 0x0f];
            }
            return new String(hex);
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException("SHA-256 is unavailable in this Java runtime.", impossible);
        }
    }
}
