// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Mouse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Founder-only command permission editor. Opened only through /alphaperms open. */
public final class AlphaPermsGui extends GuiScreen {
    private static final int GOLD = 0xFFFFD866;
    private static final int TEXT = 0xFFF0F1F4;
    private static final int MUTED = 0xFF9A9DA7;
    private static final int PANEL = 0xF012141A;
    private static final int PANEL_LIGHT = 0xE91B1E26;
    private static final int BORDER = 0x663B404C;
    private static final int GREEN = 0xFF67D69A;
    private static final int RED = 0xFFFF777F;

    private final GuiScreen parent;
    private GuiTextField targetField;
    private final List<PermissionRow> rows = new ArrayList<PermissionRow>();
    private int selectedIndex = -1;
    private int scrollOffset;
    private boolean rankTarget;
    private String status = "Enter an Alpha account name, then load its permissions.";
    private boolean busy;
    private int panelLeft, panelTop, panelRight, panelBottom;
    private int listLeft, listTop, listRight, listBottom;
    private int detailsLeft, detailsRight;

    public AlphaPermsGui(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();

        int panelWidth = Math.min(860, Math.max(560, width - 32));
        int panelHeight = Math.min(520, Math.max(360, height - 32));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;
        panelRight = panelLeft + panelWidth;
        panelBottom = panelTop + panelHeight;

        int targetY = panelTop + 83;
        int targetButtonWidth = 112;
        int loadButtonWidth = 74;
        int targetX = panelLeft + 20;
        int loadX = panelRight - 20 - loadButtonWidth;
        int toggleX = loadX - 8 - targetButtonWidth;
        int fieldWidth = Math.max(150, toggleX - 10 - targetX);

        targetField = new GuiTextField(0, fontRendererObj, targetX, targetY, fieldWidth, 22);
        targetField.setMaxStringLength(64);
        targetField.setFocused(true);
        targetField.setTextColor(TEXT);
        targetField.setDisabledTextColour(MUTED);

        buttonList.add(new ModernButton(1, toggleX, targetY, targetButtonWidth, 22,
                rankTarget ? "TARGET: RANK" : "TARGET: ACCOUNT"));
        buttonList.add(new ModernButton(2, loadX, targetY, loadButtonWidth, 22, "LOAD"));

        int footerY = panelBottom - 34;
        int x = panelLeft + 20;
        buttonList.add(new ModernButton(3, x, footerY, 76, 22, "GRANT"));
        x += 84;
        buttonList.add(new ModernButton(4, x, footerY, 76, 22, "REVOKE"));
        x += 84;
        buttonList.add(new ModernButton(5, x, footerY, 116, 22, "CLEAR OVERRIDE"));
        x += 124;
        buttonList.add(new ModernButton(6, x, footerY, 82, 22, "REFRESH"));
        buttonList.add(new ModernButton(7, panelRight - 92, footerY, 72, 22, "BACK"));

        listLeft = panelLeft + 20;
        detailsRight = panelRight - 20;
        detailsLeft = detailsRight - Math.max(178, Math.min(230, panelWidth / 3));
        listRight = detailsLeft - 12;
        listTop = panelTop + 139;
        listBottom = footerY - 43;

        loadCatalog();
    }

    private void loadCatalog() {
        if (busy) return;
        busy = true;
        status = "Loading permission catalog...";
        try {
            JsonObject request = new JsonObject();
            request.addProperty("action", "list");
            request.addProperty("target", "catalog");
            installRows(SupabaseCommunityService.manageCommandPermissions(request));
            status = "Catalog ready. Enter a target and load its permissions.";
        } catch (Exception exception) {
            status = message(exception);
        } finally {
            busy = false;
        }
    }

    private void loadTarget() {
        String target = targetField.getText().trim();
        if (target.isEmpty()) {
            status = rankTarget ? "Enter a rank name first." : "Enter an Alpha account name first.";
            return;
        }
        if (busy) return;
        busy = true;
        status = "Loading permissions for " + target + "...";
        try {
            JsonObject request = new JsonObject();
            request.addProperty("action", "list");
            if (rankTarget) {
                request.addProperty("target", "rank");
                request.addProperty("rank", target);
            } else {
                request.addProperty("username", target);
            }
            installRows(SupabaseCommunityService.manageCommandPermissions(request));
            status = "Loaded permissions for " + target + ". Select a permission to manage it.";
        } catch (Exception exception) {
            status = message(exception);
        } finally {
            busy = false;
        }
    }

