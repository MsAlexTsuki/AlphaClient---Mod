package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.List;

public interface SurfaceRepository {
    boolean put(SurfacePolygon polygon);
    SurfacePolygon get(String id);
    List<SurfacePolygon> snapshot();
    boolean remove(String id);
    void clear();
}
