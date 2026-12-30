package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.List;
/** Storage boundary for scalar aim-change observations. */
public interface AimChangeRepository {
 boolean add(AimChangeSample sample); List<AimChangeSample> snapshot(); int size(); void clear();
}