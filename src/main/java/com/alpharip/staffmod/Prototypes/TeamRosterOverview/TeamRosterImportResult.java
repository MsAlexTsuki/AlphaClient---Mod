package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
public final class TeamRosterImportResult {
 private final int received,insertedOrUpdated;
 public TeamRosterImportResult(int received,int changed){this.received=received;insertedOrUpdated=changed;}
 public int getReceived(){return received;}public int getInsertedOrUpdated(){return insertedOrUpdated;}
}
