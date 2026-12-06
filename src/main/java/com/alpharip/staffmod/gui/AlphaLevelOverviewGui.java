// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Read-only Alpha Level overview opened from the Mods menu. */
public final class AlphaLevelOverviewGui extends AlphaGuiScreen {
    private static final int BACK = 1, ACCENT = 0xFFFFD866;
    private static final ResourceLocation ALPHA_LOGO = new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
    private static volatile LevelData cachedData;
    private static volatile String cachedUserId = "", lastError = "";
    private static volatile long lastFetchAt;
    private static volatile boolean loading;
    private final net.minecraft.client.gui.GuiScreen parent;
    private int panelLeft, panelTop, panelWidth, panelHeight, listTop, listBottom, scrollOffset;

    public AlphaLevelOverviewGui(net.minecraft.client.gui.GuiScreen parent) { this.parent = parent; }

    public static LevelData getCachedData() {
        String userId = SupabaseCommunityService.getSignedInUserId();
        return userId != null && userId.equals(cachedUserId) ? cachedData : null;
    }

    public static void refresh(final Minecraft minecraft, final Runnable completion, boolean force) {
        if (minecraft == null) return;
        final String userId = SupabaseCommunityService.getSignedInUserId();
        String token = SupabaseCommunityService.getAccessToken();
        if (userId == null || userId.trim().isEmpty() || token == null || token.trim().isEmpty()) {
            cachedData = null; cachedUserId = ""; lastError = ""; return;
        }
        if (!userId.equals(cachedUserId)) { cachedData = null; cachedUserId = userId; lastFetchAt = 0L; }
        if (loading || (!force && System.currentTimeMillis() - lastFetchAt < 15000L)) return;
        loading = true;
        Thread worker = new Thread(new Runnable() {
            @Override public void run() {
                LevelData loaded = null;
                String error = "";
                try { loaded = parse(SupabaseCommunityService.getMyAlphaLevelOverview(userId)); }
                catch (Exception exception) { error = exception.getMessage() == null ? "Could not load Alpha Level data." : exception.getMessage(); }
                final LevelData result = loaded;
                final String failure = error;
                minecraft.addScheduledTask(new Runnable() {
                    @Override public void run() {
                        loading = false;
                        if (userId.equals(SupabaseCommunityService.getSignedInUserId())) {
                            cachedData = result; cachedUserId = userId; lastError = failure; lastFetchAt = System.currentTimeMillis();
                        }
                        if (completion != null) completion.run();
                    }
                });
            }
        }, "AlphaClient-AlphaLevelRead");
        worker.setDaemon(true); worker.start();
    }

