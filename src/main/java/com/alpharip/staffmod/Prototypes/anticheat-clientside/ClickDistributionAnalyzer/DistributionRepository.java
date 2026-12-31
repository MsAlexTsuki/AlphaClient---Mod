package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.List;
/** Replaceable dataset-storage contract. */
public interface DistributionRepository {boolean save(ClickDistributionDataset d);ClickDistributionDataset find(String id);List<ClickDistributionDataset>list();boolean remove(String id);void clear();}
