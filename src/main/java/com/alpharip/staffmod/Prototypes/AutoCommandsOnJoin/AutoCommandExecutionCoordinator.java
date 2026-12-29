package com.alpharip.staffmod.autocommandsonjoin;

import java.util.*;
public final class AutoCommandExecutionCoordinator {
 public AutoCommandExecutionReport dispatch(JoinCommandPlan p,CommandDispatchGateway g){if(p==null||g==null)throw new IllegalArgumentException("plan and gateway are required");List<AutoCommandExecution> r=new ArrayList<AutoCommandExecution>();for(String c:p.getCommands()){try{CommandDispatchResult x=g.dispatch(c);r.add(x==null?new AutoCommandExecution(c,AutoCommandExecutionStatus.REJECTED,"Gateway returned no result."):new AutoCommandExecution(c,x.isAccepted()?AutoCommandExecutionStatus.ACCEPTED:AutoCommandExecutionStatus.REJECTED,x.getDetail()));}catch(RuntimeException ex){r.add(new AutoCommandExecution(c,AutoCommandExecutionStatus.REJECTED,ex.getClass().getSimpleName()));}}return new AutoCommandExecutionReport(p.getServerKey(),r);}
}