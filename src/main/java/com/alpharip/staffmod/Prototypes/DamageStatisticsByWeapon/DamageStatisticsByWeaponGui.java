package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;
import java.util.List;

/** Demo screen. Buttons add synthetic records; no live combat hook is connected. */
public final class DamageStatisticsByWeaponGui extends GuiScreen {
    private final DamageStatisticsByWeapon prototype;
    private String feedback = "Demo data only";

    public DamageStatisticsByWeaponGui(DamageStatisticsByWeapon prototype) {
        if (prototype == null) throw new IllegalArgumentException("prototype must not be null");
        this.prototype = prototype;
    }

    @Override public void initGui() {
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2;
        buttonList.add(new GuiButton(0, x, y - 70, 200, 20, "Add sword hit"));
        buttonList.add(new GuiButton(1, x, y - 44, 200, 20, "Add critical bow hit"));
        buttonList.add(new GuiButton(2, x, y - 18, 200, 20,
                "Filter: " + ("all".equals(prototype.getFilter()) ? "All" : "Critical")));
        buttonList.add(new GuiButton(3, x, y + 8, 200, 20, "Clear statistics"));
        buttonList.add(new GuiButton(4, x, y + 42, 200, 20, "Close"));
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        long now = System.currentTimeMillis();
        switch (button.id) {
            case 0:
                prototype.getTracker().record(new WeaponDamageRecord(
                        "diamond_sword", "Diamond Sword", 6.0D, false, now));
                feedback = "Synthetic sword hit added";
                break;
            case 1:
                prototype.getTracker().record(new WeaponDamageRecord(
                        "bow", "Bow", 9.0D, true, now));
                feedback = "Synthetic critical bow hit added";
                break;
            case 2:
                prototype.setFilter("all".equals(prototype.getFilter()) ? "critical" : "all");
                button.displayString = "Filter: " +
                        ("all".equals(prototype.getFilter()) ? "All" : "Critical");
                feedback = "Statistics filter changed";
                break;
            case 3:
                prototype.getTracker().clear();
                feedback = "Statistics cleared";
                break;
            case 4:
                mc.displayGuiScreen(null);
                break;
            default:
                break;
        }
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        WeaponDamageSummary summary = prototype.getSummary();
        int y = height / 2 - 112;
        drawCenteredString(fontRendererObj, "DAMAGE STATISTICS BY WEAPON",
                width / 2, y, 0xFFC83D);
        drawCenteredString(fontRendererObj,
                "Hits: " + summary.getTotalHits() + "  Critical: " +
                        summary.getTotalCriticalHits() + "  Damage: " +
                        String.format(java.util.Locale.ROOT, "%.1f", summary.getTotalDamage()),
                width / 2, y + 18, 0xFFFFFF);

        List<WeaponDamageStats> weapons = summary.getWeapons();
        int rowY = y + 40;
        int displayed = Math.min(5, weapons.size());
        for (int i = 0; i < displayed; i++) {
            WeaponDamageStats stats = weapons.get(i);
            String line = stats.getWeaponName() + "  |  " +
                    String.format(java.util.Locale.ROOT, "%.1f", stats.getTotalDamage()) +
                    " dmg  |  " + stats.getHits() + " hits  |  avg " +
                    String.format(java.util.Locale.ROOT, "%.1f", stats.getAverageDamage());
            drawCenteredString(fontRendererObj, line, width / 2, rowY, 0xDDDDDD);
            rowY += 13;
        }
        if (weapons.isEmpty()) {
            drawCenteredString(fontRendererObj, "No recorded weapon damage",
                    width / 2, rowY, 0xAAAAAA);
        }
        drawCenteredString(fontRendererObj, feedback, width / 2, height / 2 + 83, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
