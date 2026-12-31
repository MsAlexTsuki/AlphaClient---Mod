package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

public final class SurfaceCalculationResult {
    public enum Status { SUCCESS, DISABLED, INVALID_INPUT, NOT_FOUND }
    private final Status status;
    private final SurfaceMeasurement measurement;
    private final String message;

    private SurfaceCalculationResult(Status status, SurfaceMeasurement measurement, String message) {
        this.status = status; this.measurement = measurement; this.message = message;
    }
    public static SurfaceCalculationResult success(SurfaceMeasurement value) {
        return new SurfaceCalculationResult(Status.SUCCESS, value, "");
    }
    public static SurfaceCalculationResult failure(Status status, String message) {
        return new SurfaceCalculationResult(status, null, message);
    }
    public Status getStatus() { return status; }
    public SurfaceMeasurement getMeasurement() { return measurement; }
    public String getMessage() { return message; }
    public boolean isSuccess() { return status == Status.SUCCESS; }
}
