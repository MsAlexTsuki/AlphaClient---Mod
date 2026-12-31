package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseActionClassifier {
    public UseAction classify(boolean block, boolean entity, boolean attack, boolean eat, boolean drink) {
        if(eat)return UseAction.EAT;
        if(drink)return UseAction.DRINK;
        if(attack)return UseAction.ENTITY_ATTACK;
        if(entity)return UseAction.ENTITY_INTERACT;
        if(block)return UseAction.RIGHT_CLICK_BLOCK;
        return UseAction.RIGHT_CLICK_AIR;
    }
}
