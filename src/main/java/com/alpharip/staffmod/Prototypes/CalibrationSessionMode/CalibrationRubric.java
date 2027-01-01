package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Immutable rubric with uniquely identified criteria. */
public final class CalibrationRubric {
    private final String id;
    private final List<CalibrationCriterion> criteria;
    private final Map<String, CalibrationCriterion> lookup;
    public CalibrationRubric(String id, List<CalibrationCriterion> criteria) {
        if (id == null || id.trim().isEmpty() || criteria == null || criteria.isEmpty())
            throw new IllegalArgumentException("Rubric ID and criteria required");
        this.id = id.trim();
        Map<String, CalibrationCriterion> map = new LinkedHashMap<String, CalibrationCriterion>();
        for (CalibrationCriterion criterion : criteria) {
            if (criterion == null || map.put(criterion.getCriterionId(), criterion) != null)
                throw new IllegalArgumentException("Criteria must be non-null and unique");
        }
        lookup = Collections.unmodifiableMap(map);
        this.criteria = Collections.unmodifiableList(new ArrayList<CalibrationCriterion>(map.values()));
    }
    public String getRubricId() { return id; }
    public List<CalibrationCriterion> getCriteria() { return criteria; }
    public CalibrationCriterion getCriterion(String id) { return lookup.get(id); }
}