package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.List;

public final class SurfaceStatistics {
    private final int count;
    private final double totalArea;
    private final double totalPerimeter;
    public SurfaceStatistics(List<SurfaceMeasurement> measurements) {
        int n = 0; double area = 0.0, perimeter = 0.0;
        for (SurfaceMeasurement m : measurements) { n++; area += m.getArea(); perimeter += m.getPerimeter(); }
        count = n; totalArea = area; totalPerimeter = perimeter;
    }
    public int getCount() { return count; }
    public double getTotalArea() { return totalArea; }
    public double getTotalPerimeter() { return totalPerimeter; }
    public double getAverageArea() { return count == 0 ? 0.0 : totalArea / count; }
}
