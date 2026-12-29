package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.text.DecimalFormat;

public final class SurfaceMeasurementFormatter {
    private final DecimalFormat format = new DecimalFormat("0.###");
    public String format(SurfaceMeasurement m) {
        return "Surface " + m.getPolygonId() + ": area=" + format.format(m.getArea())
                + ", perimeter=" + format.format(m.getPerimeter());
    }
}
