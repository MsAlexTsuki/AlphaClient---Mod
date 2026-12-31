package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
import java.util.*;
public final class BackupTestReport {
 private final BackupTestStatus status;private final List<BackupTestIssue> issues;private final int checked;
 public BackupTestReport(BackupTestStatus s,List<BackupTestIssue> i,int c){status=s;issues=Collections.unmodifiableList(new ArrayList<BackupTestIssue>(i));checked=c;}
 public boolean isPassed(){return status==BackupTestStatus.PASSED;} public BackupTestStatus getStatus(){return status;} public List<BackupTestIssue> getIssues(){return issues;} public int getCheckedEntries(){return checked;}
 public String toSummary(){return status+" — checked "+checked+" entries; "+issues.size()+" issue(s).";}
}