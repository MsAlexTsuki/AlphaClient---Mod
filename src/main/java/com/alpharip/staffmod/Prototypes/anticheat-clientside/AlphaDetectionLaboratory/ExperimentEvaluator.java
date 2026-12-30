package com.alpharip.staffmod.alphadetectionlaboratory;

import java.util.List; /** Explicit evaluator boundary; implementations receive caller-supplied data only. */ public interface ExperimentEvaluator { ExperimentEvaluation evaluate(ExperimentDefinition definition,List<ExperimentObservation> observations) throws Exception; }
