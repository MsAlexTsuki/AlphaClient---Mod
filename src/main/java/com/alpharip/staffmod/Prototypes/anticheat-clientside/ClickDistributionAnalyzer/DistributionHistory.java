package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.List;
/** Bounded analysis-history contract. */
public interface DistributionHistory {void add(DistributionHistoryEntry e);List<DistributionHistoryEntry>list();void clear();}
