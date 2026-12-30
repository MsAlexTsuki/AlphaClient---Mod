package com.alpharip.staffmod.staffops.ideas;

/** Optional inclusive ranges for timestamps and finite expected/observed distances. */
public final class KnockbackQuery {private final Long minimumTimestamp,maximumTimestamp;private final Double minimumExpected,maximumExpected,minimumObserved,maximumObserved;
 public KnockbackQuery(Long minimumTimestamp,Long maximumTimestamp,Double minimumExpected,Double maximumExpected,Double minimumObserved,Double maximumObserved){this.minimumTimestamp=minimumTimestamp;this.maximumTimestamp=maximumTimestamp;this.minimumExpected=minimumExpected;this.maximumExpected=maximumExpected;this.minimumObserved=minimumObserved;this.maximumObserved=maximumObserved;}
 public Long getMinimumTimestamp(){return minimumTimestamp;}public Long getMaximumTimestamp(){return maximumTimestamp;}public Double getMinimumExpected(){return minimumExpected;}public Double getMaximumExpected(){return maximumExpected;}public Double getMinimumObserved(){return minimumObserved;}public Double getMaximumObserved(){return maximumObserved;}
}
