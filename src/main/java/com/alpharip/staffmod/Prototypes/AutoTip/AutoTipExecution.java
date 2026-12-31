package com.alpharip.staffmod.autotip;

public final class AutoTipExecution {
 private final String ruleId,serverId,command,message; private final long attemptedAtMillis; private final AutoTipExecutionStatus status;
 public AutoTipExecution(String id,String server,String command,long at,AutoTipExecutionStatus status,String message){ruleId=id;serverId=server;this.command=command;attemptedAtMillis=at;this.status=status;this.message=message;}
 public String getRuleId(){return ruleId;} public String getServerId(){return serverId;} public String getCommand(){return command;}
 public long getAttemptedAtMillis(){return attemptedAtMillis;} public AutoTipExecutionStatus getStatus(){return status;} public String getMessage(){return message;}
}
