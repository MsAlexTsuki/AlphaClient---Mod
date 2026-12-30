package com.alpharip.staffmod.alphadetectionlaboratory;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
public final class ExperimentEvaluation { private final boolean successful; private final String summary; private final List<ExperimentMetric> metrics;
 public ExperimentEvaluation(boolean successful,String summary,List<ExperimentMetric> metrics){this.successful=successful;this.summary=summary;this.metrics=Collections.unmodifiableList(new ArrayList<ExperimentMetric>(metrics==null?Collections.<ExperimentMetric>emptyList():metrics));} public boolean isSuccessful(){return successful;} public String getSummary(){return summary;} public List<ExperimentMetric> getMetrics(){return metrics;} }
