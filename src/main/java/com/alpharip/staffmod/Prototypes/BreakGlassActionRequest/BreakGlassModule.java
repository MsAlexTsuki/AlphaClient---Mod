package com.alpharip.staffmod.prototypes.breakglass;

/** Composition root for the local-only break-glass review prototype. */
public final class BreakGlassModule {
    private final BreakGlassStore store;
    private final BreakGlassAuditStore audit;
    private final BreakGlassService service;
    private final BreakGlassQueryService queries;
    private final BreakGlassCsvExporter exporter;
    private final BreakGlassDiagnostics diagnostics;

    public BreakGlassModule(BreakGlassSettings settings,
                            BreakGlassReviewerAuthorizer authorizer) {
        if (settings == null || authorizer == null) {
            throw new IllegalArgumentException("settings and authorizer are required");
        }
        store = new InMemoryBreakGlassStore();
        audit = new InMemoryBreakGlassAuditStore(5000);
        service = new BreakGlassService(store, audit, authorizer,
                new BreakGlassRequestValidator(), settings,
                new SystemBreakGlassClock(), new UuidBreakGlassIdGenerator());
        queries = new BreakGlassQueryService(store);
        exporter = new BreakGlassCsvExporter();
        diagnostics = new BreakGlassDiagnostics();
    }

    public static BreakGlassModule createSafeDefaults() {
        return new BreakGlassModule(BreakGlassSettings.defaults(),
                new DenyAllBreakGlassReviewerAuthorizer());
    }

    public BreakGlassStore getStore() { return store; }
    public BreakGlassAuditStore getAuditStore() { return audit; }
    public BreakGlassService getService() { return service; }
    public BreakGlassQueryService getQueries() { return queries; }
    public BreakGlassCsvExporter getExporter() { return exporter; }
    public BreakGlassDiagnostics getDiagnostics() { return diagnostics; }
}
