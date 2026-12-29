package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

import java.util.ArrayList;
import java.util.List;

public final class SurfaceCalculatorService {
    private final SurfaceCalculatorSettings settings;
    private final SurfaceRepository repository;
    private final SurfaceValidator validator = new SurfaceValidator();
    private final SurfaceGeometry geometry = new SurfaceGeometry();
    private final SurfaceClock clock;
    private final SurfaceEventHistory history = new SurfaceEventHistory(256);

    public SurfaceCalculatorService() {
        this(SurfaceCalculatorSettings.defaults(),
                new InMemorySurfaceRepository(SurfaceCalculatorSettings.defaults().getMaxPolygons()),
                new SystemSurfaceClock());
    }
    public SurfaceCalculatorService(SurfaceCalculatorSettings settings, SurfaceRepository repository, SurfaceClock clock) {
        this.settings = settings; this.repository = repository; this.clock = clock;
    }
    public synchronized SurfaceCalculationResult register(SurfacePolygon polygon) {
        if (!settings.isEnabled()) return SurfaceCalculationResult.failure(SurfaceCalculationResult.Status.DISABLED, "Calculator is disabled.");
        String error = validator.validate(polygon, settings.getMaxVertices());
        if (error != null) return SurfaceCalculationResult.failure(SurfaceCalculationResult.Status.INVALID_INPUT, error);
        boolean existed = repository.get(polygon.getId()) != null;
        if (!repository.put(polygon)) return SurfaceCalculationResult.failure(SurfaceCalculationResult.Status.INVALID_INPUT, "Polygon capacity reached.");
        history.add(new SurfaceEvent(existed ? SurfaceEventType.UPDATED : SurfaceEventType.REGISTERED, polygon.getId(), clock.now()));
        return SurfaceCalculationResult.success(geometry.measure(polygon));
    }
    public synchronized SurfaceCalculationResult measure(String id) {
        if (!settings.isEnabled()) return SurfaceCalculationResult.failure(SurfaceCalculationResult.Status.DISABLED, "Calculator is disabled.");
        SurfacePolygon polygon = repository.get(id);
        if (polygon == null) return SurfaceCalculationResult.failure(SurfaceCalculationResult.Status.NOT_FOUND, "Polygon not found.");
        SurfaceMeasurement result = geometry.measure(polygon);
        history.add(new SurfaceEvent(SurfaceEventType.MEASURED, id, clock.now()));
        return SurfaceCalculationResult.success(result);
    }
    public synchronized List<SurfaceMeasurement> measureAll(SurfaceQuery query) {
        List<SurfaceMeasurement> result = new ArrayList<SurfaceMeasurement>();
        for (SurfacePolygon polygon : new SurfaceFilter().apply(repository.snapshot(), query))
            result.add(geometry.measure(polygon));
        return result;
    }
    public synchronized boolean remove(String id) {
        boolean removed = repository.remove(id);
        if (removed) history.add(new SurfaceEvent(SurfaceEventType.REMOVED, id, clock.now()));
        return removed;
    }
    public synchronized SurfaceStatistics statistics() { return new SurfaceStatistics(measureAll(null)); }
    public synchronized List<SurfacePolygon> snapshot() { return repository.snapshot(); }
    public synchronized List<SurfaceEvent> history() { return history.snapshot(); }
    public synchronized void clear() {
        repository.clear(); history.add(new SurfaceEvent(SurfaceEventType.CLEARED, "", clock.now()));
    }
}
