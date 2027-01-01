package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Storage boundary for immutable assessment history. */
public interface RiskAssessmentRepository {
    void add(RiskAssessment assessment);
    List<RiskAssessment> findBySubject(BurnoutSubject subject);
    List<RiskAssessment> findAll();
    int deleteBefore(long cutoff);
    int deleteBySubject(BurnoutSubject subject);
}
