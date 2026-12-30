package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class AirMovementAnalysisSnapshot {
    private final List<AirMovementObservation> observations; private final AirMovementStatistics statistics; private final AirMovementTrend trend; private final List<AirMovementEvent> events;
    public AirMovementAnalysisSnapshot(List<AirMovementObservation> observations,AirMovementStatistics statistics,AirMovementTrend trend,List<AirMovementEvent> events){this.observations=Collections.unmodifiableList(new ArrayList<AirMovementObservation>(observations));this.statistics=statistics;this.trend=trend;this.events=Collections.unmodifiableList(new ArrayList<AirMovementEvent>(events));}
    public List<AirMovementObservation> getObservations(){return observations;} public AirMovementStatistics getStatistics(){return statistics;} public AirMovementTrend getTrend(){return trend;} public List<AirMovementEvent> getEvents(){return events;}
}
