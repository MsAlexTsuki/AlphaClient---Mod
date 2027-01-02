package com.alpharip.staffmod.chattimerhud;
/** Immutable visual preferences; rendering is performed by a future game adapter. */
public final class ChatTimerHudStyle {
    private final String activeColor;
    private final String warningColor;
    private final String expiredColor;
    private final boolean showProgressBar;
    private final boolean showSource;
    private final boolean showHours;
    private final int barWidth;
    public ChatTimerHudStyle(String activeColor, String warningColor, String expiredColor,
            boolean showProgressBar, boolean showSource, boolean showHours, int barWidth) {
        if (blank(activeColor) || blank(warningColor) || blank(expiredColor)
                || barWidth < 20 || barWidth > 1000) {
            throw new IllegalArgumentException("Invalid HUD style");
        }
        this.activeColor = activeColor;
        this.warningColor = warningColor;
        this.expiredColor = expiredColor;
        this.showProgressBar = showProgressBar;
        this.showSource = showSource;
        this.showHours = showHours;
        this.barWidth = barWidth;
    }
    public static ChatTimerHudStyle defaults() {
        return new ChatTimerHudStyle("#FFFFFF", "#FFC83D", "#FF5555",
                true, false, false, 120);
    }
    private static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
    public String getActiveColor() { return activeColor; }
    public String getWarningColor() { return warningColor; }
    public String getExpiredColor() { return expiredColor; }
    public boolean isShowProgressBar() { return showProgressBar; }
    public boolean isShowSource() { return showSource; }
    public boolean isShowHours() { return showHours; }
    public int getBarWidth() { return barWidth; }
}
