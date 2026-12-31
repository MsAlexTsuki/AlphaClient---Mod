package com.alpharip.staffmod.airmovementanalyzer;

import java.util.List;

public interface AirMovementObservationStore {
    boolean append(AirMovementObservation observation); List<AirMovementObservation> list(); void clear(); int size();
}
