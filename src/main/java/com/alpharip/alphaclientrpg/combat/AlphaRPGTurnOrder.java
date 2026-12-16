package com.alpharip.alphaclientrpg.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Shared turn-order rule for classic RPG battles.
 * Participants with higher Speed act first. Equal Speed preserves registration order.
 */
public final class AlphaRPGTurnOrder {
    private AlphaRPGTurnOrder() {
    }

    public interface Combatant {
        int getSpeed();
    }

    public static <T extends Combatant> List<T> sortBySpeed(Collection<T> combatants) {
        List<T> ordered = new ArrayList<T>(combatants);
        Collections.sort(ordered, new Comparator<T>() {
            @Override
            public int compare(T first, T second) {
                return Integer.compare(second.getSpeed(), first.getSpeed());
            }
        });
        return ordered;
    }
}
