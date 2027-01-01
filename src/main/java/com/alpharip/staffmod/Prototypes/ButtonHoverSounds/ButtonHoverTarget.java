package com.alpharip.staffmod.buttonhoversounds;

/** Stable identity and category for one interactive GUI control. */
public final class ButtonHoverTarget {
    private final String screenId;
    private final String controlId;
    private final ButtonHoverCategory category;

    public ButtonHoverTarget(String screenId, String controlId, ButtonHoverCategory category) {
        this.screenId = requireValue(screenId, "Screen ID");
        this.controlId = requireValue(controlId, "Control ID");
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        this.category = category;
    }

    public String getScreenId() { return screenId; }
    public String getControlId() { return controlId; }
    public ButtonHoverCategory getCategory() { return category; }
    public String getIdentity() { return screenId + "/" + controlId; }

    private static String requireValue(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " must not be blank.");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ButtonHoverTarget)) return false;
        ButtonHoverTarget target = (ButtonHoverTarget) other;
        return screenId.equals(target.screenId) && controlId.equals(target.controlId);
    }

    @Override
    public int hashCode() {
        return 31 * screenId.hashCode() + controlId.hashCode();
    }
}
