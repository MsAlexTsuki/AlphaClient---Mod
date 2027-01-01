package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Host-provided access check. This must use trusted identity and server-side authority. */
public interface BurnoutAccessAuthorizer {
    boolean canRead(String requesterId, BurnoutSubject subject);
    boolean canWrite(String requesterId, BurnoutSubject subject);
    boolean canViewAggregate(String requesterId);
}
