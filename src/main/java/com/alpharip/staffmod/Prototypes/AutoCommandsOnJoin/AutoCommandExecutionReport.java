package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class AutoCommandExecutionReport {
 private final String serverKey;private final List<AutoCommandExecution> executions;
 public AutoCommandExecutionReport(String k,List<AutoCommandExecution> e){serverKey=k;executions=Collections.unmodifiableList(new ArrayList<AutoCommandExecution>(e));}
 public String getServerKey(){return serverKey;}public List<AutoCommandExecution> getExecutions(){return executions;}
 public int getAcceptedCount(){int n=0;for(AutoCommandExecution e:executions)if(e.getStatus()==AutoCommandExecutionStatus.ACCEPTED)n++;return n;}
 public int getRejectedCount(){int n=0;for(AutoCommandExecution e:executions)if(e.getStatus()==AutoCommandExecutionStatus.REJECTED)n++;return n;}
}