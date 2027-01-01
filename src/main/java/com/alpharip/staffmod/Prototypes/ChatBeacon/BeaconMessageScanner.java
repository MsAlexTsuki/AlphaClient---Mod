package com.alpharip.staffmod.chatbeacon;

/** Thin scanner boundary for chat text, intentionally independent of Forge events. */
public final class BeaconMessageScanner {
    private final BeaconCoordinateParser parser;

    public BeaconMessageScanner(BeaconCoordinateParser parser) {
        if (parser == null) {
            throw new IllegalArgumentException("Parser must not be null.");
        }
        this.parser = parser;
    }

    public BeaconParseResult scan(BeaconChatMessage message, int maximumMatches) {
        if (message == null) {
            return new BeaconParseResult(BeaconParseStatus.INVALID_MESSAGE,
                "Chat message must not be null.",
                java.util.Collections.<BeaconCoordinateMatch>emptyList());
        }
        return parser.parseAll(message.getText(), maximumMatches);
    }
}
