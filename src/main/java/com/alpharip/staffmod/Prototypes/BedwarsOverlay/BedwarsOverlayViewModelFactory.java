package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
public final class BedwarsOverlayViewModelFactory {
    public BedwarsOverlayViewModel create(BedwarsOverlaySnapshot s, BedwarsOverlayConfig c, long now) {
        if(s==null||c==null)throw new IllegalArgumentException("snapshot and config required");
        BedwarsOverlayValidation v=new BedwarsOverlayValidator().validate(s);
        if(!v.isValid())throw new IllegalArgumentException("invalid snapshot: "+v.getIssues().get(0).getCode());
        return new BedwarsOverlayViewModel(s.isEnabled()&&c.isEnabled()&&s.getStatus()==BedwarsOverlayMatchStatus.ACTIVE, s.getStatus().name(), c.showsTime()?duration(s.getElapsedSeconds(now)):"", c.showsBeds()?count(s.getOwnBeds()):"", c.showsBeds()?count(s.getEnemyBeds()):"", c.showsKills()?String.valueOf(s.getKills()):"", c.showsKills()?String.valueOf(s.getFinalKills()):"", c.showsTeam()?s.getTeamStatus():"", s.getRevision());
    }
    private String count(int n) {
        return n<0?"Unknown":String.valueOf(n);
    }
    private String duration(long n) {
        long h=n/3600, m=(n%3600)/60, s=n%60;
        return h>0?String.format("%d:%02d:%02d", h, m, s):String.format("%02d:%02d", m, s);
    }
}
