package com.alpharip.alphaclientrpg.combat;

/**
 * Fixed encounter definition. Enemy combat values belong to the enemy,
 * not to the player's current level.
 */
public final class AlphaRPGEnemy {
    private final String name;
    private final int maxHp;
    private final int damage;
    private final int speed;
    private final int experienceReward;
    private final int encounterWeight;

    public AlphaRPGEnemy(String name, int maxHp, int damage, int speed,
                         int experienceReward, int encounterWeight) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enemy name cannot be empty.");
        }
        if (maxHp <= 0 || damage < 0 || speed < 0
                || experienceReward < 0 || encounterWeight <= 0) {
            throw new IllegalArgumentException("Enemy encounter values are invalid.");
        }
        this.name = name;
        this.maxHp = maxHp;
        this.damage = damage;
        this.speed = speed;
        this.experienceReward = experienceReward;
        this.encounterWeight = encounterWeight;
    }

    public String getName() { return name; }
    public int getMaxHp() { return maxHp; }
    public int getDamage() { return damage; }
    public int getSpeed() { return speed; }
    public int getExperienceReward() { return experienceReward; }
    public int getEncounterWeight() { return encounterWeight; }
}
