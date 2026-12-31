package com.alpharip.staffmod.autocommandsonjoin;

public final class AutoCommandFormatter {
 public String format(AutoCommandExecutionReport r){if(r==null)throw new IllegalArgumentException("report");StringBuilder b=new StringBuilder("Server: ").append(r.getServerKey()).append("\nAccepted: ").append(r.getAcceptedCount()).append("\nRejected: ").append(r.getRejectedCount());for(AutoCommandExecution e:r.getExecutions())b.append("\n").append(e.getStatus()).append(" ").append(e.getCommand()).append(e.getDetail().isEmpty()?"":" — "+e.getDetail());return b.toString();}
}