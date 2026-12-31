package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.List;
public interface AppealReversalRepository {boolean add(AppealReversalRecord r);List<AppealReversalRecord> snapshot();void clear();}