    private static LevelData parse(JsonObject response) {
        if (response == null) throw new IllegalStateException("Alpha Level returned no data.");
        long totalXp = response.has("total_xp") ? response.get("total_xp").getAsLong() : 0L;
        Map<Integer, Long> requirements = new HashMap<Integer, Long>();
        for (JsonElement element : array(response, "curve")) {
            if (element != null && element.isJsonObject()) {
                JsonObject row = element.getAsJsonObject();
                requirements.put(Integer.valueOf(intValue(row, "level", 0)), Long.valueOf(longValue(row, "xp_required", 0L)));
            }
        }
        Map<Integer, List<String>> rewards = new HashMap<Integer, List<String>>();
        for (JsonElement element : array(response, "rewards")) {
            if (element == null || !element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            int level = intValue(row, "level", 0);
            String rewardId = stringValue(row, "reward_id");
            if (level < 1 || rewardId.isEmpty()) continue;
            List<String> values = rewards.get(Integer.valueOf(level));
            if (values == null) { values = new ArrayList<String>(); rewards.put(Integer.valueOf(level), values); }
            values.add(rewardId);
        }
        List<LevelRow> levels = new ArrayList<LevelRow>();
        for (JsonElement element : array(response, "levels")) {
            if (element == null || !element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            int level = intValue(row, "level", 0);
            if (level < 1) continue;
            List<String> ids = rewards.get(Integer.valueOf(level));
            levels.add(new LevelRow(level, stringValue(row, "level_id"),
                    requirements.containsKey(Integer.valueOf(level)) ? requirements.get(Integer.valueOf(level)).longValue() : 0L,
                    ids == null ? Collections.<String>emptyList() : ids));
        }
        Collections.sort(levels, new Comparator<LevelRow>() {
            @Override public int compare(LevelRow a, LevelRow b) { return a.level - b.level; }
        });
        long remaining = totalXp;
        int currentLevel = 1;
        for (int guard = 0; guard < 100000; guard++) {
            Long required = requirements.get(Integer.valueOf(currentLevel));
            if (required == null || required.longValue() <= 0L || remaining < required.longValue()) break;
            remaining -= required.longValue();
            if (currentLevel == Integer.MAX_VALUE) break;
            currentLevel++;
        }
        Long next = requirements.get(Integer.valueOf(currentLevel));
        return new LevelData(currentLevel, totalXp, remaining, next == null ? 0L : next.longValue(), levels);
    }

    private static JsonArray array(JsonObject object, String key) {
        JsonElement element = object.get(key);
        return element != null && element.isJsonArray() ? element.getAsJsonArray() : new JsonArray();
    }
    private static int intValue(JsonObject object, String key, int fallback) {
        try { return object.has(key) && !object.get(key).isJsonNull() ? object.get(key).getAsInt() : fallback; }
        catch (Exception ignored) { return fallback; }
    }
    private static long longValue(JsonObject object, String key, long fallback) {
        try { return object.has(key) && !object.get(key).isJsonNull() ? object.get(key).getAsLong() : fallback; }
        catch (Exception ignored) { return fallback; }
    }
    private static String stringValue(JsonObject object, String key) {
        try { return object.has(key) && !object.get(key).isJsonNull() ? object.get(key).getAsString() : ""; }
        catch (Exception ignored) { return ""; }
    }

    @Override public void initGui() {
        panelWidth = Math.min(460, Math.max(280, width - 20));
        panelHeight = Math.min(300, Math.max(210, height - 24));
        panelLeft = (width - panelWidth) / 2; panelTop = (height - panelHeight) / 2;
        listTop = panelTop + 116; listBottom = panelTop + panelHeight - 12;
        buttonList.clear();
        buttonList.add(new AlphaMenuButton(BACK, panelLeft + panelWidth - 54, panelTop + 8, 44, 18, "BACK"));
        refresh(Minecraft.getMinecraft(), new Runnable() {
            @Override public void run() { if (Minecraft.getMinecraft().currentScreen == AlphaLevelOverviewGui.this) initGui(); }
        }, false);
    }

    @Override public boolean doesGuiPauseGame() { return false; }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button != null && button.id == BACK) mc.displayGuiScreen(parent);
    }
    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) { mc.displayGuiScreen(parent); return; }
        super.keyTyped(typedChar, keyCode);
    }
    @Override public void handleMouseInput() throws IOException {
        int wheel = Mouse.getDWheel(); super.handleMouseInput();
        if (wheel != 0) {
            int mouseX = Mouse.getEventX() * width / mc.displayWidth;
            int mouseY = height - Mouse.getEventY() * height / mc.displayHeight - 1;
            if (mouseX >= panelLeft + 10 && mouseX <= panelLeft + panelWidth - 10 && mouseY >= listTop && mouseY <= listBottom) {
                LevelData data = getCachedData();
                int count = data == null ? 0 : data.levels.size();
                int visible = Math.max(1, (listBottom - listTop) / 39);
                scrollOffset = Math.max(0, Math.min(Math.max(0, count - visible), scrollOffset + (wheel < 0 ? 1 : -1)));
            }
        }
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x18000000);
        int right = panelLeft + panelWidth, bottom = panelTop + panelHeight;
        AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3, right + 2, bottom + 3, 11, 0x55000000);
        AlphaMenuRender.roundedRect(panelLeft, panelTop, right, bottom, 11, 0xF20D1017);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop, right, bottom, 11, 0x99515A68);
        Minecraft.getMinecraft().getTextureManager().bindTexture(ALPHA_LOGO);
        net.minecraft.client.renderer.GlStateManager.color(1F, 1F, 1F, 1F);
        drawScaledCustomSizeModalRect(panelLeft + 12, panelTop + 8, 0F, 0F, 1024, 1024, 24, 24, 1024F, 1024F);
        drawString(fontRendererObj, "Alpha Level", panelLeft + 43, panelTop + 15, 0xFFF0F1F4);
        drawString(fontRendererObj, "LEVEL PROGRESSION & REWARDS", panelLeft + 14, panelTop + 39, ACCENT);
        LevelData data = getCachedData();
        int cardLeft = panelLeft + 12, cardRight = right - 12;
        AlphaMenuRender.roundedRect(cardLeft, panelTop + 53, cardRight, panelTop + 106, 7, 0xAA191E28);
        if (data == null) {
            String userId = SupabaseCommunityService.getSignedInUserId();
            if (userId == null || userId.trim().isEmpty())
                drawString(fontRendererObj, "Sign in to your Alpha Account to view your level.", cardLeft + 12, panelTop + 72, 0xFFB8BDC8);
            else if (loading) drawString(fontRendererObj, "Loading your Alpha Level...", cardLeft + 12, panelTop + 72, 0xFFB8BDC8);
            else {
                String error = lastError == null || lastError.isEmpty() ? "Alpha Level data is not available." : lastError;
                if (error.length() > 54) error = error.substring(0, 51) + "...";
                drawString(fontRendererObj, error, cardLeft + 12, panelTop + 72, 0xFFFFA0A0);
            }
        } else {
            drawString(fontRendererObj, "LEVEL " + data.level, cardLeft + 12, panelTop + 62, ACCENT);
            drawString(fontRendererObj, "TOTAL XP: " + data.totalXp, cardLeft + 112, panelTop + 62, 0xFFE7E9EE);
            String progress = data.xpForNextLevel > 0L ? data.xpIntoLevel + " / " + data.xpForNextLevel + " XP" : "XP requirement not configured";
            drawString(fontRendererObj, progress, cardLeft + 12, panelTop + 78, 0xFFB8BDC8);
            int barLeft = cardLeft + 12, barRight = cardRight - 12, barY = panelTop + 94;
            AlphaMenuRender.roundedRect(barLeft, barY, barRight, barY + 5, 2, 0xFF303744);
            if (data.xpForNextLevel > 0L) {
                double ratio = Math.min(1.0D, (double) data.xpIntoLevel / (double) data.xpForNextLevel);
                int fillRight = barLeft + (int) ((barRight - barLeft) * ratio);
                if (fillRight > barLeft) AlphaMenuRender.roundedRect(barLeft, barY, fillRight, barY + 5, 2, ACCENT);
            }
        }
        if (data != null) {
            int visible = Math.max(1, (listBottom - listTop) / 39);
            if (data.levels.isEmpty()) drawString(fontRendererObj, "No levels have been added to the catalogue yet.", panelLeft + 15, listTop + 8, 0xFFB8BDC8);
            else {
                for (int slot = 0; slot < visible; slot++) {
                    int index = scrollOffset + slot;
                    if (index >= data.levels.size()) break;
                    LevelRow row = data.levels.get(index);
                    int y = listTop + slot * 39;
                    AlphaMenuRender.roundedRect(panelLeft + 12, y, right - 12, y + 34, 6, 0x77191E28);
                    drawString(fontRendererObj, "LEVEL " + row.level, panelLeft + 22, y + 5, row.level == data.level ? ACCENT : 0xFFF0F1F4);
                    String xp = row.xpRequired > 0L ? "NEXT LEVEL: " + row.xpRequired + " XP" : "NEXT LEVEL: XP requirement not set";
                    drawString(fontRendererObj, xp, panelLeft + 112, y + 5, 0xFFB8BDC8);
                    String rewardText = row.rewards.isEmpty() ? "Rewards: none configured" : "Rewards: " + formatRewards(row.rewards);
                    int maxWidth = panelWidth - 48;
                    while (rewardText.length() > 1 && fontRendererObj.getStringWidth(rewardText) > maxWidth)
                        rewardText = rewardText.substring(0, rewardText.length() - 2) + "...";
                    drawString(fontRendererObj, rewardText, panelLeft + 22, y + 19, 0xFF9EA7B5);
                }
                if (data.levels.size() > visible)
                    drawString(fontRendererObj, "Scroll for more (" + (scrollOffset + 1) + "-" + Math.min(data.levels.size(), scrollOffset + visible) + "/" + data.levels.size() + ")", panelLeft + 14, bottom - 9, 0xFF777F8D);
            }
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private static String formatRewards(List<String> rewards) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < rewards.size(); i++) {
            if (i > 0) text.append(", ");
            String id = rewards.get(i);
            if (id.regionMatches(true, 0, "rank:", 0, 5)) text.append("Rank: ").append(id.substring(5));
            else if (id.regionMatches(true, 0, "alphacoins:", 0, 11)) text.append("AlphaCoins: ").append(id.substring(11));
            else if (id.regionMatches(true, 0, "cosmetic:", 0, 9)) text.append("Cosmetic: ").append(id.substring(9));
            else text.append("Module: ").append(id);
        }
        return text.toString();
    }
    public static final class LevelData {
        public final int level;
        public final long totalXp, xpIntoLevel, xpForNextLevel;
        public final List<LevelRow> levels;
        private LevelData(int level, long totalXp, long xpIntoLevel, long xpForNextLevel, List<LevelRow> levels) {
            this.level = level; this.totalXp = totalXp; this.xpIntoLevel = xpIntoLevel; this.xpForNextLevel = xpForNextLevel;
            this.levels = Collections.unmodifiableList(new ArrayList<LevelRow>(levels));
        }
    }
    public static final class LevelRow {
        public final int level;
        public final String levelId;
        public final long xpRequired;
        public final List<String> rewards;
        private LevelRow(int level, String levelId, long xpRequired, List<String> rewards) {
            this.level = level; this.levelId = levelId == null ? "" : levelId; this.xpRequired = xpRequired;
            this.rewards = Collections.unmodifiableList(new ArrayList<String>(rewards));
        }
    }
}
