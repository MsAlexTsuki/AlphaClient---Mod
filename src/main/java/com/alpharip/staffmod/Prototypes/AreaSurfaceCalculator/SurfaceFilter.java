package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.ArrayList;
import java.util.List;

public final class SurfaceFilter {
    public List<SurfacePolygon> apply(List<SurfacePolygon> source, SurfaceQuery query) {
        List<SurfacePolygon> result = new ArrayList<SurfacePolygon>();
        String needle = query == null ? "" : query.getIdContains().toLowerCase();
        for (SurfacePolygon polygon : source)
            if (polygon.getId().toLowerCase().contains(needle)) result.add(polygon);
        return result;
    }
}
