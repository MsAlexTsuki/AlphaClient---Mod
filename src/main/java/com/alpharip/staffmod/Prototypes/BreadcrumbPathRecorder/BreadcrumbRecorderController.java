package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Caller-facing facade using a supplied position source; no game hooks are installed. */
public final class BreadcrumbRecorderController {
    private final BreadcrumbRecorderService service;
    private final BreadcrumbPositionSource source;
    public BreadcrumbRecorderController(BreadcrumbRecorderService service, BreadcrumbPositionSource source) {
        if (service == null || source == null) throw new IllegalArgumentException("Dependencies are required.");
        this.service = service; this.source = source;
    }
    public BreadcrumbRecordingSession start(String name) { return service.start(name, source.getWorldContext()); }
    public BreadcrumbSampleResult sampleCurrentPosition() {
        return service.observe(source.getPosition(), source.getWorldContext());
    }
    public void pause() { service.pause(); }
    public void resume() { service.resume(); }
    public BreadcrumbPath stopAndSave() { return service.complete(); }
    public void discard() { service.discard(); }
}
