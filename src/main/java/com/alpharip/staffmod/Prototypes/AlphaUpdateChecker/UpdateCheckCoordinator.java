package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdateCheckCoordinator {
    private final UpdateCheckerService service;
    private final UpdateCheckHistory history;
    private final UpdatePolicy policy;
    public UpdateCheckCoordinator(UpdateCheckerService service, UpdateCheckHistory history, UpdatePolicy policy) {
        if (service == null || history == null || policy == null) throw new IllegalArgumentException("Dependencies are required");
        this.service = service; this.history = history; this.policy = policy;
    }
    public UpdateCheckResult check(UpdateCheckRequest request) {
        if (request == null) return UpdateCheckResult.of(UpdateCheckStatus.INVALID_REQUEST, null, null, "Request is missing");
        if (!policy.isChannelAllowed(request.getChannel()))
            return UpdateCheckResult.of(UpdateCheckStatus.INVALID_REQUEST, request.getCurrentVersion(), null, "Requested update channel is disabled by policy");
        UpdateCheckResult result = service.check(request);
        history.add(result);
        return result;
    }
    public UpdateCheckHistory getHistory() { return history; }
}
