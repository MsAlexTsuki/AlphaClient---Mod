package com.alpharip.staffmod.detectioncenter.scenariosimulator;
/** Feature-specific domain algorithms for DetectionScenarioSimulator: threshold-based scenario result summaries. */
public final class ScenarioSimulatorEngine {
 public static final class Result {public final int total,passed,failed;public final double passRate;private Result(int t,int p){total=t;passed=p;failed=t-p;passRate=t==0?0D:(double)p/t;}}
public Result run(java.util.List<Double> scores,double threshold){int total=0,passed=0;if(scores!=null)for(Double s:scores)if(s!=null&&!Double.isNaN(s)&&!Double.isInfinite(s)){total++;if(s>=threshold)passed++;}return new Result(total,passed);}
}