package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Storage boundary for observations. Implementations must enforce subject scoping. */
public interface ObservationRepository {
    boolean add(BurnoutObservation observation);
    List<BurnoutObservation> findBySubject(BurnoutSubject subject);
    List<BurnoutObservation> findAll();
    int deleteBefore(long cutoff);
    int deleteBySubject(BurnoutSubject subject);
}
