package com.alpharip.staffmod.staffops.ideas;

/** Formats descriptive output without inventing a cheat verdict or universal score. */
public final class MovementConsistencyReportFormatter {
    public String format(MovementConsistencyAnalysisResult result){
        if(result==null)return "Movement consistency analysis: no result supplied.";
        StringBuilder out=new StringBuilder("Movement consistency analysis\n");
        MovementConsistencyValidation validation=result.getValidation();
        out.append("Validation: ").append(validation!=null&&validation.isValid()?"valid":"invalid").append('\n');
        if(validation!=null)for(String message:validation.getMessages())out.append("- ").append(message).append('\n');
        MovementConsistencyStatistics s=result.getStatistics();
        if(s==null)return out.append("Statistics: unavailable.").toString();
        out.append("Values: ").append(s.getCount()).append('\n')
           .append("Minimum / maximum: ").append(s.getMinimum()).append(" / ").append(s.getMaximum()).append('\n')
           .append("Mean / median: ").append(s.getMean()).append(" / ").append(s.getMedian()).append('\n')
           .append("Variance / standard deviation: ").append(s.getVariance()).append(" / ").append(s.getStandardDeviation()).append('\n')
           .append("Mean absolute deviation: ").append(s.getMeanAbsoluteDeviation()).append('\n')
           .append("Coefficient of variation: ").append(s.getCoefficientOfVariation()).append('\n')
           .append("Adjacent rising / falling / equal: ").append(s.getRisingTransitions()).append(" / ")
           .append(s.getFallingTransitions()).append(" / ").append(s.getEqualTransitions()).append('\n')
           .append("Interpretation: descriptive statistics only; units and expected movement semantics are unspecified.");
        return out.toString();
    }
}