    private void applyAction(String action) {
        String target = targetField.getText().trim();
        if (target.isEmpty()) {
            status = rankTarget ? "Enter a rank name first." : "Enter an Alpha account name first.";
            return;
        }
        if (selectedIndex < 0 || selectedIndex >= rows.size()) {
            status = "Select a permission from the list first.";
            return;
        }
        PermissionRow selected = rows.get(selectedIndex);
        if (selected.key == null || selected.key.trim().isEmpty()) {
            status = "The selected row has no permission key.";
            return;
        }
        if (busy) return;

        busy = true;
        status = action.substring(0, 1).toUpperCase(Locale.ROOT) + action.substring(1)
                + " " + selected.key + "...";
        try {
            JsonObject request = new JsonObject();
            request.addProperty("permission", selected.key);
            if (rankTarget) {
                request.addProperty("rank", target);
                request.addProperty("action", "grant".equals(action) ? "grant_rank"
                        : ("revoke".equals(action) ? "revoke_rank" : "clear_rank"));
            } else {
                request.addProperty("username", target);
                request.addProperty("action", "grant".equals(action) ? "grant_user"
                        : ("revoke".equals(action) ? "revoke_user" : "clear_user"));
            }
            SupabaseCommunityService.manageCommandPermissions(request);
            status = "Updated " + selected.key + " for " + target + ".";
            busy = false;
            loadTarget();
        } catch (Exception exception) {
            status = message(exception);
        } finally {
            busy = false;
        }
    }

    private void installRows(JsonObject response) {
        rows.clear();
        selectedIndex = -1;
        JsonElement value = response == null ? null : response.get("permissions");
        if (value == null || !value.isJsonArray()) {
            throw new IllegalStateException("The permission service returned no permission list.");
        }
        JsonArray array = value.getAsJsonArray();
        for (JsonElement element : array) {
            if (element == null || !element.isJsonObject()) continue;
            JsonObject object = element.getAsJsonObject();
            rows.add(new PermissionRow(string(object, "permission_key"), string(object, "display_name"),
                    string(object, "category"), bool(object, "configured"), bool(object, "allowed"),
                    string(object, "source"), string(object, "description")));
        }
        scrollOffset = 0;
    }

    private String message(Exception exception) {
        String value = exception == null ? null : exception.getMessage();
        return value == null || value.trim().isEmpty() ? "Permission request failed." : value;
    }

    private static String string(JsonObject object, String key) {
        try {
            JsonElement value = object.get(key);
            return value == null || value.isJsonNull() ? null : value.getAsString();
        } catch (Exception ignored) {
            return null;
        }
    }

