package com.alpharip.staffmod.chatbeacon;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Coordinates chat parsing, waypoint capture, filtering and distance views. */
public final class BeaconWaypointService {
    private final BeaconSettings settings;
    private final BeaconWaypointRepository repository;
    private final BeaconCoordinateParser parser;
    private final BeaconDistanceCalculator distanceCalculator;
    private final BeaconWaypointSorter sorter;

    public BeaconWaypointService() {
        this(BeaconSettings.defaults(), new InMemoryBeaconWaypointRepository());
    }

    public BeaconWaypointService(BeaconSettings settings,
                                 BeaconWaypointRepository repository) {
        if (settings == null || repository == null) {
            throw new IllegalArgumentException("Service dependencies are required.");
        }
        this.settings = settings;
        this.repository = repository;
        this.parser = new BeaconCoordinateParser();
        this.distanceCalculator = new BeaconDistanceCalculator();
        this.sorter = new BeaconWaypointSorter();
    }

    public BeaconCaptureResult capture(BeaconChatMessage message, String namePrefix) {
        if (!settings.isEnabled()) {
            return captureResult(BeaconCaptureStatus.DISABLED,
                "ChatBeacon is disabled.", new ArrayList<BeaconWaypoint>());
        }
        if (message == null) {
            return captureResult(BeaconCaptureStatus.INVALID_MESSAGE,
                "Chat message is invalid.", new ArrayList<BeaconWaypoint>());
        }
        String prefix = namePrefix == null ? "" : namePrefix.trim();
        if (prefix.isEmpty()) {
            return captureResult(BeaconCaptureStatus.INVALID_NAME,
                "A non-empty waypoint name prefix is required.",
                new ArrayList<BeaconWaypoint>());
        }

        BeaconParseResult parsed = parser.parseAll(
            message.getText(), settings.getMaximumMatchesPerMessage()
        );
        if (parsed.getStatus() == BeaconParseStatus.NO_COORDINATES) {
            return captureResult(BeaconCaptureStatus.NO_COORDINATES,
                parsed.getMessage(), new ArrayList<BeaconWaypoint>());
        }
        if (parsed.getStatus() == BeaconParseStatus.INVALID_MESSAGE) {
            return captureResult(BeaconCaptureStatus.INVALID_MESSAGE,
                parsed.getMessage(), new ArrayList<BeaconWaypoint>());
        }
        if (parsed.getStatus() == BeaconParseStatus.TOO_MANY_COORDINATES) {
            return captureResult(BeaconCaptureStatus.TOO_MANY_COORDINATES,
                parsed.getMessage(), new ArrayList<BeaconWaypoint>());
        }

        List<BeaconWaypoint> captured = new ArrayList<BeaconWaypoint>();
        int limit = settings.isCaptureMultipleMatches()
            ? parsed.getMatches().size() : Math.min(1, parsed.getMatches().size());
        for (int i = 0; i < limit; i++) {
            BeaconCoordinate coordinate = parsed.getMatches().get(i).getCoordinate();
            String name = limit == 1 ? prefix : prefix + " " + (i + 1);
            String source = settings.isIncludeSourceMessage() ? message.getText() : "";
            BeaconWaypoint waypoint = new BeaconWaypoint(
                UUID.randomUUID().toString(), name, coordinate, source,
                message.getReceivedAtMillis()
            );
            if (!repository.add(waypoint, settings.getMaximumWaypoints())) {
                BeaconCaptureStatus status = repository.snapshot().size()
                    >= settings.getMaximumWaypoints()
                    ? BeaconCaptureStatus.WAYPOINT_LIMIT_REACHED
                    : BeaconCaptureStatus.DUPLICATE_ID;
                return captureResult(status,
                    "A waypoint could not be added; previously captured entries remain stored.",
                    captured);
            }
            captured.add(waypoint);
        }
        return captureResult(BeaconCaptureStatus.SUCCESS,
            "Waypoint capture completed.", captured);
    }

    public BeaconWaypointSnapshot snapshot(BeaconWaypointQuery query,
                                           boolean sortNearestFirst) {
        if (query == null) {
            throw new IllegalArgumentException("Query must not be null.");
        }
        List<BeaconWaypointView> views = new ArrayList<BeaconWaypointView>();
        for (BeaconWaypoint waypoint : repository.snapshot()) {
            if (!waypoint.getName().toLowerCase(java.util.Locale.ROOT)
                    .contains(query.getNameContains().toLowerCase(java.util.Locale.ROOT))) {
                continue;
            }
            BeaconDistance distance = query.getOrigin() == null ? null
                : distanceCalculator.calculate(waypoint.getCoordinate(), query.getOrigin());
            views.add(new BeaconWaypointView(waypoint, distance));
        }
        List<BeaconWaypointView> ordered = sortNearestFirst
            ? sorter.sortByDistance(views) : sorter.sortByName(views);
        if (ordered.size() > query.getMaximumResults()) {
            ordered = new ArrayList<BeaconWaypointView>(
                ordered.subList(0, query.getMaximumResults())
            );
        }
        return new BeaconWaypointSnapshot(settings.isEnabled(),
            repository.snapshot().size(), ordered);
    }

    public boolean remove(String id) {
        return repository.remove(id);
    }

    public void clear() {
        repository.clear();
    }

    public BeaconSettings getSettings() { return settings; }

    private BeaconCaptureResult captureResult(BeaconCaptureStatus status,
                                              String message,
                                              List<BeaconWaypoint> captured) {
        return new BeaconCaptureResult(status, message, captured);
    }
}
