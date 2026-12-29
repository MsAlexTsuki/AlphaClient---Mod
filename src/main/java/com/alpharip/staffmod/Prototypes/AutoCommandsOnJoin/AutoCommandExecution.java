package com.alpharip.staffmod.autocommandsonjoin;

public final class AutoCommandExecution {
 private final String command,detail;private final AutoCommandExecutionStatus status;
 public AutoCommandExecution(String c,AutoCommandExecutionStatus s,String d){command=c;status=s;detail=d==null?"":d;}
 public String getCommand(){return command;}public AutoCommandExecutionStatus getStatus(){return status;}public String getDetail(){return detail;}
}