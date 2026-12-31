package com.alpharip.staffmod.SafeLogoutAdvisor;
import java.util.List;

public interface NearbyEnemySource {
    /** Return only players already classified as enemies by an approved client/server context. */
    List<NearbyPlayer> findNearbyEnemies(double radiusBlocks);
}
