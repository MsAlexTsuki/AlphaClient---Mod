package com.alpharip.alphaclientrpg.combat;

/** Fixed encounter definition. Enemy combat values belong to the enemy, not player level. */
public final class AlphaRPGEnemy {
    private final String name;
    private final int maxHp;
    private final int damage;
    private final int maxMana;
    private final int speed;
    private final int experienceReward;
    private final int encounterWeight;
    private final boolean normalAttack;
    private final boolean spellAttack;
    private final int spellManaCost;

    /** Backwards-compatible constructor for existing physical enemies. */
    public AlphaRPGEnemy(String name, int maxHp, int damage, int speed,
                         int experienceReward, int encounterWeight) {
        this(name, maxHp, damage, 0, speed, experienceReward, encounterWeight,
                true, false, 0);
    }

    public AlphaRPGEnemy(String name, int maxHp, int damage, int maxMana, int speed,
                         int experienceReward, int encounterWeight,
                         boolean normalAttack, boolean spellAttack, int spellManaCost) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enemy name cannot be empty.");
        }
        if (maxHp <= 0 || damage < 0 || maxMana < 0 || speed < 0
                || experienceReward < 0 || encounterWeight <= 0
                || (!normalAttack && !spellAttack)
                || (spellAttack && (spellManaCost <= 0 || spellManaCost > maxMana))) {
            throw new IllegalArgumentException("Enemy encounter values are invalid.");
        }
        this.name = name;
        this.maxHp = maxHp;
        this.damage = damage;
        this.maxMana = maxMana;
        this.speed = speed;
        this.experienceReward = experienceReward;
        this.encounterWeight = encounterWeight;
        this.normalAttack = normalAttack;
        this.spellAttack = spellAttack;
        this.spellManaCost = spellManaCost;
    }

    public String getName() { return name; }
    public int getMaxHp() { return maxHp; }
    public int getDamage() { return damage; }
    public int getMaxMana() { return maxMana; }
    public int getSpeed() { return speed; }
    public int getExperienceReward() { return experienceReward; }
    public int getEncounterWeight() { return encounterWeight; }
    public boolean canUseNormalAttack() { return normalAttack; }
    public boolean canCastSpells() { return spellAttack; }
    public int getSpellManaCost() { return spellManaCost; }
}