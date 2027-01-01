package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Fail-closed default: no personal or aggregate data access is granted. */
public final class DenyAllBurnoutAccessAuthorizer implements BurnoutAccessAuthorizer {
    @Override public boolean canRead(String requesterId, BurnoutSubject subject) { return false; }
    @Override public boolean canWrite(String requesterId, BurnoutSubject subject) { return false; }
    @Override public boolean canViewAggregate(String requesterId) { return false; }
}
