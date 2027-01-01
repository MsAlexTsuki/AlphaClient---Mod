package com.alpharip.staffmod.prototypes.breakglass;

/** Optional status, requester and requested-scope filters. */
public final class BreakGlassRequestQuery {
    private final BreakGlassStatus status;
    private final String requesterId;
    private final BreakGlassScope scope;

    public BreakGlassRequestQuery(BreakGlassStatus status, String requesterId,
                                  BreakGlassScope scope) {
        this.status = status;
        this.requesterId = requesterId == null ? null : requesterId.trim();
        this.scope = scope;
    }

    public BreakGlassStatus getStatus() { return status; }
    public String getRequesterId() { return requesterId; }
    public BreakGlassScope getScope() { return scope; }
}
