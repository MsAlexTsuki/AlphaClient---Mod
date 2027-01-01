package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Extracts two- or three-axis integer coordinates from untrusted chat text. */
public final class BeaconCoordinateParser {
    private static final Pattern COORDINATES = Pattern.compile(
        "(?<!\\d)(-?\\d{1,7})\\s*[, ]\\s*(-?\\d{1,7})"
        + "(?:\\s*[, ]\\s*(-?\\d{1,7}))?(?!\\d)"
    );

    public BeaconParseResult parseAll(String message, int maximumMatches) {
        if (message == null) {
            return result(BeaconParseStatus.INVALID_MESSAGE,
                "Chat message must not be null.", new ArrayList<BeaconCoordinateMatch>());
        }
        if (maximumMatches < 1) {
            throw new IllegalArgumentException("Maximum matches must be positive.");
        }

        List<BeaconCoordinateMatch> matches = new ArrayList<BeaconCoordinateMatch>();
        Matcher matcher = COORDINATES.matcher(message);
        while (matcher.find()) {
            if (matches.size() >= maximumMatches) {
                return result(BeaconParseStatus.TOO_MANY_COORDINATES,
                    "The message contains more coordinate matches than the configured limit.",
                    matches);
            }
            try {
                int x = Integer.parseInt(matcher.group(1));
                boolean hasY = matcher.group(3) != null;
                int y = hasY ? Integer.parseInt(matcher.group(2)) : 0;
                int z = hasY
                    ? Integer.parseInt(matcher.group(3))
                    : Integer.parseInt(matcher.group(2));
                BeaconCoordinate coordinate = new BeaconCoordinate(x, y, z, hasY);
                matches.add(new BeaconCoordinateMatch(
                    coordinate, matcher.start(), matcher.end()
                ));
            } catch (NumberFormatException ignored) {
                // A malformed numeric occurrence is skipped; other matches remain usable.
            }
        }

        if (matches.isEmpty()) {
            return result(BeaconParseStatus.NO_COORDINATES,
                "No supported coordinate pattern was found.", matches);
        }
        return result(BeaconParseStatus.SUCCESS,
            "Coordinate matches were extracted.", matches);
    }

    public BeaconCoordinate parseFirst(String message) {
        BeaconParseResult result = parseAll(message, 1);
        return result.hasMatches() ? result.getMatches().get(0).getCoordinate() : null;
    }

    private BeaconParseResult result(BeaconParseStatus status, String message,
                                     List<BeaconCoordinateMatch> matches) {
        return new BeaconParseResult(status, message, matches);
    }
}
