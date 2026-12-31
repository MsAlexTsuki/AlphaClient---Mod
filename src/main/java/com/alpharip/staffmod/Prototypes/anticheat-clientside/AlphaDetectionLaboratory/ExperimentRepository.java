package com.alpharip.staffmod.alphadetectionlaboratory;

import java.util.List; public interface ExperimentRepository { void saveDefinition(ExperimentDefinition definition); ExperimentDefinition getDefinition(String id); List<ExperimentDefinition> getDefinitions(); void saveRun(ExperimentRun run); List<ExperimentRun> getRuns(String experimentId); void clear(); }
