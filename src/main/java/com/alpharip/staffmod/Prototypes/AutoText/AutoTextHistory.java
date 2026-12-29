package com.alpharip.staffmod.autotext;

import java.util.List;
public interface AutoTextHistory {void record(AutoTextUsageRecord record);List<AutoTextUsageRecord> recent(int limit);}