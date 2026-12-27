package com.alpharip.staffmod.Prototypes.AlphaReplayCore;
public final class ReplayValidator {
 public boolean isValidSession(ReplaySession s){if(s==null||s.getId()==null||s.getEvents()==null)return false;long previous=-1L;for(ReplayEvent e:s.getEvents()){if(e==null||e.getTimestampMillis()<previous)return false;previous=e.getTimestampMillis();}return true;}
 public void requireValidSession(ReplaySession s){if(!isValidSession(s))throw new IllegalArgumentException("Replay session is invalid");}
}
