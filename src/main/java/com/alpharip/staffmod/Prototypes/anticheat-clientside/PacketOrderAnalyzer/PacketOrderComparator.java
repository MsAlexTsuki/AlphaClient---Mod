package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
/** Compares two snapshots without changing either sequence. */
public final class PacketOrderComparator {
 public PacketOrderComparison compare(PacketOrderSnapshot before,PacketOrderSnapshot after){if(before==null||after==null)throw new IllegalArgumentException("Both snapshots are required.");PacketOrderAnalysisResult a=new PacketOrderAnalysisService().analyze(before),b=new PacketOrderAnalysisService().analyze(after);return new PacketOrderComparison(a.isNonDecreasing(),b.isNonDecreasing(),before.size(),after.size());}
}