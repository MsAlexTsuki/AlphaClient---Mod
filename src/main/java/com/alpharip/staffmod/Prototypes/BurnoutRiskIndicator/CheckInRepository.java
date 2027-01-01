package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.List;

/** Storage boundary for optional self-reported check-ins. */
public interface CheckInRepository {
    boolean add(WellbeingCheckIn checkIn);
    List<WellbeingCheckIn> findBySubject(BurnoutSubject subject);
    int deleteBefore(long cutoff);
    int deleteBySubject(BurnoutSubject subject);
}
