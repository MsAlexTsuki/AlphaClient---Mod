package com.alpharip.staffmod.airmovementanalyzer;

import java.util.List;

/** Compatibility facade preserving the original raw-observation API. */
public final class AirMovementAnalyzer {
    private final AirMovementAnalysisService service;
    public AirMovementAnalyzer(){this(new InMemoryAirMovementObservationStore());}
    public AirMovementAnalyzer(AirMovementObservationStore store){service=new AirMovementAnalysisService(store);}
    public void addObservation(double value){service.addObservation(value);}
    public List<Double> getObservations(){return service.getObservationValues();}
    public int getObservationCount(){return service.getObservationCount();}
    public double getAverage(){return service.getStatistics().getAverage();}
    public void clear(){service.clear();}
    public AirMovementAnalysisService getService(){return service;}
}