    private static boolean bool(JsonObject object, String key) {
        try {
            JsonElement value = object.get(key);
            return value != null && !value.isJsonNull() && value.getAsBoolean();
        } catch (Exception ignored) {
            return false;
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button == null || !button.enabled) return;
        if (button.id == 1) {
            rankTarget = !rankTarget;
            button.displayString = rankTarget ? "TARGET: RANK" : "TARGET: ACCOUNT";
            targetField.setText("");
            status = rankTarget ? "Enter a rank key or name, then load." : "Enter an Alpha account name, then load.";
        } else if (button.id == 2 || button.id == 6) {
            loadTarget();
        } else if (button.id == 3) {
            applyAction("grant");
        } else if (button.id == 4) {
            applyAction("revoke");
        } else if (button.id == 5) {
            applyAction("clear");
        } else if (button.id == 7) {
            mc.displayGuiScreen(parent);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (targetField != null && targetField.isFocused()) {
            if (keyCode == 28 || keyCode == 156) {
                loadTarget();
                return;
            }
            targetField.textboxKeyTyped(typedChar, keyCode);
        }
        if (keyCode == 1) {
            mc.displayGuiScreen(parent);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (targetField != null) targetField.mouseClicked(mouseX, mouseY, mouseButton);
        if (mouseButton == 0 && mouseY >= listTop && mouseY < listBottom
                && mouseX >= listLeft && mouseX < listRight) {
            int row = (mouseY - listTop) / 25 + scrollOffset;
            if (row >= 0 && row < rows.size()) selectedIndex = row;
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0 && !rows.isEmpty()) {
            scrollOffset += wheel > 0 ? -3 : 3;
            int visible = Math.max(1, (listBottom - listTop) / 25);
            scrollOffset = Math.max(0, Math.min(scrollOffset, Math.max(0, rows.size() - visible)));
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(0, 0, width, height, 0x7806080D);

        drawRect(panelLeft, panelTop, panelRight, panelBottom, PANEL);
        drawRect(panelLeft, panelTop, panelRight, panelTop + 2, GOLD);
        drawRect(panelLeft, panelTop + 2, panelLeft + 1, panelBottom, BORDER);
        drawRect(panelRight - 1, panelTop + 2, panelRight, panelBottom, BORDER);

        drawString(fontRendererObj, "ALPHA", panelLeft + 20, panelTop + 17, GOLD);
        drawString(fontRendererObj, "PERMISSION CONTROL", panelLeft + 68, panelTop + 17, TEXT);
        drawString(fontRendererObj, "FOUNDER ACCESS  /  COMMAND PERMISSIONS", panelLeft + 20,
                panelTop + 34, MUTED);
        drawString(fontRendererObj, "Manage explicit account and rank overrides.", panelLeft + 20,
                panelTop + 49, MUTED);

        drawString(fontRendererObj, "TARGET", panelLeft + 20, panelTop + 69, GOLD);
        drawRect(targetField.xPosition - 1, targetField.yPosition - 1,
                targetField.xPosition + targetField.width + 1, targetField.yPosition + 23, PANEL_LIGHT);
        drawRect(targetField.xPosition - 1, targetField.yPosition - 1,
                targetField.xPosition + targetField.width + 1, targetField.yPosition, BORDER);
        targetField.drawTextBox();

        drawRect(listLeft, listTop - 25, listRight, listBottom, PANEL_LIGHT);
        drawString(fontRendererObj, "PERMISSIONS", listLeft + 10, listTop - 17, GOLD);
        drawString(fontRendererObj, "NAME / CATEGORY", listLeft + 10, listTop - 2, MUTED);
        drawString(fontRendererObj, "ACCESS", listRight - 67, listTop - 2, MUTED);
        drawRect(listLeft, listTop + 15, listRight, listTop + 16, BORDER);

        int visible = Math.max(0, (listBottom - listTop - 3) / 25);
        for (int i = 0; i < visible && i + scrollOffset < rows.size(); i++) {
            int index = i + scrollOffset;
            PermissionRow row = rows.get(index);
            int y = listTop + 18 + i * 25;
            boolean hovered = mouseX >= listLeft && mouseX < listRight && mouseY >= y && mouseY < y + 24;
            if (index == selectedIndex) {
                drawRect(listLeft + 1, y, listRight - 1, y + 24, 0x663D321D);
                drawRect(listLeft + 1, y, listLeft + 3, y + 24, GOLD);
            } else if (hovered) {
                drawRect(listLeft + 1, y, listRight - 1, y + 24, 0x442A2E38);
            } else if ((i & 1) == 1) {
                drawRect(listLeft + 1, y, listRight - 1, y + 24, 0x241F222A);
            }

            String name = row.display == null || row.display.isEmpty() ? row.key : row.display;
            String category = row.category == null || row.category.isEmpty() ? "OTHER" : row.category.toUpperCase(Locale.ROOT);
            drawString(fontRendererObj, trim(name, listRight - listLeft - 105), listLeft + 10, y + 3, TEXT);
            drawString(fontRendererObj, trim(category, 100), listLeft + 10, y + 13, MUTED);
            String state = !row.configured ? "DEFAULT" : (row.allowed ? "ALLOW" : "DENY");
            int stateColor = !row.configured ? MUTED : (row.allowed ? GREEN : RED);
            drawString(fontRendererObj, state, listRight - fontRendererObj.getStringWidth(state) - 10, y + 8, stateColor);
        }
        if (rows.isEmpty()) {
            drawCenteredString(fontRendererObj, busy ? "Loading permissions..." : "No permissions loaded.",
                    (listLeft + listRight) / 2, listTop + 34, MUTED);
        }

        drawRect(detailsLeft, listTop - 25, detailsRight, listBottom, PANEL_LIGHT);
        drawString(fontRendererObj, "SELECTED PERMISSION", detailsLeft + 12, listTop - 17, GOLD);
        drawRect(detailsLeft + 12, listTop + 15, detailsRight - 12, listTop + 16, BORDER);
        if (selectedIndex >= 0 && selectedIndex < rows.size()) {
            PermissionRow selected = rows.get(selectedIndex);
            String name = selected.display == null ? selected.key : selected.display;
            drawString(fontRendererObj, trim(name, detailsRight - detailsLeft - 24),
                    detailsLeft + 12, listTop + 28, TEXT);
            drawString(fontRendererObj, "KEY", detailsLeft + 12, listTop + 51, MUTED);
            drawWrapped(selected.key, detailsLeft + 12, listTop + 63, detailsRight - detailsLeft - 24, MUTED);
            drawString(fontRendererObj, "CURRENT STATE", detailsLeft + 12, listTop + 105, MUTED);
            String state = !selected.configured ? "DEFAULT" : (selected.allowed ? "ALLOWED" : "DENIED");
            int stateColor = !selected.configured ? MUTED : (selected.allowed ? GREEN : RED);
            drawString(fontRendererObj, state, detailsLeft + 12, listTop + 118, stateColor);
            drawString(fontRendererObj, "SOURCE", detailsLeft + 12, listTop + 146, MUTED);
            drawWrapped(selected.source == null || selected.source.isEmpty() ? "Not specified" : selected.source,
                    detailsLeft + 12, listTop + 158, detailsRight - detailsLeft - 24, TEXT);
            drawString(fontRendererObj, "DESCRIPTION", detailsLeft + 12, listTop + 198, MUTED);
            drawWrapped(selected.description == null || selected.description.isEmpty()
                    ? "No description provided." : selected.description,
                    detailsLeft + 12, listTop + 210, detailsRight - detailsLeft - 24, TEXT);
        } else {
            drawString(fontRendererObj, "No permission selected.", detailsLeft + 12, listTop + 32, MUTED);
            drawWrapped("Select a row to view its key, current state, source and description.",
                    detailsLeft + 12, listTop + 48, detailsRight - detailsLeft - 24, MUTED);
        }

        drawRect(panelLeft + 20, panelBottom - 62, panelRight - 20, panelBottom - 61, BORDER);
        drawString(fontRendererObj, "STATUS", panelLeft + 20, panelBottom - 53, GOLD);
        drawString(fontRendererObj, trim(status, panelRight - panelLeft - 105),
                panelLeft + 70, panelBottom - 53, busy ? GOLD : TEXT);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawWrapped(String value, int x, int y, int maxWidth, int color) {
        if (value == null || value.isEmpty()) return;
        StringBuilder line = new StringBuilder();
        String[] words = value.split("\\s+");
        int lineY = y;
        for (String word : words) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (fontRendererObj.getStringWidth(candidate) > maxWidth && line.length() > 0) {
                drawString(fontRendererObj, line.toString(), x, lineY, color);
                line.setLength(0);
                lineY += 11;
                if (lineY > listBottom - 12) return;
            }
            if (line.length() > 0) line.append(' ');
            line.append(word);
        }
        if (line.length() > 0 && lineY <= listBottom - 12) {
            drawString(fontRendererObj, line.toString(), x, lineY, color);
        }
    }

    private String trim(String value, int maxPixels) {
        if (value == null) return "";
        String result = value;
        while (!result.isEmpty() && fontRendererObj.getStringWidth(result) > maxPixels) {
            result = result.substring(0, result.length() - 1);
        }
        return result;
    }

    private static final class PermissionRow {
        private final String key;
        private final String display;
        private final String category;
        private final boolean configured;
        private final boolean allowed;
        private final String source;
        private final String description;

        private PermissionRow(String key, String display, String category, boolean configured,
                              boolean allowed, String source, String description) {
            this.key = key;
            this.display = display;
            this.category = category;
            this.configured = configured;
            this.allowed = allowed;
            this.source = source;
            this.description = description;
        }
    }
}
