package com.alpharip.staffmod.prototypes.blockitemuse;

/** Classifies normalized item-use signals into one primary action. */
public final class UseActionClassifier {
    public UseAction classify(
            boolean block,
            boolean entity,
            boolean attack,
            boolean eat,
            boolean drink) {
        if (eat) {
            return UseAction.EAT;
        }
        if (drink) {
            return UseAction.DRINK;
        }
        if (attack) {
            return UseAction.ENTITY_ATTACK;
        }
        if (entity) {
            return UseAction.ENTITY_INTERACT;
        }
        return block ? UseAction.RIGHT_CLICK_BLOCK : UseAction.RIGHT_CLICK_AIR;
    }
}
