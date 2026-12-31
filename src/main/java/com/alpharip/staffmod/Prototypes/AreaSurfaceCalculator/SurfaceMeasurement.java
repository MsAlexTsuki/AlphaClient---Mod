package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

/** Area, perimeter and axis-aligned bounds for one polygon. */
public final class SurfaceMeasurement {
    private final String polygonId;
    private final double area;
    private final double perimeter;
    private final double minX, minY, maxX, maxY;
    private final SurfacePoint centroid;

    public SurfaceMeasurement(String polygonId, double area, double perimeter,
            double minX, double minY, double maxX, double maxY, SurfacePoint centroid) {
        this.polygonId = polygonId; this.area = area; this.perimeter = perimeter;
        this.minX = minX; this.minY = minY; this.maxX = maxX; this.maxY = maxY;
        this.centroid = centroid;
    }
    public String getPolygonId() { return polygonId; }
    public double getArea() { return area; }
    public double getPerimeter() { return perimeter; }
    public double getMinX() { return minX; }
    public double getMinY() { return minY; }
    public double getMaxX() { return maxX; }
    public double getMaxY() { return maxY; }
    public SurfacePoint getCentroid() { return centroid; }
}
