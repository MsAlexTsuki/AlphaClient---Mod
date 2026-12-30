package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Produces a readable descriptive report without assigning suspicion or verdicts. */
public final class NoFallReportFormatter {
 public String format(NoFallAnalysisResult result){if(result==null)return "NoFall analysis: no result.";StringBuilder b=new StringBuilder("NoFall observation review\n");
 b.append("Validation: ").append(result.getValidation()==null?"unavailable":result.getValidation().isValid()?"valid":"invalid").append('\n');
 if(result.getValidation()!=null)for(String issue:result.getValidation().getIssues())b.append("- ").append(issue).append('\n');
 if(!result.hasStatistics())return b.append("Statistics unavailable.").toString();NoFallStatistics s=result.getStatistics();
 b.append("Observations: ").append(s.getTotal()).append('\n').append("Landed / not landed: ").append(s.getLanded()).append(" / ").append(s.getNotLanded()).append('\n')
 .append("Damage reported / not reported: ").append(s.getDamageReported()).append(" / ").append(s.getNoDamageReported()).append('\n')
 .append("Landed without reported damage: ").append(s.getLandedWithoutDamage()).append('\n').append("Damage reported without landing: ").append(s.getDamageWithoutLanding()).append('\n')
 .append("Finite distance samples: ").append(s.getFiniteDistances()).append('\n').append("Average / minimum / maximum distance: ").append(s.getAverageDistance()).append(" / ").append(s.getMinimumDistance()).append(" / ").append(s.getMaximumDistance()).append('\n')
 .append("These are raw observation summaries, not evidence of cheating or proof of a NoFall violation.");return b.toString();}
}