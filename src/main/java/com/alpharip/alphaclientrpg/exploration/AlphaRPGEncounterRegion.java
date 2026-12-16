package com.alpharip.alphaclientrpg.exploration;

import com.alpharip.alphaclientrpg.combat.AlphaRPGEnemy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Encounter rules owned by one map or region.
 * The region controls when encounters can happen and which enemies can appear.
 */
public final class AlphaRPGEncounterRegion {
    private final String name;
    private final int minimumStepsBetweenEncounters;
    private final int encounterChancePercent;
    private final List<AlphaRPGEnemy> enemies;
    private final Random random = new Random();

    public AlphaRPGEncounterRegion(String name, int minimumStepsBetweenEncounters,
                                   int encounterChancePercent, List<AlphaRPGEnemy> enemies) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Region name cannot be empty.");
        }
        if (minimumStepsBetweenEncounters < 0
                || encounterChancePercent < 0 || encounterChancePercent > 100) {
            throw new IllegalArgumentException("Encounter settings are invalid.");
        }
        if (enemies == null || enemies.isEmpty()) {
            throw new IllegalArgumentException("A region must define at least one enemy.");
        }
        for (AlphaRPGEnemy enemy : enemies) {
            if (enemy == null) {
                throw new IllegalArgumentException("A region cannot contain a null enemy.");
            }
        }
        this.name = name;
        this.minimumStepsBetweenEncounters = minimumStepsBetweenEncounters;
        this.encounterChancePercent = encounterChancePercent;
        this.enemies = Collections.unmodifiableList(new ArrayList<AlphaRPGEnemy>(enemies));
    }

    /**
     * Returns an enemy when this region triggers an encounter, otherwise null.
     * Enemy selection uses the weights defined by each enemy in this region.
     */
    public AlphaRPGEnemy rollEncounter(int stepsSinceLastEncounter) {
        if (stepsSinceLastEncounter < minimumStepsBetweenEncounters
                || encounterChancePercent == 0
                || random.nextInt(100) >= encounterChancePercent) {
            return null;
        }

        int totalWeight = 0;
        for (AlphaRPGEnemy enemy : enemies) {
            totalWeight += enemy.getEncounterWeight();
        }
        int selection = random.nextInt(totalWeight);
        for (AlphaRPGEnemy enemy : enemies) {
            selection -= enemy.getEncounterWeight();
            if (selection < 0) {
                return enemy;
            }
        }
        return enemies.get(enemies.size() - 1);
    }

    public String getName() { return name; }
    public int getMinimumStepsBetweenEncounters() { return minimumStepsBetweenEncounters; }
    public int getEncounterChancePercent() { return encounterChancePercent; }
    public List<AlphaRPGEnemy> getEnemies() { return enemies; }
}
