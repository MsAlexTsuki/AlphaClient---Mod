package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertSummary {
 private final int total,unseen,seen,dismissed;public AppealAlertSummary(int total,int unseen,int seen,int dismissed){this.total=total;this.unseen=unseen;this.seen=seen;this.dismissed=dismissed;}
 public int getTotal(){return total;}public int getUnseen(){return unseen;}public int getSeen(){return seen;}public int getDismissed(){return dismissed;}
}
