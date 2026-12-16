package com.alpharip.alphaclientrpg.combat;

/** Runtime combat data for one playable party member. */
public final class AlphaRPGPartyMember {
    private final String id;
    private final String name;
    private final String characterClass;
    private final int maxHp;
    private final int maxMp;
    private final int attack;
    private final int magic;
    private final int speed;
    private int hp;
    private int mp;
    private boolean defending;

    public AlphaRPGPartyMember(String id, String name, String characterClass,
                               int maxHp, int maxMp, int attack, int magic, int speed) {
        if (id == null || id.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || characterClass == null || characterClass.trim().isEmpty()
                || maxHp <= 0 || maxMp < 0 || attack < 0 || magic < 0 || speed < 0) {
            throw new IllegalArgumentException("Invalid RPG party member data.");
        }
        this.id = id;
        this.name = name;
        this.characterClass = characterClass;
        this.maxHp = maxHp;
        this.maxMp = maxMp;
        this.attack = attack;
        this.magic = magic;
        this.speed = speed;
        this.hp = maxHp;
        this.mp = maxMp;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCharacterClass() { return characterClass; }
    public int getMaxHp() { return maxHp; }
    public int getMaxMp() { return maxMp; }
    public int getAttack() { return attack; }
    public int getMagic() { return magic; }
    public int getSpeed() { return speed; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public boolean isAlive() { return hp > 0; }
    public boolean isDefending() { return defending; }

    public void resetForBattle() {
        hp = maxHp;
        mp = maxMp;
        defending = false;
    }

    public int receiveDamage(int amount) {
        int damage = Math.max(0, amount);
        if (defending) {
            damage = Math.max(1, damage / 2);
            defending = false;
        }
        hp = Math.max(0, hp - damage);
        return damage;
    }

    public void defend() { defending = true; }

    public int spendMp(int amount) {
        if (amount < 0 || amount > mp) return -1;
        mp -= amount;
        return mp;
    }
}
