package com.alpharip.staffmod.airmovementanalyzer;

public final class AirMovementObservationValidator {
    public boolean isValid(double value){return !Double.isNaN(value)&&!Double.isInfinite(value);}
}
