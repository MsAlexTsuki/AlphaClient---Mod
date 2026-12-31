package com.alpharip.staffmod.Prototypes.BlockAttacks;
/** Integration boundary for a game event. The adapter must call cancel only when the policy blocks. */
public interface AttackEventAdapter {
    AttackContext toContext(Object gameEvent);
    void cancel(Object gameEvent);
}
