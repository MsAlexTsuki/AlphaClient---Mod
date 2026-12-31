package com.alpharip.staffmod.autotip;

import java.util.*;
public final class AutoTipExecutionReport {
 private final List<AutoTipExecution> executions;
 public AutoTipExecutionReport(List<AutoTipExecution> e){executions=Collections.unmodifiableList(new ArrayList<AutoTipExecution>(e));}
 public List<AutoTipExecution> getExecutions(){return executions;}
 public int getAcceptedCount(){int n=0;for(AutoTipExecution e:executions)if(e.getStatus()==AutoTipExecutionStatus.ACCEPTED)n++;return n;}
 public int getRejectedCount(){return executions.size()-getAcceptedCount();}
}
