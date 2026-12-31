package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketTimingAnalyzer;
public final class PacketTimingReportFormatter {
    public String format(PacketTimingAnalysisResult result) {
        if (result == null) return "Packet timing analysis: no result supplied.";
        StringBuilder out = new StringBuilder("Packet timing analysis\n");
        if (!result.isValid()) {
            out.append("Invalid input\n");
            for (String message : result.getValidation().getMessages()) out.append("- ").append(message).append('\n');
            return out.toString();
        }
        PacketTimingStatistics stats = result.getStatistics();
        out.append("Timestamps: ").append(stats.getTimestampCount()).append('\n');
        out.append("Intervals: ").append(stats.getIntervalCount()).append('\n');
        out.append("Positive / zero / negative: ").append(stats.getPositiveIntervalCount()).append(" / ")
            .append(stats.getZeroIntervalCount()).append(" / ").append(stats.getNegativeIntervalCount()).append('\n');
        out.append("Exact total delta (ms): ").append(stats.getTotalDeltaMillis()).append('\n');
        out.append("Timestamp differences are observations, not proof of cheating.");
        return out.toString();
    }
}
