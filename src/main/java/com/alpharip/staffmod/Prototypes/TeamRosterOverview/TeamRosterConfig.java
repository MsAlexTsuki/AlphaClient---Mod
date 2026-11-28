package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
/** Local feature state only; it is not an authorization source. */
public final class TeamRosterConfig {
 private volatile boolean enabled=true;
 public boolean isEnabled(){return enabled;}public void setEnabled(boolean value){enabled=value;}
}
