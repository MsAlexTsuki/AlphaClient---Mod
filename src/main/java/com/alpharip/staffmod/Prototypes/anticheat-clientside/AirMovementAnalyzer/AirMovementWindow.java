package com.alpharip.staffmod.airmovementanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class AirMovementWindow {
    private final List<AirMovementObservation> observations;
    public AirMovementWindow(List<AirMovementObservation> values){observations=Collections.unmodifiableList(new ArrayList<AirMovementObservation>(values));}
    public List<AirMovementObservation> getObservations(){return observations;} public int size(){return observations.size();}
}
