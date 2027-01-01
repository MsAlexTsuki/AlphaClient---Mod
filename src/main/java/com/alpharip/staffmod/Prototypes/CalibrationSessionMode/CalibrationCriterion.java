package com.alpharip.staffmod.Prototypes.CalibrationSessionMode;

/** Weighted rubric criterion with an inclusive integer score range. */
public final class CalibrationCriterion {
    private final String id, description;
    private final int minimum, maximum;
    private final double weight;
    public CalibrationCriterion(String id, String description, int minimum, int maximum, double weight) {
        if (id == null || id.trim().isEmpty() || description == null || description.trim().isEmpty() ||
                maximum <= minimum || Double.isNaN(weight) || Double.isInfinite(weight) || weight <= 0.0D)
            throw new IllegalArgumentException("Invalid criterion");
        this.id = id.trim(); this.description = description.trim();
        this.minimum = minimum; this.maximum = maximum; this.weight = weight;
    }
    public String getCriterionId() { return id; }
    public String getDescription() { return description; }
    public int getMinimumScore() { return minimum; }
    public int getMaximumScore() { return maximum; }
    public double getWeight() { return weight; }
    public boolean accepts(int score) { return score >= minimum && score <= maximum; }
}