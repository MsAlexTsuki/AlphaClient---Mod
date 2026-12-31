package com.alpharip.staffmod.Prototypes.BedwarsOverlay;
/** Caller-driven match state. No automatic server observation is performed. */
public final class BedwarsOverlayService {
    private final BedwarsOverlayStore store;
    private final BedwarsOverlayValidator validator=new BedwarsOverlayValidator();
    private boolean enabled=true;
    private BedwarsOverlayMatchStatus status=BedwarsOverlayMatchStatus.NOT_STARTED;
    private int own=-1, enemy=-1, kills, finalKills;
    private String team="Unknown";
    private long started, revision;
    public BedwarsOverlayService(BedwarsOverlayStore s) {
        if(s==null)throw new IllegalArgumentException("store required");
        store=s;
    }
    public synchronized BedwarsOverlayResult setEnabled(boolean v, long now) {
        enabled=v;
        return publish(now);
    }
    public synchronized BedwarsOverlayResult startMatch(long now) {
        if(now<0)return fail("INVALID_TIMESTAMP", now);
        started=Math.max(1, now);
        status=BedwarsOverlayMatchStatus.ACTIVE;
        own=enemy=-1;
        kills=finalKills=0;
        team="Unknown";
        return publish(now);
    }
    public synchronized BedwarsOverlayResult setBedCounts(int a, int b, long now) {
        own=a<0?-1:Math.min(a, 1000);
        enemy=b<0?-1:Math.min(b, 1000);
        return publish(now);
    }
    public synchronized BedwarsOverlayResult recordKill(boolean isFinal, long now) {
        if(kills==Integer.MAX_VALUE||(isFinal&&finalKills==Integer.MAX_VALUE))return fail("COUNTER_OVERFLOW", now);
        kills++;
        if(isFinal)finalKills++;
        return publish(now);
    }
    public synchronized BedwarsOverlayResult setTeamStatus(String v, long now) {
        team=v==null||v.trim().isEmpty()?"Unknown":v.trim();
        return publish(now);
    }
    public synchronized BedwarsOverlayResult finishMatch(long now) {
        status=BedwarsOverlayMatchStatus.FINISHED;
        return publish(now);
    }
    public synchronized BedwarsOverlayResult reset(long now) {
        status=BedwarsOverlayMatchStatus.NOT_STARTED;
        started=0;
        own=enemy=-1;
        kills=finalKills=0;
        team="Unknown";
        return publish(now);
    }
    public synchronized BedwarsOverlaySnapshot snapshot(long now) {
        return make(now, revision);
    }
    public synchronized BedwarsOverlaySnapshot loadLatest() {
        return store.loadLatest();
    }
    private BedwarsOverlayResult publish(long now) {
        BedwarsOverlaySnapshot candidate=make(now, revision+1);
        BedwarsOverlayValidation v=validator.validate(candidate);
        if(!v.isValid())return new BedwarsOverlayResult(false, "VALIDATION_FAILED", v, make(now, revision));
        revision++;
        BedwarsOverlaySnapshot accepted=make(now, revision);
        store.save(accepted);
        return new BedwarsOverlayResult(true, "OK", v, accepted);
    }
    private BedwarsOverlayResult fail(String c, long now) {
        BedwarsOverlaySnapshot x=make(Math.max(0, now), revision);
        return new BedwarsOverlayResult(false, c, validator.validate(x), x);
    }
    private BedwarsOverlaySnapshot make(long now, long rev) {
        return new BedwarsOverlaySnapshot(enabled, status, own, enemy, kills, finalKills, team, started, Math.max(0, now), rev);
    }
}
