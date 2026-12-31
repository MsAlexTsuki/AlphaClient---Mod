package com.alpharip.staffmod.Prototypes.BlockAttacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AttackRestrictionHistoryQuery {

    public List<AttackRestrictionRecord> apply(
            List<AttackRestrictionRecord> source,
            AttackRestrictionQuery query) {

        List<AttackRestrictionRecord> results =
                new ArrayList<AttackRestrictionRecord>();

        for (AttackRestrictionRecord record : source) {
            boolean matchesQuery = query == null
                    || ((query.decision == null || query.decision == record.decision)
                    && (query.type == null || query.type == record.type)
                    && (query.playerId.isEmpty()
                    || query.playerId.equals(record.attackerId)
                    || query.playerId.equals(record.targetId)));

            if (matchesQuery) {
                results.add(record);
            }
        }

        return Collections.unmodifiableList(results);
    }
}
