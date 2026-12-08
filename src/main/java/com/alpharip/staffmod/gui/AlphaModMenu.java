// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleFeature;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import com.alpharip.staffmod.config.AlphaClientConfig;
import com.alpharip.staffmod.pvp.LegacyPvpFeatureCatalog;
import com.alpharip.staffmod.pvp.LegacyPvpSettings;
import com.alpharip.staffmod.pvp.LegacyPvpTransformer;
import com.alpharip.staffmod.founderfun.PixelGardenGUI;
import com.alpharip.staffmod.waypoints.WaypointsGui;
import com.alpharip.staffmod.singleplayer.worldedit.WorldEditCheatSettings;
import com.alpharip.staffmod.singleplayer.privatevault.AlphaPrivateVaultsGui;
import com.alpharip.staffmod.singleplayer.customenchantments.CustomEnchantmentAccess;
import com.alpharip.staffmod.profile.ModuleProfileManager;
import com.alpharip.staffmod.fps.FpsMod;
import com.alpharip.staffmod.ping.PingMod;
import com.alpharip.staffmod.cps.CpsMod;
import com.alpharip.staffmod.keystrokes.KeystrokesMod;
import com.alpharip.staffmod.hud.InfoHudModules;
import com.alpharip.staffmod.hud.potionhudinfo.PotionHudInfoModule;
import com.alpharip.staffmod.hud.potionhudinfo.PotionHudInfoEffectSetting;
import net.minecraft.potion.Potion;
import com.alpharip.staffmod.ComboCounter.ComboCounter;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.alpharip.staffmod.permissions.PermissionService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

/**
 * Compact in-game AlphaClient module browser inspired by the supplied reference:
 * Minecraft remains visible around a translucent window, with categories,
 * searchable module tiles, and selected-module settings on the right.
 */
public final class AlphaModMenu extends AlphaGuiScreen {
    private static final int CATEGORY_BASE = 20;
    private static final int MODULE_BASE = 100;
    private static final int EXIT = 300;
    private static final int ACCOUNT = 301;
    private static final int ALPHA_LEVEL = 303;
    private static final int SEARCH_ID = 304;
    private static final int HUD_EDITOR = 305;
    private static final int STAFF_MODS = 306;
    private static final int WAYPOINTS = 307;
    private static final int PROFILE_SELECT_BASE = 400;
    private static final int PROFILE_CREATE = 430;
    private static final int PROFILE_EDIT = 431;
    private static final int PROFILE_DELETE = 432;
    private static final int DONATOR_SUBFOLDER_BASE = 500;
    private static final int SETTINGS_BASE = 600;
    private static final int SETTINGS_BACK = 308, SETTINGS_PREVIOUS = 309;
    private static final int FOLDER_BACK = 310, FOLDER_FEATURE_BACK = 311, FOLDER_FEATURE_TOGGLE = 312;
    private static final int FOLDER_HISTORY_CLEAR = 313, FOLDER_HISTORY_JOIN_BASE = 320;
    private static final int FOLDER_AUTORECONNECT_DELAY_DOWN = 314, FOLDER_AUTORECONNECT_DELAY_UP = 315;
    private static final int FOLDER_AUTOGG_DELAY_DOWN = 317, FOLDER_AUTOGG_DELAY_UP = 318;
    private static final int FOLDER_AFK_DISPLAY = 330, FOLDER_AFK_BACKGROUND = 331, FOLDER_AFK_COLOR = 332;
    private static final int FOLDER_SESSION_BACKGROUND = 333, FOLDER_SESSION_COLOR = 334;
    private static final int FOLDER_PLAYTIME_FORMAT = 335, FOLDER_PLAYTIME_BACKGROUND = 336, FOLDER_PLAYTIME_COLOR = 337;
    private static final int FOLDER_INVENTORY_SEARCH_MODE = 338;
    private static final int FOLDER_BLOCK_PREVIEW_COLLISION = 339;
    private static final int FOLDER_BLOCK_PREVIEW_OPACITY_DOWN = 340, FOLDER_BLOCK_PREVIEW_OPACITY_UP = 341;
    private static final int FOLDER_ITEM_BASE = 900;
    private static final net.minecraft.util.ResourceLocation ALPHA_LOGO =
            new net.minecraft.util.ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
    private static final int ACCENT = 0xFFFFD866;

    private final GuiScreen parent;
    // Bind each rendered module button to the exact module instance shown for that button.
    private final Map<Integer, AlphaModule> moduleButtons = new HashMap<Integer, AlphaModule>();
    private AlphaModule.Category selectedCategory = AlphaModule.Category.PUBLIC;
    private String selectedModuleId = "staffmods";
    private int panelLeft, panelTop, panelWidth, panelHeight;
    private int sidebarWidth, contentLeft, contentRight, contentTop, contentBottom;
    private int settingsLeft;
    private int scrollOffset;
    private int categoryScrollOffset;
    private int profileScrollOffset;
    private GuiTextField searchField;
    private String searchText = "";
    private boolean searchFocused;
    private String accessFingerprint = "";
    private String settingsSubpage = "";
    private String openFolderId = "";
    private String selectedFolderItemId = "";
    private int historyScrollOffset;
    // Rebuild navigation buttons only after GuiScreen finishes dispatching the current click.
    private boolean rebuildAfterMouseClick;
    private GuiTextField[] keystrokesColorFields = new GuiTextField[5];
    private static final int COLOR_SAVE = 701;
    private static final int COLOR_BACK = 702;
    private static final int LEGACY_DETAIL_BACK = 721;
    private static final int LEGACY_TOGGLE = 722;
    private static final int LEGACY_OPEN = 723;
    private static final int LEGACY_FEATURE_BASE = 730;
    private String legacySelectedFeatureId = "";
    private static final int POTION_LIST_BASE = 820, POTION_PAGE_PREV = 830, POTION_PAGE_NEXT = 831, POTION_MANAGER_BACK = 835;
    private static final int POTION_TOGGLE = 832, POTION_EDIT = 833, POTION_IMPORT = 834;
    private static final int POTION_EDITOR_BACK = 840, POTION_EDITOR_SAVE = 841;
    private static final int POTION_NAME_R_DOWN = 850, POTION_NAME_G_DOWN = 851, POTION_NAME_B_DOWN = 852;
    private static final int POTION_TIMER_R_DOWN = 853, POTION_TIMER_G_DOWN = 854, POTION_TIMER_B_DOWN = 855;
    private static final int POTION_NAME_R_UP = 856, POTION_NAME_G_UP = 857, POTION_NAME_B_UP = 858;
    private static final int POTION_TIMER_R_UP = 859, POTION_TIMER_G_UP = 860, POTION_TIMER_B_UP = 861;
    private static final int POTION_CHROMA_NAME = 862, POTION_CHROMA_TIMER = 863, POTION_BOLD = 864;
    private static final int POTION_ITALIC = 865, POTION_UNDERLINE = 866, POTION_FLICKER = 867;
    private static final int POTION_THRESHOLD_DOWN = 868, POTION_THRESHOLD_UP = 869;
    private static final int POTION_SPEED_DOWN = 870, POTION_SPEED_UP = 871;
    private static final int POTION_IMPORT_PREV = 880, POTION_IMPORT_NEXT = 881, POTION_IMPORT_COPY = 882, POTION_IMPORT_BACK = 883;
    private static final int POTION_PAGE_SIZE = 7;
    private final List<Integer> potionEffectIds = new ArrayList<Integer>();
    private final List<Integer> potionImportSourceIds = new ArrayList<Integer>();
    private int potionEffectIndex, potionEffectPage, potionImportSourceIndex;
    private GuiTextField potionEffectNameField;

    public AlphaModMenu(GuiScreen parent) { this(parent, AlphaModule.Category.PUBLIC); }

    public AlphaModMenu(GuiScreen parent, AlphaModule.Category initialCategory) {
        this(parent, initialCategory, null);
    }

    /** Opens the modern Mods menu directly on a module's settings panel. */
    public AlphaModMenu(GuiScreen parent, AlphaModule.Category initialCategory, String initialModuleId) {
        this.parent = parent;
        this.selectedCategory = initialCategory == null ? AlphaModule.Category.PUBLIC : initialCategory;
        this.selectedModuleId = initialModuleId == null ? "" : initialModuleId;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        moduleButtons.clear();
        AlphaLevelOverviewGui.refresh(Minecraft.getMinecraft(), new Runnable() {
            @Override public void run() {
                if (Minecraft.getMinecraft().currentScreen == AlphaModMenu.this) initGui();
            }
        }, false);
        if ("keystrokes-colors".equals(settingsSubpage)) Keyboard.enableRepeatEvents(true);
        panelWidth = Math.min(460, Math.max(280, width - 20));
        panelHeight = Math.min(300, Math.max(210, height - 24));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;
        sidebarWidth = 70;
        contentLeft = panelLeft + sidebarWidth + 10;
        contentRight = panelLeft + panelWidth - 112;
        contentTop = panelTop + 66;
        contentBottom = panelTop + panelHeight - 25;
        settingsLeft = (isModuleSettingsOpen() || isFolderFeatureSettingsOpen()) ? contentLeft : contentRight + 8;

        searchField = new GuiTextField(SEARCH_ID, fontRendererObj,
                contentLeft + 3, panelTop + 25, Math.max(80, contentRight - contentLeft - 6), 15);
        searchField.setMaxStringLength(48);
        searchField.setText(searchText);
        searchField.setFocused(searchFocused);
        searchField.setEnableBackgroundDrawing(false);
        searchField.setTextColor(0xFFE7E9EE);
        searchField.setDisabledTextColour(0xFFB8BDC8);
        AlphaLevelOverviewGui.LevelData levelData = AlphaLevelOverviewGui.getCachedData();
        String levelLabel = levelData == null ? "LEVEL" : "LVL " + levelData.level;
        buttonList.add(new AlphaMenuButton(ALPHA_LEVEL, panelLeft + panelWidth - 91, panelTop + 5, 44, 16, levelLabel));
        buttonList.add(new AlphaMenuButton(ACCOUNT, panelLeft + panelWidth - 43, panelTop + 5, 16, 16, ""));
        buttonList.add(new AlphaMenuButton(EXIT, panelLeft + panelWidth - 23, panelTop + 5, 16, 16, ""));
        // Keep Waypoints and the HUD editor permanently available at the bottom of the sidebar.
        buttonList.add(new AlphaMenuButton(WAYPOINTS, panelLeft + 5, panelTop + panelHeight - 59, 60, 18, "WAYPOINTS", true));
        buttonList.add(new AlphaMenuButton(HUD_EDITOR, panelLeft + 5, panelTop + panelHeight - 37, 60, 18, "HUD EDITOR"));

        List<AlphaModule.Category> sidebarCategories = new ArrayList<AlphaModule.Category>();
        for (AlphaModule.Category category : AlphaModule.Category.values()) {
            // Staff rank folders belong exclusively inside StaffMods, not in the regular Mods sidebar.
            if (isStaffRankCategory(category)
                    || isDonatorRankCategory(category)) continue;
            boolean categoryAllowed = category == AlphaModule.Category.DONATOR
                    ? hasAnyUnlockedDonatorFolder()
                    : PermissionService.hasAccess(category.getRequiredRank());
            if (!categoryAllowed) {
                categoryAllowed = hasUnlockedModuleInCategory(category);
            }
            if (categoryAllowed) sidebarCategories.add(category);
        }
        boolean showStaffMods = PermissionService.hasStaffModsAccess();
        int categoryY = panelTop + 68;
        int categoryBottom = panelTop + panelHeight - 43;
        int visibleCategorySlots = Math.max(1, (categoryBottom - categoryY) / 23);
        int sidebarItemCount = sidebarCategories.size() + (showStaffMods ? 1 : 0);
        int maxCategoryScroll = Math.max(0, sidebarItemCount - visibleCategorySlots);
        categoryScrollOffset = Math.max(0, Math.min(categoryScrollOffset, maxCategoryScroll));
        for (int i = categoryScrollOffset; i < sidebarCategories.size()
                && i < categoryScrollOffset + visibleCategorySlots; i++) {
            AlphaModule.Category category = sidebarCategories.get(i);
            String label;
            switch (category) {
                case PUBLIC: label = "GENERAL"; break;
                case BETA: label = "BETA"; break;
                case DONATOR: label = "Donator"; break;
                case T_MOD: label = "T-MOD"; break;
                case MOD: label = "MOD"; break;
                case SR_MOD: label = "SR-MOD"; break;
                case ADMIN: label = "ADMIN"; break;
                case SR_ADMIN: label = "SR-ADMIN"; break;
                case MANAGEMENT: label = "MANAGEMENT"; break;
                case PLAT_ADMIN: label = "PLAT-ADMIN"; break;
                case MANAGER: label = "MANAGER"; break;
                case OWNER: label = "OWNER"; break;
                case FOUNDER: label = "FOUNDER"; break;
                default: continue;
            }
            buttonList.add(new AlphaMenuButton(CATEGORY_BASE + category.ordinal(),
                    panelLeft + 5, categoryY, sidebarWidth - 10, 20,
                    label, category == selectedCategory));
            categoryY += 23;
        }
        if (showStaffMods && sidebarCategories.size() >= categoryScrollOffset
                && sidebarCategories.size() < categoryScrollOffset + visibleCategorySlots) {
            int staffY = panelTop + 68 + (sidebarCategories.size() - categoryScrollOffset) * 23;
            buttonList.add(new AlphaMenuButton(STAFF_MODS, panelLeft + 5, staffY,
                    sidebarWidth - 10, 20, "STAFFMODS"));
        }
        if (selectedCategory == AlphaModule.Category.DONATOR) {
            AlphaModule.Category[] donorCategories = {
                AlphaModule.Category.SCOUT, AlphaModule.Category.ROGUE, AlphaModule.Category.ELITE,
                AlphaModule.Category.ALPHA, AlphaModule.Category.ALPHA_PLUS
            };
            int gap = 8;
            int tileWidth = Math.max(50, (contentRight - contentLeft - gap * 2) / 3);
            int tileHeight = 38;
            for (int i = 0; i < donorCategories.length; i++) {
                AlphaModule.Category donorCategory = donorCategories[i];
                // Rank access or an explicit grant for at least one module unlocks this folder.
                if (!hasDonatorFolderAccess(donorCategory)) continue;
                int x = contentLeft + (i % 3) * (tileWidth + gap);
                int y = contentTop + (i / 3) * (tileHeight + gap);
                buttonList.add(new AlphaMenuButton(DONATOR_SUBFOLDER_BASE + i, x, y,
                        tileWidth, tileHeight, donorCategory.getTitle()));
            }
        }

        if (!isModuleSettingsOpen() && !isFolderFeatureSettingsOpen()) {
            List<ModuleProfileManager.BhopProfile> profiles = ModuleProfileManager.getProfiles();
            int actionY = panelTop + panelHeight - 49;
            int profileTop = panelTop + 86;
            int profileBottom = actionY - 8;
            int visibleProfiles = Math.max(1, (profileBottom - profileTop) / 21);
            profileScrollOffset = Math.max(0, Math.min(profileScrollOffset, Math.max(0, profiles.size() - visibleProfiles)));
            int actionsLeft = settingsLeft + 4;
            int actionsRight = panelLeft + panelWidth - 10;
            int actionGap = 4;
            int actionWidth = Math.max(1, (actionsRight - actionsLeft - actionGap * 2) / 3);
            for (int row = 0; row < visibleProfiles && profileScrollOffset + row < profiles.size(); row++) {
                ModuleProfileManager.BhopProfile profile = profiles.get(profileScrollOffset + row);
                buttonList.add(new AlphaMenuButton(PROFILE_SELECT_BASE + row, settingsLeft + 4,
                        profileTop + row * 21, Math.max(50, panelLeft + panelWidth - settingsLeft - 10),
                        18, profile.getProfileName(),
                        profile.getProfileName().equalsIgnoreCase(ModuleProfileManager.getSelectedProfileName())));
            }
            buttonList.add(new AlphaMenuButton(PROFILE_CREATE, actionsLeft, actionY, actionWidth, 18, "CREATE"));
            buttonList.add(new AlphaMenuButton(PROFILE_EDIT, actionsLeft + actionWidth + actionGap, actionY, actionWidth, 18, "EDIT"));
            buttonList.add(new AlphaMenuButton(PROFILE_DELETE, actionsLeft + (actionWidth + actionGap) * 2, actionY, actionWidth, 18, "DELETE"));
        }

        if (isModuleSettingsOpen()) addModuleSettingsButtons();
        if (isFolderFeatureSettingsOpen()) addFolderFeatureSettingsButtons();

        if (!isModuleSettingsOpen() && !isFolderFeatureSettingsOpen()) {
            if (isFolderOpen()) {
                String folderEntryLabel = getFolderItems().size() + " entries";
                int folderBackX = contentLeft + 4 + fontRendererObj.getStringWidth(folderEntryLabel) + 6;
                buttonList.add(new AlphaMenuButton(FOLDER_BACK, folderBackX, panelTop + 4, 78, 18, "← GENERAL"));
                List<FolderItem> folderItems = getFolderItems();
                int gridWidth = Math.max(180, contentRight - contentLeft);
                int gap = 10, tileWidth = (gridWidth - gap) / 2, tileHeight = 48, rowGap = 8;
                int visibleRows = Math.max(1, (contentBottom - contentTop) / (tileHeight + rowGap));
                int start = Math.min(scrollOffset, Math.max(0, folderItems.size() - visibleRows * 2));
                for (int i = start; i < folderItems.size() && i < start + visibleRows * 2; i++) {
                    FolderItem item = folderItems.get(i);
                    int local = i - start;
                    int x = contentLeft + (local % 2) * (tileWidth + gap);
                    int y = contentTop + (local / 2) * (tileHeight + rowGap);
                    buttonList.add(new FolderItemTileButton(FOLDER_ITEM_BASE + i, x, y, tileWidth, tileHeight,
                            item.id, item.name, item.isImplemented, item.toggleable && item.isAvailable(),
                            item.isEnabled(), item.id.equals(selectedFolderItemId)));
                }
            } else {
            List<AlphaModule> filtered = getFilteredModules();
            int gridWidth = Math.max(180, contentRight - contentLeft);
            int gap = 10;
            int tileWidth = (gridWidth - gap) / 2;
            int rowGap = 10;
            int visibleRows = moduleVisibleRows();
            int tileHeight = Math.max(1,
                    (contentBottom - contentTop - (visibleRows - 1) * rowGap) / visibleRows);
            int start = Math.min(scrollOffset, Math.max(0, filtered.size() - visibleRows * 2));
            for (int i = start; i < filtered.size() && i < start + visibleRows * 2; i++) {
                int local = i - start;
                int x = contentLeft + (local % 2) * (tileWidth + gap);
                int y = contentTop + (local / 2) * (tileHeight + rowGap);
                AlphaModule module = filtered.get(i);
                int moduleButtonId = MODULE_BASE + i;
                moduleButtons.put(moduleButtonId, module);
                buttonList.add(new ModuleTileButton(moduleButtonId, x, y, tileWidth, tileHeight,
                        module, module.getId().equals(selectedModuleId)));
            }
            }
        }

        accessFingerprint = buildAccessFingerprint();
    }

    private String buildAccessFingerprint() {
        StringBuilder fingerprint = new StringBuilder(PermissionService.getEffectiveRank().name());
        fingerprint.append('|').append(PermissionService.getVerifiedOnlineRanks());
        fingerprint.append('|').append(PermissionService.areModEntitlementsVerified());
        fingerprint.append("|singleplayer=").append(hasActiveSingleplayerWorld());
        fingerprint.append("|easterEggs=").append(com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager.isGloballyEnabled());
        for (AlphaModule module : AlphaModuleRegistry.getAll()) {
            fingerprint.append('|').append(module.getId()).append('=').append(module.isUnlocked());
        }
        return fingerprint.toString();
    }

    @Override    public void updateScreen() {
        super.updateScreen();
        if ("singleplayer".equals(openFolderId) && !hasActiveSingleplayerWorld()) {
            openFolderId = "";
            selectedFolderItemId = "";
            initGui();
            return;
        }
        if ("easter-eggs".equals(selectedFolderItemId)
                && !com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager.isGloballyEnabled()) {
            selectedFolderItemId = "";
            initGui();
            return;
        }
        String current = buildAccessFingerprint();
        if (!current.equals(accessFingerprint)) {
            initGui();
        }
    }

    private boolean hasActiveSingleplayerWorld() {
        Minecraft minecraft = Minecraft.getMinecraft();
        return minecraft != null && minecraft.isSingleplayer()
                && minecraft.thePlayer != null && minecraft.theWorld != null
                && minecraft.getIntegratedServer() != null;
    }

    private boolean hasBhopAccess() {
        AlphaModule bhop = AlphaModuleRegistry.find("staffmods");
        return bhop != null && bhop.isUnlocked();
    }

    private boolean isDonatorRankCategory(AlphaModule.Category category) {
        return category == AlphaModule.Category.SCOUT
                || category == AlphaModule.Category.ROGUE
                || category == AlphaModule.Category.ELITE
                || category == AlphaModule.Category.ALPHA
                || category == AlphaModule.Category.ALPHA_PLUS;
    }

    private boolean hasUnlockedModuleInCategory(AlphaModule.Category category) {
        for (AlphaModule module : AlphaModuleRegistry.getForCategory(category)) {
            if (!"staffmods".equals(module.getId()) && module.isUnlocked()) return true;
        }
        return false;
    }

    private boolean hasDonatorFolderAccess(AlphaModule.Category category) {
        return PermissionService.hasAccess(category.getRequiredRank())
                || hasUnlockedModuleInCategory(category);
    }

    private boolean hasAnyUnlockedDonatorFolder() {
        AlphaModule.Category[] donorCategories = {
            AlphaModule.Category.SCOUT, AlphaModule.Category.ROGUE, AlphaModule.Category.ELITE,
            AlphaModule.Category.ALPHA, AlphaModule.Category.ALPHA_PLUS
        };
        for (AlphaModule.Category category : donorCategories) {
            if (hasDonatorFolderAccess(category)) return true;
        }
        return false;
    }

    private boolean isStaffRankCategory(AlphaModule.Category category) {
        switch (category) {
            case T_MOD:
            case MOD:
            case SR_MOD:
            case ADMIN:
            case SR_ADMIN:
            case MANAGEMENT:
            case PLAT_ADMIN:
            case MANAGER:
            case OWNER:
            case FOUNDER:
                return true;
            default:
                return false;
        }
    }

    private List<AlphaModule> getFilteredModules() {
        List<AlphaModule> result = new ArrayList<AlphaModule>();
        String query = searchField == null ? "" : searchField.getText().trim().toLowerCase(Locale.ROOT);
        List<AlphaModule> candidates = query.isEmpty()
                ? AlphaModuleRegistry.getForCategory(selectedCategory)
                : AlphaModuleRegistry.getAll();
        for (AlphaModule module : candidates) {
            // The Singleplayer folder is only available inside an active integrated-server world.
            if ("singleplayer".equals(module.getId()) && !hasActiveSingleplayerWorld()) continue;
            // World Edit is managed only from the Singleplayer -> World Edit screen.
            if ("world-edit".equals(module.getId())) continue;
            // Bhop is exclusive to STAFFMODS -> GENERAL, never a rank-category module.
            if ("staffmods".equals(module.getId())) continue;
            // Do not render locked modules; visibility must match the effective permission result.
            if (!module.isUnlocked()) continue;
            if (query.isEmpty() || module.getName().toLowerCase(Locale.ROOT).contains(query)
                    || module.getDescription().toLowerCase(Locale.ROOT).contains(query)) result.add(module);
        }

        // Keep the dedicated General folders in a fixed order at the end of the list.
        if (query.isEmpty() && selectedCategory == AlphaModule.Category.PUBLIC) {
            AlphaModule singleplayer = null;
            AlphaModule misc = null;
            AlphaModule quality = null;
            for (int i = result.size() - 1; i >= 0; i--) {
                String id = result.get(i).getId();
                if ("quality".equals(id)) {
                    quality = result.remove(i);
                } else if ("misc".equals(id)) {
                    misc = result.remove(i);
                } else if ("singleplayer".equals(id)) {
                    singleplayer = result.remove(i);
                }
            }
            if (singleplayer != null) result.add(singleplayer);
            if (misc != null) result.add(misc);
            if (quality != null) result.add(quality);
        }
        return result;
    }

    private int moduleVisibleRows() {
        int availableHeight = Math.max(1, contentBottom - contentTop);
        int rowGap = 10;
        int minimumTileHeight = 52;
        return Math.max(1, (availableHeight + rowGap) / (minimumTileHeight + rowGap));
    }

    private int visibleRows() {
        // Keep this in sync with the regular module tile layout in initGui().
        // Each row is 62px tall with a 9px gap.
        return Math.max(1, (contentBottom - contentTop) / 82);
    }

    private AlphaModule getSelectedModule() {
        // Folder navigation owns the content area; never resolve a module while a folder is open.
        if (isFolderOpen()) return null;
        // Scout is a folder view: never auto-select Pixel Garden in its details panel.
        // Pixel Garden opens only through an explicit click on its module tile.
        if (selectedCategory == AlphaModule.Category.SCOUT) return null;
        AlphaModule module = AlphaModuleRegistry.find(selectedModuleId);
        if ("singleplayer".equals(selectedModuleId) && !hasActiveSingleplayerWorld()) return null;
        if ("staffmods".equals(selectedModuleId)
                && (module == null || module.getCategory() != selectedCategory)) {
            // Keep the profile manager visible until the user chooses a module category.
            return null;
        }
        // Never auto-select the first module when a category is opened.
        // A module's settings must appear only after the user clicks its tile.
        if (selectedModuleId == null || selectedModuleId.isEmpty()) return null;
        if (module == null || module.getCategory() != selectedCategory) return null;
        return module;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // Keep the Minecraft world visible behind a softly rounded, isolated menu surface.
        drawRect(0, 0, width, height, 0x18000000);
        int right = panelLeft + panelWidth, bottom = panelTop + panelHeight;
        AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3, right + 2, bottom + 3, 11, 0x55000000);
        AlphaMenuRender.roundedRect(panelLeft, panelTop, right, bottom, 11, 0xF20D1017);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop, right, bottom, 11, 0x99515A68);
        AlphaMenuRender.roundedRect(panelLeft + 5, panelTop + 5, panelLeft + sidebarWidth - 5, bottom - 5, 8, 0xA9151922);
        AlphaMenuRender.roundedRect(panelLeft + sidebarWidth + 5, panelTop + 8,
                panelLeft + sidebarWidth + 6, bottom - 8, 1, 0x66515A68);
        if (isModuleSettingsOpen() || isFolderFeatureSettingsOpen()) {
            AlphaMenuRender.roundedRect(contentLeft, panelTop + 26, right - 9, bottom - 9, 8, 0x55191D26);
        } else {
            AlphaMenuRender.roundedRect(settingsLeft, panelTop + 29, right - 9, bottom - 9, 8, 0x55191D26);
        }

        Minecraft.getMinecraft().getTextureManager().bindTexture(ALPHA_LOGO);
        GlStateManager.color(1F, 1F, 1F, 1F);
        drawScaledCustomSizeModalRect(panelLeft + 18, panelTop + 8, 0.0F, 0.0F, 1024, 1024, 34, 34, 1024.0F, 1024.0F);
        drawString(fontRendererObj, "Mods", panelLeft + (sidebarWidth - fontRendererObj.getStringWidth("Mods")) / 2, panelTop + 45, 0xFFF0F1F4);
        if (isModuleSettingsOpen()) {
            AlphaModule activeModule = AlphaModuleRegistry.find(selectedModuleId);
            String moduleName = activeModule == null ? "Module" : activeModule.getName();
            String categoryName = selectedCategory == AlphaModule.Category.PUBLIC
                    ? "General" : selectedCategory.getTitle();
            drawString(fontRendererObj, categoryName + "  >  " + moduleName,
                    contentLeft + 52, panelTop + 10, 0xFFB8BDC8);
        } else if (isFolderFeatureSettingsOpen()) {
            FolderItem selectedItem = getSelectedFolderItem();
            String breadcrumb = "General  >  " + getFolderDisplayName(openFolderId);
            if (selectedItem != null) breadcrumb += "  >  " + selectedItem.name;
            drawString(fontRendererObj, breadcrumb, contentLeft + 52, panelTop + 10, 0xFFB8BDC8);
        } else {
            int itemCount = isFolderOpen() ? getFolderItems().size() : getFilteredModules().size();
            drawString(fontRendererObj, itemCount + (isFolderOpen() ? " entries" : " modules"),
                    contentLeft + 4, panelTop + 8, 0xFFB8BDC8);
            AlphaMenuRender.roundedRect(contentLeft + 2, panelTop + 24,
                    contentRight - 2, panelTop + 42, 5, 0xAA202630);
            searchField.drawTextBox();
            if (searchField.getText().trim().isEmpty() && !searchField.isFocused()) {
                drawString(fontRendererObj, "Search for Modules", contentLeft + 8, panelTop + 29, 0xFF777F8D);
            }
            String breadcrumb = !searchField.getText().trim().isEmpty() ? "Search Results"
                    : isFolderOpen() ? "General  >  " + getFolderDisplayName(openFolderId)
                    : selectedCategory == AlphaModule.Category.DONATOR
                        ? "Donator ranks" : selectedCategory.getTitle();
            drawString(fontRendererObj, breadcrumb, contentLeft + 3, contentTop - 9, ACCENT);
        }
        if (isModuleSettingsOpen()) {
            drawModuleSettingsPanel(mouseX, mouseY, partialTicks);
        } else if (isFolderFeatureSettingsOpen()) {
            drawFolderFeatureSettingsPanel(mouseX, mouseY, partialTicks);
        } else {
        drawString(fontRendererObj, "PROFILES",
                settingsLeft + 12, panelTop + 42, 0xFFB8BDC8);
        List<ModuleProfileManager.BhopProfile> profiles = ModuleProfileManager.getProfiles();
        String activeProfile = ModuleProfileManager.getSelectedProfileName();
        int profileTop = panelTop + 67;
        int actionY = panelTop + panelHeight - 49;
        int profileBottom = actionY - 8;
        int visibleProfiles = Math.max(1, (profileBottom - profileTop) / 21);
        drawString(fontRendererObj, "Select a profile", settingsLeft + 12, panelTop + 58, 0xFFF3F4F6);
        if (profiles.isEmpty()) {
            drawString(fontRendererObj, "No profiles available.", settingsLeft + 12, profileTop + 4, 0xFFB8BDC8);
        } else {
            if (hasBhopAccess()) {
                drawString(fontRendererObj, "Active: " + activeProfile, settingsLeft + 12,
                        panelTop + panelHeight - 27, 0xFF9CE2AC);
            }
            if (profiles.size() > visibleProfiles) {
                drawString(fontRendererObj, "Scroll for more (" + (profileScrollOffset + 1) + "-"
                        + Math.min(profiles.size(), profileScrollOffset + visibleProfiles) + "/" + profiles.size() + ")",
                        settingsLeft + 7, panelTop + 68, 0xFFB8BDC8);
            }
        }
        // Keep the community rank directly beneath the fixed Profiles panel.
        // Community Login and Exit remain as the existing top-right icon buttons.
        String rankText = "Alpha Rank: " + (SupabaseCommunityService.isSignedIn()
                ? SupabaseCommunityService.getSignedInRankLabel() : "NO RANK");
        int rankMaxWidth = Math.max(24, panelLeft + panelWidth - 14 - settingsLeft);
        while (rankText.length() > 1 && fontRendererObj.getStringWidth(rankText) > rankMaxWidth) {
            rankText = rankText.substring(0, rankText.length() - 1);
        }
        drawString(fontRendererObj, rankText, settingsLeft + 12, bottom - 19,
                SupabaseCommunityService.isSignedIn() ? ACCENT : 0xFFB8BDC8);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
        int iconY = panelTop + 5;
        int accountX = panelLeft + panelWidth - 43;
        int accountCenter = accountX + 8;
        drawRect(accountCenter - 2, iconY + 3, accountCenter + 2, iconY + 7, ACCENT);
        drawRect(accountCenter - 4, iconY + 8, accountCenter + 4, iconY + 12, ACCENT);
        int exitX = panelLeft + panelWidth - 23;
        drawRect(exitX + 4, iconY + 3, exitX + 6, iconY + 13, 0xFFE6E8ED);
        drawRect(exitX + 6, iconY + 7, exitX + 12, iconY + 9, 0xFFE6E8ED);
        drawRect(exitX + 10, iconY + 5, exitX + 12, iconY + 7, 0xFFE6E8ED);
        drawRect(exitX + 10, iconY + 9, exitX + 12, iconY + 11, 0xFFE6E8ED);
    }


    private String getFolderDisplayName(String folderId) {
        if ("quality".equals(folderId)) return "Quality";
        if ("misc".equals(folderId)) return "Misc";
        if ("singleplayer".equals(folderId)) return "Singleplayer";
        return folderId == null || folderId.isEmpty() ? "General"
                : folderId.substring(0, 1).toUpperCase(Locale.ROOT) + folderId.substring(1);
    }

    private boolean isModuleSettingsOpen() {
        // Folder navigation has priority over any stale module selection.
        return !isFolderOpen() && selectedModuleId != null && !selectedModuleId.isEmpty()
                && !"staffmods".equals(selectedModuleId);
    }

    private boolean isFolderOpen() { return openFolderId != null && !openFolderId.isEmpty(); }
    private boolean isFolderFeatureSettingsOpen() {
        return isFolderOpen() && selectedFolderItemId != null && !selectedFolderItemId.isEmpty();
    }

    private static final class FolderItem {
        final String id, name, description;
        final boolean isImplemented, toggleable;
        FolderItem(String id, String name, String description, boolean implemented, boolean toggleable) {
            this.id=id; this.name=name; this.description=description; this.isImplemented=implemented; this.toggleable=toggleable;
        }
        boolean isAvailable() {
            if ("mob-stacker".equals(id)) {
                AlphaModuleFeature f=AlphaModuleRegistry.findFeature(id);
                return f!=null && f.isAvailable();
            }
            return true;
        }
        boolean isEnabled() {
            if ("fullbright".equals(id)) return com.alpharip.staffmod.quality.FullbrightMod.isEnabled();
            if ("auto-gg".equals(id)) return com.alpharip.staffmod.quality.AutoGGMod.isEnabled();
            if ("auto-reconnect".equals(id)) return com.alpharip.staffmod.quality.AutoReconnectMod.isEnabled();
            if ("inventory-search".equals(id)) return com.alpharip.staffmod.inventorysearch.InventorySearchSettings.isEnabled();
            if ("anvil-cost".equals(id)) return com.alpharip.staffmod.quality.anvilcost.AnvilCostMod.isEnabled();
            if ("enchanting-names".equals(id)) return com.alpharip.staffmod.quality.enchantingname.EnchantingNameMod.isEnabled();
            if ("block-placement-preview".equals(id)) return com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.isEnabled();
            if ("afk-timer".equals(id)) return com.alpharip.staffmod.hud.AfkTimerHud.isEnabled();
            if ("session-timer".equals(id)) return com.alpharip.staffmod.hud.SessionTimerHud.isEnabled();
            if ("playtime-tracker".equals(id)) return com.alpharip.staffmod.hud.PlaytimeTrackerHud.isEnabled();
            if ("server-history".equals(id)) return com.alpharip.staffmod.serverhistory.ServerHistoryManager.isEnabled();
            if ("fight-history".equals(id)) return com.alpharip.staffmod.fighthistory.FightHistoryManager.isEnabled();
            if ("world-edit".equals(id)) { AlphaModule m=AlphaModuleRegistry.find(id); return m!=null && m.isEnabled(); }
            if ("autotool".equals(id)) return com.alpharip.staffmod.singleplayer.autotool.AutoToolSettings.isEnabled();
            if ("tree-excavate".equals(id)) return com.alpharip.staffmod.singleplayer.treeexcavate.TreeExcavateSettings.isEnabled();
            if ("auto-replant".equals(id)) return com.alpharip.staffmod.singleplayer.autoreplant.AutoReplantSettings.isEnabled();
            if ("inventory-sorter".equals(id) || "mob-stacker".equals(id)) {                AlphaModuleFeature f=AlphaModuleRegistry.findFeature(id); return f!=null && f.isEnabled();
            }
            if ("custom-enchantments".equals(id)) return CustomEnchantmentAccess.isEnabled();
            return false;
        }
        String getStatus() {
            if (!isImplemented) return "COMING SOON";
            if (!isAvailable()) return "LOCKED";
            return toggleable ? (isEnabled() ? "ON" : "OFF") : "AVAILABLE";
        }
        void toggle() {
            if (!toggleable || !isImplemented || !isAvailable()) return;
            boolean next=!isEnabled();
            if ("fullbright".equals(id)) com.alpharip.staffmod.quality.FullbrightMod.setEnabled(next);
            else if ("auto-gg".equals(id)) com.alpharip.staffmod.quality.AutoGGMod.setEnabled(next);
            else if ("auto-reconnect".equals(id)) com.alpharip.staffmod.quality.AutoReconnectMod.setEnabled(next);
            else if ("inventory-search".equals(id)) com.alpharip.staffmod.inventorysearch.InventorySearchSettings.setEnabled(next);
            else if ("anvil-cost".equals(id)) com.alpharip.staffmod.quality.anvilcost.AnvilCostMod.setEnabled(next);
            else if ("enchanting-names".equals(id)) com.alpharip.staffmod.quality.enchantingname.EnchantingNameMod.setEnabled(next);
            else if ("block-placement-preview".equals(id)) com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.setEnabled(next);
            else if ("afk-timer".equals(id)) com.alpharip.staffmod.hud.AfkTimerHud.setEnabled(next);
            else if ("session-timer".equals(id)) com.alpharip.staffmod.hud.SessionTimerHud.setEnabled(next);
            else if ("playtime-tracker".equals(id)) com.alpharip.staffmod.hud.PlaytimeTrackerHud.setEnabled(next);
            else if ("server-history".equals(id)) com.alpharip.staffmod.serverhistory.ServerHistoryManager.setEnabled(next);
            else if ("fight-history".equals(id)) com.alpharip.staffmod.fighthistory.FightHistoryManager.setEnabled(next);
            else if ("world-edit".equals(id)) { AlphaModule m=AlphaModuleRegistry.find(id); if(m!=null)m.setEnabled(next); }
            else if ("autotool".equals(id)) com.alpharip.staffmod.singleplayer.autotool.AutoToolSettings.setEnabled(next);
            else if ("tree-excavate".equals(id)) com.alpharip.staffmod.singleplayer.treeexcavate.TreeExcavateSettings.setEnabled(next);
            else if ("auto-replant".equals(id)) com.alpharip.staffmod.singleplayer.autoreplant.AutoReplantSettings.setEnabled(next);
            else if ("inventory-sorter".equals(id) || "mob-stacker".equals(id)) {
                AlphaModuleFeature f=AlphaModuleRegistry.findFeature(id); if(f!=null)f.setEnabled(next);
            } else if ("custom-enchantments".equals(id)) {
                CustomEnchantmentAccess.setEnabled(next);
            }
        }
    }

    private List<FolderItem> getFolderItems() {
        List<FolderItem> items=new ArrayList<FolderItem>();
        if ("quality".equals(openFolderId)) {
            items.add(new FolderItem("fullbright","Fullbright","Toggle Fullbright.",true,true));
    
            items.add(new FolderItem("auto-gg","Auto GG","Automatically send GG after a detected kill or match end.",true,true));
            items.add(new FolderItem("auto-respawn","Auto Respawn","Automatically respawn after death.",false,false));
            items.add(new FolderItem("afk-timer","AFK Timer","Track AFK time.",true,true));
            items.add(new FolderItem("session-timer","Session Timer","Track elapsed time in the client.",true,true));
            items.add(new FolderItem("playtime-tracker","Playtime Tracker","Track time spent playing.",true,true));
            items.add(new FolderItem("auto-reconnect","Auto Reconnect","Reconnect after an unexpected disconnect.",true,true));
            items.add(new FolderItem("inventory-search","Search Inv","Search player inventories, chests, and ender chests.",true,true));
            items.add(new FolderItem("anvil-cost","Anvil Cost","Preview anvil operations and experience costs.",true,true));
            items.add(new FolderItem("enchanting-names","Enchanting Names","Show localized enchantment names.",true,true));
            if (com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager.isGloballyEnabled()) {
                items.add(new FolderItem("easter-eggs","Easter Eggs","Easter Eggs settings.",true,false));
            }
            items.add(new FolderItem("block-placement-preview","Block Placement Preview","Preview block placement positions and collision state.",true,true));
        } else if ("misc".equals(openFolderId)) {
            items.add(new FolderItem("server-history","Server History","Keep a history of joined servers.",true,true));
            items.add(new FolderItem("fight-history","Fight History","Keep a history of fights.",true,true));
        } else if ("singleplayer".equals(openFolderId) && hasActiveSingleplayerWorld()) {
            items.add(new FolderItem("world-edit","World Edit","Singleplayer World Edit controls.",true,true));
            items.add(new FolderItem("autotool","AutoTool","Automatically select the best hotbar tool for the targeted block.",true,true));
            items.add(new FolderItem("alphahomes","AlphaHomes","Singleplayer home management.",true,false));
            items.add(new FolderItem("private-vaults","Private Vaults","Singleplayer private vaults.",true,false));
            items.add(new FolderItem("tree-excavate","Tree Excavate","Toggle tree excavation.",true,true));
            items.add(new FolderItem("auto-replant","Auto Replant","Toggle automatic replanting.",true,true));
            items.add(new FolderItem("inventory-sorter","Inventory Sorter","Manually grab and sort chest contents and inventory.",true,true));
            items.add(new FolderItem("mob-stacker","Mob Stacker","Combine nearby mobs of the same type into stacks.",true,true));
            items.add(new FolderItem("custom-enchantments","Custom Enchantments","Enable or disable AlphaClient custom enchantments in Singleplayer.",true,true));
        }
        String query=searchField==null?"":searchField.getText().trim().toLowerCase(Locale.ROOT);
        if(query.isEmpty())return items;
        List<FolderItem> filtered=new ArrayList<FolderItem>();
        for(FolderItem item:items) if(item.name.toLowerCase(Locale.ROOT).contains(query)||item.description.toLowerCase(Locale.ROOT).contains(query)) filtered.add(item);
        return filtered;
    }

    private FolderItem getSelectedFolderItem() {
        for(FolderItem item:getFolderItems()) if(item.id.equals(selectedFolderItemId)) return item;
        return null;
    }
    private void addFolderFeatureSettingsButtons() {
        FolderItem item = getSelectedFolderItem();
        buttonList.add(new AlphaMenuButton(FOLDER_FEATURE_BACK, contentLeft + 8, panelTop + 7, 17, 17, "←"));
        if (item == null) return;

        if (item.toggleable && item.isImplemented && item.isAvailable()) {
            buttonList.add(new AlphaMenuButton(FOLDER_FEATURE_TOGGLE, contentLeft + 8, panelTop + 86,
                    Math.max(90, contentRight - contentLeft - 16), 19,
                    item.isEnabled() ? "DISABLE MODULE" : "ENABLE MODULE"));
        }
        if ("server-history".equals(item.id) || "fight-history".equals(item.id)) {
            buttonList.add(new AlphaMenuButton(FOLDER_HISTORY_CLEAR, contentLeft + 8, panelTop + 108,
                    Math.max(90, contentRight - contentLeft - 16), 18, "CLEAR HISTORY"));
        } else if ("auto-reconnect".equals(item.id)) {
            int rowY = panelTop + 108;
            buttonList.add(new AlphaMenuButton(FOLDER_AUTORECONNECT_DELAY_DOWN,
                    contentLeft + 8, rowY, 32, 18, "-"));
            GuiButton delayLabel = new AlphaMenuButton(316, contentLeft + 44, rowY,
                    Math.max(50, contentRight - contentLeft - 96), 18,
                    "DELAY: " + String.format(Locale.ROOT, "%.1f", com.alpharip.staffmod.quality.AutoReconnectMod.getDelaySeconds()) + "s");
            delayLabel.enabled = false;
            buttonList.add(delayLabel);
            buttonList.add(new AlphaMenuButton(FOLDER_AUTORECONNECT_DELAY_UP,
                    contentRight - 40, rowY, 32, 18, "+"));
        } else if ("auto-gg".equals(item.id)) {
            int rowY = panelTop + 108;
            buttonList.add(new AlphaMenuButton(FOLDER_AUTOGG_DELAY_DOWN,
                    contentLeft + 8, rowY, 32, 18, "-"));
            GuiButton delayLabel = new AlphaMenuButton(319, contentLeft + 44, rowY,
                    Math.max(50, contentRight - contentLeft - 96), 18,
                    "DELAY: " + String.format(Locale.ROOT, "%.1f", com.alpharip.staffmod.quality.AutoGGMod.getDelaySeconds()) + "s");
            delayLabel.enabled = false;
            buttonList.add(delayLabel);
            buttonList.add(new AlphaMenuButton(FOLDER_AUTOGG_DELAY_UP,
                    contentRight - 40, rowY, 32, 18, "+"));
        } else if ("afk-timer".equals(item.id)) {
            int settingsWidth = Math.max(90, contentRight - contentLeft - 16);
            buttonList.add(new AlphaMenuButton(FOLDER_AFK_DISPLAY, contentLeft + 8,
                    panelTop + 108, settingsWidth, 18,
                    "DISPLAY: " + com.alpharip.staffmod.hud.AfkTimerHud.getDisplayModeName()));
            buttonList.add(new AlphaMenuButton(FOLDER_AFK_BACKGROUND, contentLeft + 8,
                    panelTop + 130, settingsWidth, 18,
                    "HUD BACKGROUND: " + (com.alpharip.staffmod.hud.AfkTimerHud.isShowBackground() ? "ON" : "OFF"),
                    com.alpharip.staffmod.hud.AfkTimerHud.isShowBackground()));
            buttonList.add(new AlphaMenuButton(FOLDER_AFK_COLOR, contentLeft + 8,
                    panelTop + 152, settingsWidth, 18,
                    "TEXT COLOR: " + com.alpharip.staffmod.hud.AfkTimerHud.getColorName()));
        } else if ("session-timer".equals(item.id)) {
            int settingsWidth = Math.max(90, contentRight - contentLeft - 16);
            buttonList.add(new AlphaMenuButton(FOLDER_SESSION_BACKGROUND, contentLeft + 8,
                    panelTop + 108, settingsWidth, 18,
                    "HUD BACKGROUND: " + (com.alpharip.staffmod.hud.SessionTimerHud.isShowBackground() ? "ON" : "OFF"),
                    com.alpharip.staffmod.hud.SessionTimerHud.isShowBackground()));
            buttonList.add(new AlphaMenuButton(FOLDER_SESSION_COLOR, contentLeft + 8,
                    panelTop + 130, settingsWidth, 18,
                    "TEXT COLOR: " + com.alpharip.staffmod.hud.SessionTimerHud.getColorName()));
        } else if ("playtime-tracker".equals(item.id)) {
            int settingsWidth = Math.max(90, contentRight - contentLeft - 16);
            buttonList.add(new AlphaMenuButton(FOLDER_PLAYTIME_FORMAT, contentLeft + 8,
                    panelTop + 108, settingsWidth, 18,
                    "TIME FORMAT: " + getPlaytimeFormatLabel()));
            buttonList.add(new AlphaMenuButton(FOLDER_PLAYTIME_BACKGROUND, contentLeft + 8,
                    panelTop + 130, settingsWidth, 18,
                    "HUD BACKGROUND: " + (com.alpharip.staffmod.hud.PlaytimeTrackerHud.isShowBackground() ? "ON" : "OFF"),
                    com.alpharip.staffmod.hud.PlaytimeTrackerHud.isShowBackground()));
            buttonList.add(new AlphaMenuButton(FOLDER_PLAYTIME_COLOR, contentLeft + 8,
                    panelTop + 152, settingsWidth, 18,
                    "TEXT COLOR: " + com.alpharip.staffmod.hud.PlaytimeTrackerHud.getColorName()));
        } else if ("inventory-search".equals(item.id)) {
            int settingsWidth = Math.max(90, contentRight - contentLeft - 16);
            buttonList.add(new AlphaMenuButton(FOLDER_INVENTORY_SEARCH_MODE, contentLeft + 8,
                    panelTop + 108, settingsWidth, 18,
                    "SEARCH MODE: " + com.alpharip.staffmod.inventorysearch.InventorySearchSettings.getMode().getLabel()));
        } else if ("block-placement-preview".equals(item.id)) {
            int settingsWidth = Math.max(90, contentRight - contentLeft - 16);
            buttonList.add(new AlphaMenuButton(FOLDER_BLOCK_PREVIEW_COLLISION, contentLeft + 8,
                    panelTop + 108, settingsWidth, 18,
                    "SHOW COLLISION: " + (com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.isShowCollision() ? "ON" : "OFF"),
                    com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.isShowCollision()));
            int rowY = panelTop + 130;
            buttonList.add(new AlphaMenuButton(FOLDER_BLOCK_PREVIEW_OPACITY_DOWN,
                    contentLeft + 8, rowY, 32, 18, "-"));
            GuiButton opacityLabel = new AlphaMenuButton(342, contentLeft + 44, rowY,
                    Math.max(50, contentRight - contentLeft - 96), 18,
                    "OPACITY: " + Math.round(com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.getOpacity() * 100.0F) + "%");
            opacityLabel.enabled = false;
            buttonList.add(opacityLabel);
            buttonList.add(new AlphaMenuButton(FOLDER_BLOCK_PREVIEW_OPACITY_UP,
                    contentRight - 40, rowY, 32, 18, "+"));
        }

        if ("server-history".equals(item.id)) {
            List<com.alpharip.staffmod.serverhistory.ServerHistoryManager.Entry> entries =
                    com.alpharip.staffmod.serverhistory.ServerHistoryManager.getEntries();
            int visibleRows = getFolderHistoryVisibleRows(item.id);
            int start = Math.min(historyScrollOffset, Math.max(0, entries.size() - visibleRows));
            for (int row = 0; row < visibleRows && start + row < entries.size(); row++) {
                buttonList.add(new AlphaMenuButton(FOLDER_HISTORY_JOIN_BASE + row,
                        contentRight - 58, panelTop + 184 + row * 43, 50, 18, "JOIN"));
            }
        }
    }

    private String getPlaytimeFormatLabel() {
        String mode = com.alpharip.staffmod.hud.PlaytimeTrackerHud.getFormatMode();
        if ("months_days".equals(mode)) return "MONTHS / DAYS";
        if ("days_hours".equals(mode)) return "DAYS / HOURS";
        if ("hours_minutes".equals(mode)) return "HOURS / MINUTES";
        if ("minutes_seconds".equals(mode)) return "MINUTES / SECONDS";
        if ("seconds_millis".equals(mode)) return "SECONDS / MILLISECONDS";
        return "YEARS / MONTHS";
    }

    private void cyclePlaytimeFormat() {
        String[] modes = {"years_months", "months_days", "days_hours", "hours_minutes", "minutes_seconds", "seconds_millis"};
        String current = com.alpharip.staffmod.hud.PlaytimeTrackerHud.getFormatMode();
        int index = 0;
        for (int i = 0; i < modes.length; i++) if (modes[i].equals(current)) { index = i; break; }
        com.alpharip.staffmod.hud.PlaytimeTrackerHud.setFormatMode(modes[(index + 1) % modes.length]);
    }

    private int getFolderHistoryVisibleRows(String itemId) {
        int available = Math.max(1, panelTop + panelHeight - 24 - (panelTop + 184));
        int rowHeight = "server-history".equals(itemId) ? 43 : 36;
        return Math.max(1, available / rowHeight);
    }

    private void drawFolderFeatureSettingsPanel(int mouseX, int mouseY, float partialTicks) {
        FolderItem item = getSelectedFolderItem();
        if (item == null) return;

        int textX = contentLeft + 8;
        int textWidth = Math.max(80, contentRight - contentLeft - 16);
        drawString(fontRendererObj, "MODULE DETAILS", textX, panelTop + 40, ACCENT);
        drawWrappedTextLimited(item.description, textX, panelTop + 62, textWidth, 0xFFB8BDC8, 2);
        int statusY = ("afk-timer".equals(item.id) || "playtime-tracker".equals(item.id)) ? 178
                : ("block-placement-preview".equals(item.id) ? 164
                : ("session-timer".equals(item.id) ? 156 : 140));
        drawString(fontRendererObj, "STATUS: " + item.getStatus(), textX, panelTop + statusY,
                item.isEnabled() ? 0xFF9CE2AC : 0xFFB8BDC8);
        if ("block-placement-preview".equals(item.id)) {
            drawString(fontRendererObj, "Opacity controls preview transparency in 10% steps.",
                    textX, panelTop + 151, 0xFFB8BDC8);
        }
        if ("playtime-tracker".equals(item.id)) {
            long totalSeconds = com.alpharip.staffmod.hud.PlaytimeTrackerHud.getTotalPlaytimeSeconds();
            drawString(fontRendererObj, "TOTAL PLAYTIME: " + com.alpharip.staffmod.hud.PlaytimeTrackerHud.formatDuration(totalSeconds),
                    textX, panelTop + 198, 0xFFFFD866);
            drawWrappedTextLimited("Tracks cumulative Minecraft runtime and saves it locally between launches.",
                    textX, panelTop + 216, textWidth, 0xFFB8BDC8, 3);
        }

        if ("server-history".equals(item.id)) {
            drawServerHistoryDetails();
        } else if ("fight-history".equals(item.id)) {
            drawFightHistoryDetails();
        } else if (!item.toggleable) {
            drawWrappedTextLimited(item.isImplemented
                    ? "This entry is available, but its detailed controls are not yet integrated into the Mod Menu."
                    : "This feature is planned and is not currently implemented.",
                    textX, panelTop + 164, textWidth, 0xFFB8BDC8, 4);
        }
    }

    private void drawServerHistoryDetails() {
        List<com.alpharip.staffmod.serverhistory.ServerHistoryManager.Entry> entries =
                com.alpharip.staffmod.serverhistory.ServerHistoryManager.getEntries();
        int visibleRows = getFolderHistoryVisibleRows("server-history");
        int start = Math.min(historyScrollOffset, Math.max(0, entries.size() - visibleRows));
        drawString(fontRendererObj, "RECENT SERVERS (" + entries.size() + ")",
                contentLeft + 8, panelTop + 164, ACCENT);
        if (entries.isEmpty()) {
            drawString(fontRendererObj, "No servers saved yet.", contentLeft + 8, panelTop + 184, 0xFFB8BDC8);
            return;
        }
        for (int row = 0; row < visibleRows && start + row < entries.size(); row++) {
            com.alpharip.staffmod.serverhistory.ServerHistoryManager.Entry entry = entries.get(start + row);
            int y = panelTop + 181 + row * 43;
            drawRect(contentLeft + 6, y, contentRight - 4, y + 38, 0x9914171E);
            drawString(fontRendererObj, entry.getName(), contentLeft + 11, y + 4, 0xFFF3F4F6);
            drawString(fontRendererObj, entry.getAddress(), contentLeft + 11, y + 16, 0xFFB8BDC8);
            String visited = new java.text.SimpleDateFormat("dd MMM · HH:mm", Locale.ENGLISH)
                    .format(new java.util.Date(entry.getLastVisited()));
            drawString(fontRendererObj, "VISITED: " + visited + "  |  JOINS: " + entry.getJoinCount(),
                    contentLeft + 11, y + 28, 0xFFFFD866);
        }
        if (entries.size() > visibleRows) {
            drawString(fontRendererObj, "Scroll for more servers",
                    contentLeft + 8, panelTop + panelHeight - 18, 0xFF8E95A3);
        }
    }

    private void drawFightHistoryDetails() {
        List<com.alpharip.staffmod.fighthistory.FightHistoryManager.FightEntry> entries =
                com.alpharip.staffmod.fighthistory.FightHistoryManager.getEntries();
        int visibleRows = getFolderHistoryVisibleRows("fight-history");
        int start = Math.min(historyScrollOffset, Math.max(0, entries.size() - visibleRows));
        drawString(fontRendererObj, "RECENT FIGHTS (" + entries.size() + ")",
                contentLeft + 8, panelTop + 164, ACCENT);
        if (entries.isEmpty()) {
            drawString(fontRendererObj, "No fights recorded yet.", contentLeft + 8, panelTop + 184, 0xFFB8BDC8);
            return;
        }
        for (int row = 0; row < visibleRows && start + row < entries.size(); row++) {
            com.alpharip.staffmod.fighthistory.FightHistoryManager.FightEntry entry = entries.get(start + row);
            int y = panelTop + 181 + row * 36;
            drawRect(contentLeft + 6, y, contentRight - 4, y + 32, 0x9914171E);
            drawString(fontRendererObj, entry.getPlayerName(), contentLeft + 11, y + 3, 0xFFF3F4F6);
            String details = "FIGHTS: " + entry.getFightCount()
                    + (entry.isActive() ? "  |  ACTIVE" : "");
            drawString(fontRendererObj, details, contentLeft + 11, y + 14,
                    entry.isActive() ? 0xFF9CE2AC : 0xFFFFD866);
            String lastSeen = new java.text.SimpleDateFormat("dd MMM · HH:mm", Locale.ENGLISH)
                    .format(new java.util.Date(entry.getLastSeenAt()));
            drawString(fontRendererObj, "LAST SEEN: " + lastSeen,
                    contentLeft + 11, y + 24, 0xFF8E95A3);
        }
        if (entries.size() > visibleRows) {
            drawString(fontRendererObj, "Scroll for more fights",
                    contentLeft + 8, panelTop + panelHeight - 18, 0xFF8E95A3);
        }
    }

    private void addModuleSettingsButtons() {
        List<AlphaModule> navigationModules = getFilteredModules();
        int selectedIndex = -1;
        for (int i = 0; i < navigationModules.size(); i++) {
            if (navigationModules.get(i).getId().equals(selectedModuleId)) {
                selectedIndex = i;
                break;
            }
        }
        AlphaMenuButton previousModule = new AlphaMenuButton(SETTINGS_PREVIOUS,
                contentLeft + 8, panelTop + 7, 17, 17, "←");
        previousModule.enabled = selectedIndex > 0;
        buttonList.add(previousModule);
        buttonList.add(new AlphaMenuButton(SETTINGS_BACK,
                contentLeft + 28, panelTop + 7, 17, 17, "→"));

        if ("potion-effects".equals(settingsSubpage)) {
            int x = settingsLeft + 8, y = panelTop + 86;
            int w = Math.max(90, panelLeft + panelWidth - x - 12);
            buttonList.add(new AlphaMenuButton(POTION_MANAGER_BACK, x, panelTop + 52, w, 19, "BACK TO POTION HUD"));
            int listWidth = Math.max(86, (w - 8) / 2);
            for (int slot = 0; slot < POTION_PAGE_SIZE; slot++) {
                int index = potionEffectPage * POTION_PAGE_SIZE + slot;
                if (index >= potionEffectIds.size()) break;
                int effectId = potionEffectIds.get(index).intValue();
                PotionHudInfoEffectSetting setting = PotionHudInfoModule.getInstance().getEffect(effectId);
                String name = PotionHudInfoModule.getPotionName(effectId);
                if (name.length() > 16) name = name.substring(0, 15) + "…";
                buttonList.add(new AlphaMenuButton(POTION_LIST_BASE + slot, x, y + slot * 23, listWidth, 20,
                        name + (setting != null && setting.isEnabled() ? "  ON" : "  OFF"), false, index == potionEffectIndex));
            }
            int pageButtonY = panelTop + 263;
            buttonList.add(new AlphaMenuButton(POTION_PAGE_PREV, x, pageButtonY, 55, 18, "PREV", false, potionEffectPage > 0));
            buttonList.add(new AlphaMenuButton(POTION_PAGE_NEXT, x + 60, pageButtonY, 55, 18, "NEXT", false,
                    (potionEffectPage + 1) * POTION_PAGE_SIZE < potionEffectIds.size()));
            int actionX = x + listWidth + 8, actionW = w - listWidth - 8;
            buttonList.add(new AlphaMenuButton(POTION_TOGGLE, actionX, panelTop + 130, actionW, 20,
                    getSelectedPotionEffect() != null && getSelectedPotionEffect().isEnabled() ? "DISABLE" : "ENABLE"));
            buttonList.add(new AlphaMenuButton(POTION_EDIT, actionX, panelTop + 158, actionW, 20, "CUSTOMIZE"));
            buttonList.add(new AlphaMenuButton(POTION_IMPORT, actionX, panelTop + 186, actionW, 20, "COPY SETTINGS"));
            return;
        }
        if ("potion-effect-edit".equals(settingsSubpage)) {
            int x = settingsLeft + 8, w = Math.max(90, panelLeft + panelWidth - x - 12);
            int leftX = x + 2, rightX = x + w / 2 + 2;
            int[] down = {POTION_NAME_R_DOWN, POTION_NAME_G_DOWN, POTION_NAME_B_DOWN};
            int[] up = {POTION_NAME_R_UP, POTION_NAME_G_UP, POTION_NAME_B_UP};
            int[] timerDown = {POTION_TIMER_R_DOWN, POTION_TIMER_G_DOWN, POTION_TIMER_B_DOWN};
            int[] timerUp = {POTION_TIMER_R_UP, POTION_TIMER_G_UP, POTION_TIMER_B_UP};
            for (int i = 0; i < 3; i++) {
                int y = panelTop + 90 + i * 22;
                buttonList.add(new AlphaMenuButton(down[i], leftX, y, 22, 18, "-"));
                buttonList.add(new AlphaMenuButton(up[i], leftX + 92, y, 22, 18, "+"));
                buttonList.add(new AlphaMenuButton(timerDown[i], rightX, y, 22, 18, "-"));
                buttonList.add(new AlphaMenuButton(timerUp[i], rightX + 92, y, 22, 18, "+"));
            }
            int half = (w - 6) / 2;
            buttonList.add(new AlphaMenuButton(POTION_CHROMA_NAME, x, panelTop + 158, half, 17, "CHROMA NAME: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isChromaName() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_CHROMA_TIMER, x + half + 6, panelTop + 158, half, 17, "CHROMA TIMER: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isChromaTimer() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_BOLD, x, panelTop + 177, half, 17, "BOLD: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isBold() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_ITALIC, x + half + 6, panelTop + 177, half, 17, "ITALIC: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isItalic() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_UNDERLINE, x, panelTop + 196, half, 17, "UNDERLINE: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isUnderlined() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_FLICKER, x + half + 6, panelTop + 196, half, 17, "FLICKER: " + (getSelectedPotionEffect() != null && getSelectedPotionEffect().isFlickerWhenLow() ? "ON" : "OFF")));
            buttonList.add(new AlphaMenuButton(POTION_THRESHOLD_DOWN, x, panelTop + 220, 22, 16, "-"));
            buttonList.add(new AlphaMenuButton(POTION_THRESHOLD_UP, x + half - 22, panelTop + 220, 22, 16, "+"));
            buttonList.add(new AlphaMenuButton(POTION_SPEED_DOWN, x + half + 6, panelTop + 220, 22, 16, "-"));
            buttonList.add(new AlphaMenuButton(POTION_SPEED_UP, x + w - 22, panelTop + 220, 22, 16, "+"));
            potionEffectNameField = new GuiTextField(884, fontRendererObj, x + 2, panelTop + 250, w - 4, 17);
            potionEffectNameField.setMaxStringLength(64);
            PotionHudInfoEffectSetting selected = getSelectedPotionEffect();
            potionEffectNameField.setText(selected == null ? "" : selected.getCustomName());
            buttonList.add(new AlphaMenuButton(POTION_EDITOR_SAVE, x, panelTop + 272, half, 16, "SAVE"));
            buttonList.add(new AlphaMenuButton(POTION_EDITOR_BACK, x + half + 6, panelTop + 272, half, 16, "BACK"));
            return;
        }
        if ("potion-effect-import".equals(settingsSubpage)) {
            int x = settingsLeft + 8, w = Math.max(90, panelLeft + panelWidth - x - 12);
            buttonList.add(new AlphaMenuButton(POTION_IMPORT_PREV, x, panelTop + 160, 55, 18, "PREV", false, potionImportSourceIndex > 0));
            buttonList.add(new AlphaMenuButton(POTION_IMPORT_NEXT, x + w - 55, panelTop + 160, 55, 18, "NEXT", false, potionImportSourceIndex < potionImportSourceIds.size() - 1));
            buttonList.add(new AlphaMenuButton(POTION_IMPORT_COPY, x, panelTop + 263, (w - 6) / 2, 18, "COPY"));
            buttonList.add(new AlphaMenuButton(POTION_IMPORT_BACK, x + (w - 6) / 2 + 6, panelTop + 263, (w - 6) / 2, 18, "BACK"));
            return;
        }
        if ("legacy-list".equals(settingsSubpage)) {
            int x = settingsLeft + 8;
            int y = panelTop + 82;
            int totalWidth = Math.max(90, panelLeft + panelWidth - x - 12);
            int columnGap = 6;
            int buttonWidth = (totalWidth - columnGap) / 2;
            int rowSpacing = 23;
            int buttonHeight = 18;
            LegacyPvpSettings.load();
            LegacyPvpFeatureCatalog.Feature[] features = LegacyPvpFeatureCatalog.getAll();
            for (int i = 0; i < features.length; i++) {
                int column = i % 2;
                int row = i / 2;
                int buttonX = x + column * (buttonWidth + columnGap);
                buttonList.add(new AlphaMenuButton(LEGACY_FEATURE_BASE + i, buttonX,
                        y + row * rowSpacing, buttonWidth, buttonHeight, features[i].label));
            }
            return;
        }
        if ("legacy-detail".equals(settingsSubpage)) {
            int x = settingsLeft + 8;
            int y = panelTop + 52;
            buttonList.add(new AlphaMenuButton(LEGACY_DETAIL_BACK, x, y, 116, 18, "BACK TO LEGACY PVP"));
            LegacyPvpFeatureCatalog.Feature feature = getLegacySelectedFeature();
            if (feature != null && isLegacyToggleAvailable(feature.id)) {
                buttonList.add(new AlphaMenuButton(LEGACY_TOGGLE, x, panelTop + 263, 104, 18,
                        getLegacyToggleLabel(feature.id)));
            }
            return;
        }
        if ("keystrokes-colors".equals(settingsSubpage)) {
            int x = settingsLeft + 8;
            int y = panelTop + 254;
            int w = Math.max(90, panelLeft + panelWidth - x - 12);
            buttonList.add(new AlphaMenuButton(COLOR_SAVE, x, y, (w - 6) / 2, 19, "SAVE COLORS"));
            buttonList.add(new AlphaMenuButton(COLOR_BACK, x + (w - 6) / 2 + 6, y, (w - 6) / 2, 19, "CANCEL"));
            int[] colors = {KeystrokesMod.getBackgroundColor(), KeystrokesMod.getPressedBackgroundColor(),
                    KeystrokesMod.getTextColor(), KeystrokesMod.getPressedTextColor(), KeystrokesMod.getBorderColor()};
            for (int i = 0; i < keystrokesColorFields.length; i++) {
                keystrokesColorFields[i] = new GuiTextField(i, fontRendererObj, x + 106, panelTop + 90 + i * 28, w - 112, 18);
                keystrokesColorFields[i].setMaxStringLength(9);
                keystrokesColorFields[i].setText(String.format(Locale.ROOT, "%08X", colors[i]));
                keystrokesColorFields[i].setTextColor(0xFFE7E9EE);
                keystrokesColorFields[i].setDisabledTextColour(0xFF9DA4B1);
            }
            return;
        }
        AlphaModule module = AlphaModuleRegistry.find(selectedModuleId);
        int x = settingsLeft + 8;
        int y = panelTop + 82;
        int w = Math.max(90, panelLeft + panelWidth - x - 12);
        if (module == null || !module.isUnlocked() || !module.isImplemented()) return;
        String moduleToggleLabel = "faction-nametags".equals(module.getId())
                ? "OTHER PLAYERS' APOLLO NAMETAGS: " + onOff(module.isEnabled())
                : "MODULE: " + onOff(module.isEnabled());
        buttonList.add(new AlphaMenuButton(SETTINGS_BASE, x, y, w, 20,
                moduleToggleLabel, module.isEnabled()));
        y += 25;
        String id = module.getId();
        if ("faction-nametags".equals(id)) {
            int columnGap = 6;
            int columnWidth = (w - columnGap) / 2;
            int firstColumn = x;
            int secondColumn = x + columnWidth + columnGap;
            int rowOne = y + 2;
            int rowTwo = y + 27;
            int rowThree = y + 52;

            buttonList.add(new ApolloLineToggle(SETTINGS_BASE + 1, firstColumn, rowOne,
                    columnWidth, 20, "Player Name", AlphaClientConfig.isApolloNametagLineEnabled(0)));
            buttonList.add(new ApolloLineToggle(SETTINGS_BASE + 2, secondColumn, rowOne,
                    columnWidth, 20, "Faction / DTR", AlphaClientConfig.isApolloNametagLineEnabled(1)));
            buttonList.add(new ApolloLineToggle(SETTINGS_BASE + 3, firstColumn, rowTwo,
                    columnWidth, 20, "HP", AlphaClientConfig.isApolloNametagLineEnabled(2)));
            buttonList.add(new ApolloLineToggle(SETTINGS_BASE + 4, secondColumn, rowTwo,
                    columnWidth, 20, "CPS", AlphaClientConfig.isApolloNametagLineEnabled(3)));
            buttonList.add(new ApolloLineToggle(SETTINGS_BASE + 5, firstColumn, rowThree,
                    columnWidth, 20, "MS", AlphaClientConfig.isApolloNametagLineEnabled(4)));
            return;
        }
        if ("fps".equals(id)) {
            addSettingButton(1,x,y,w,"HUD BACKGROUND: "+onOff(FpsMod.isShowBackground())); y+=24;
            addSettingButton(2,x,y,w,"TEXT COLOR: "+FpsMod.getColorName());
        } else if ("ping".equals(id)) {
            addSettingButton(1,x,y,w,"HUD BACKGROUND: "+onOff(PingMod.isShowBackground())); y+=24;
            addSettingButton(2,x,y,w,"TEXT COLOR: "+PingMod.getColorName());
        } else if ("cps".equals(id)) {
            addSettingButton(1,x,y,w,"HUD BACKGROUND: "+onOff(CpsMod.isShowBackground())); y+=24;
            addSettingButton(2,x,y,w,"TEXT COLOR: "+CpsMod.getColorName()); y+=24;
            addSettingButton(3,x,y,w,"DISPLAY: "+CpsMod.getDisplayModeName());
        } else if ("combo-counter".equals(id)) {
            addSettingButton(1,x,y,w,"HUD BACKGROUND: "+onOff(ComboCounter.getInstance().isShowBackground())); y+=24;
            addSettingButton(2,x,y,w,"TEXT COLOR: "+ComboCounter.getInstance().getColorName());
        } else if ("armor-hud-info".equals(id)) {
            addSettingButton(30,x,y,w,"ITEM NAMES: "+onOff(InfoHudModules.getArmorShowNames())); y+=24;
            addSettingButton(31,x,y,w,"DURABILITY: "+onOff(InfoHudModules.getArmorShowDurability())); y+=24;
            addSettingButton(32,x,y,w,"LAYOUT: "+InfoHudModules.getArmorLayoutName()); y+=24;
            addSettingButton(33,x,y,w,"HUD COLOR: "+InfoHudModules.getArmorColorName());
        } else if ("potion-hud-info".equals(id)) {
            PotionHudInfoModule p=PotionHudInfoModule.getInstance(); p.load();
            y = panelTop + 106;
            addCompactSettingButton(40,x,y,w,"POTION ICONS: "+onOff(p.isRenderIcons())); y+=20;
            addCompactSettingButton(41,x,y,w,"AMPLIFIER LEVELS ABOVE IV: "+onOff(p.isRenderLevelsAbove4())); y+=20;
            addCompactSettingButton(42,x,y,w,"SHOW WHILE CHAT IS OPEN: "+onOff(p.isShowWhileChat())); y+=20;
            addCompactSettingButton(43,x,y,w,"ROMAN NUMERAL LEVELS: "+onOff(p.isRomanNumerals())); y+=20;
            addCompactSettingButton(44,x,y,w/2,"OPACITY -"); addCompactSettingButton(45,x+w/2,y,w-w/2,"OPACITY +"); y+=20;
            addCompactSettingButton(46,x,y,w/2,"SCALE -"); addCompactSettingButton(47,x+w/2,y,w-w/2,"SCALE +"); y+=20;
            addCompactSettingButton(48,x,y,w,"MANAGE POTION EFFECTS");
        } else if ("keystrokes".equals(id)) {
            y = panelTop + 105;
            addCompactSettingButton(10,x,y,w,"SHOW CLICKS: "+onOff(KeystrokesMod.isShowClicks())); y+=17;
            addCompactSettingButton(11,x,y,w,"SHOW LMB/RMB CPS: "+onOff(KeystrokesMod.isShowCps())); y+=17;
            addCompactSettingButton(12,x,y,w,"SHOW SPACE BAR: "+onOff(KeystrokesMod.isShowSpaceBar())); y+=17;
            addCompactSettingButton(13,x,y,w,"SHOW MOVEMENT KEYS: "+onOff(KeystrokesMod.isShowMovementKeys())); y+=17;
            addCompactSettingButton(14,x,y,w,"REPLACE WITH ARROWS: "+onOff(KeystrokesMod.isUseArrows())); y+=17;
            addCompactSettingButton(15,x,y,w,"OUTER BORDER: "+onOff(KeystrokesMod.isBorder())); y+=17;
            addCompactSettingButton(16,x,y,w,"TEXT SHADOW: "+onOff(KeystrokesMod.isTextShadow())); y+=17;
            addCompactSettingButton(17,x,y,w/2,"FADE - ("+KeystrokesMod.getFadeDelay()+" ms)");
            addCompactSettingButton(18,x+w/2,y,w-w/2,"FADE + ("+KeystrokesMod.getFadeDelay()+" ms)"); y+=17;
            addCompactSettingButton(19,x,y,w/2,"BOX - ("+KeystrokesMod.getBoxSize()+")");
            addCompactSettingButton(20,x+w/2,y,w-w/2,"BOX + ("+KeystrokesMod.getBoxSize()+")"); y+=17;
            addCompactSettingButton(21,x,y,w/2,"BORDER - ("+KeystrokesMod.getBorderThickness()+")");
            addCompactSettingButton(22,x+w/2,y,w-w/2,"BORDER + ("+KeystrokesMod.getBorderThickness()+")"); y+=17;
            addCompactSettingButton(23,x,y,w,"CUSTOMIZE COLORS");
        } else if ("legacy-pvp".equals(id)) {
            buttonList.add(new AlphaMenuButton(LEGACY_OPEN, x, y, w, 19, "OPEN LEGACY PVP FEATURES"));
        } else if ("world-edit-rogue".equals(id)) {
            addSettingButton(50, x, y, w,
                    "SURVIVAL CHEATS: " + onOff(WorldEditCheatSettings.areCheatsEnabled()));
        } else if ("name-viewer".equals(id)) {
            addSettingButton(1, x, y, w,
                    "APOLLO NAMETAGS: " + onOff(AlphaClientConfig.isApolloNametagsEnabled()));
        }
    }

    private void addSettingButton(int id,int x,int y,int width,String label) {
        buttonList.add(new AlphaMenuButton(SETTINGS_BASE+id,x,y,width,19,label));
    }
    private void addCompactSettingButton(int id,int x,int y,int width,String label) {
        buttonList.add(new AlphaMenuButton(SETTINGS_BASE+id,x,y,width,16,label));
    }
    private String onOff(boolean value) { return value ? "ON" : "OFF"; }

    private void drawModuleSettingsPanel(int mouseX,int mouseY,float partialTicks) {
        AlphaModule module=AlphaModuleRegistry.find(selectedModuleId);
        int x=settingsLeft+8, right=panelLeft+panelWidth-10;
        if ("potion-effects".equals(settingsSubpage)) {
            drawString(fontRendererObj, "MODS  >  POTION HUD  >  EFFECTS", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, "POTION EFFECTS", x, panelTop + 40, ACCENT);
            PotionHudInfoEffectSetting selected = getSelectedPotionEffect();
            if (selected != null && potionEffectIndex < potionEffectIds.size()) {
                int effectId = potionEffectIds.get(potionEffectIndex).intValue();
                drawString(fontRendererObj, PotionHudInfoModule.getPotionName(effectId), x + Math.max(90, (right - x - 8) / 2) + 8, panelTop + 90, 0xFFE7E9EE);
                drawString(fontRendererObj, selected.isEnabled() ? "Visible in HUD" : "Hidden from HUD", x + Math.max(90, (right - x - 8) / 2) + 8, panelTop + 110, selected.isEnabled() ? 0xFF9CE2AC : 0xFFB8BDC8);
                drawWrappedTextLimited("Customize the effect label, colors, text style and low-duration warning.", x + Math.max(90, (right - x - 8) / 2) + 8, panelTop + 142, Math.max(60, right - x - Math.max(90, (right - x - 8) / 2) - 12), 0xFFB8BDC8, 5);
            }
            drawString(fontRendererObj, "PAGE " + (potionEffectPage + 1) + " / " + Math.max(1, (potionEffectIds.size() + POTION_PAGE_SIZE - 1) / POTION_PAGE_SIZE), x, panelTop + 248, 0xFFB8BDC8);
            return;
        }        if ("potion-effect-edit".equals(settingsSubpage)) {
            PotionHudInfoEffectSetting setting = getSelectedPotionEffect();
            drawString(fontRendererObj, "MODS  >  POTION HUD  >  CUSTOMIZE", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, "CUSTOMIZE EFFECT", x, panelTop + 40, ACCENT);
            if (setting != null) {
                drawString(fontRendererObj, "NAME COLOR", x + 4, panelTop + 76, 0xFFB8BDC8);
                drawString(fontRendererObj, "TIMER COLOR", x + Math.max(130, (right - x) / 2), panelTop + 76, 0xFFB8BDC8);
                drawRect(x + 4, panelTop + 84, x + Math.max(110, (right - x) / 2 - 8), panelTop + 88, 0xFF000000 | (setting.getRawNameColor() & 0xFFFFFF));
                drawRect(x + Math.max(130, (right - x) / 2), panelTop + 84, right - 4, panelTop + 88, 0xFF000000 | (setting.getRawTimerColor() & 0xFFFFFF));
                String[] rgb = {"R", "G", "B"};
                for (int i = 0; i < 3; i++) {
                    int shift = 16 - i * 8, yy = panelTop + 96 + i * 23;
                    drawString(fontRendererObj, rgb[i] + " " + ((setting.getRawNameColor() >> shift) & 255), x + 34, yy + 5, 0xFFE7E9EE);
                    drawString(fontRendererObj, rgb[i] + " " + ((setting.getRawTimerColor() >> shift) & 255), x + Math.max(160, (right - x) / 2 + 28), yy + 5, 0xFFE7E9EE);
                }
                drawString(fontRendererObj, "Threshold: " + setting.getFlickerStartTime() + " sec", x + 30, panelTop + 224, 0xFFE7E9EE);
                drawString(fontRendererObj, "Speed: " + setting.getFlickerSpeed() + " ms", x + Math.max(150, (right - x) / 2 + 28), panelTop + 224, 0xFFE7E9EE);
                drawString(fontRendererObj, "CUSTOM NAME", x + 2, panelTop + 240, 0xFFB8BDC8);
                if (potionEffectNameField != null) potionEffectNameField.drawTextBox();
            }
            return;
        }
        if ("potion-effect-import".equals(settingsSubpage)) {
            drawString(fontRendererObj, "MODS  >  POTION HUD  >  COPY SETTINGS", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, "COPY EFFECT SETTINGS", x, panelTop + 40, ACCENT);
            int target = getSelectedPotionEffectId();
            int source = getPotionImportSourceId();
            drawString(fontRendererObj, "TARGET", x + 4, panelTop + 95, 0xFFB8BDC8);
            drawString(fontRendererObj, target < 0 ? "None" : PotionHudInfoModule.getPotionName(target), x + 4, panelTop + 111, 0xFFE7E9EE);
            drawString(fontRendererObj, "SOURCE", x + 4, panelTop + 135, 0xFFB8BDC8);
            drawString(fontRendererObj, source < 0 ? "No source effects" : PotionHudInfoModule.getPotionName(source), x + 4, panelTop + 151, 0xFFE7E9EE);
            drawWrappedTextLimited("Copying replaces the target effect's current settings.", x + 4, panelTop + 190, right - x - 8, 0xFFFFD866, 3);
            if (!potionImportSourceIds.isEmpty()) drawString(fontRendererObj, (potionImportSourceIndex + 1) + " / " + potionImportSourceIds.size(), x + 4, panelTop + 185, 0xFFB8BDC8);
            return;
        }
        if ("legacy-list".equals(settingsSubpage)) {
            drawString(fontRendererObj, "MODS  >  LEGACY PVP", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, "LEGACY PVP FEATURES", x, panelTop + 40, ACCENT);
            drawWrappedTextLimited("Select a feature to inspect its status, details and available controls.", x, panelTop + 65, right - x - 4, 0xFFB8BDC8, 2);
            return;
        }
        if ("legacy-detail".equals(settingsSubpage)) {
            LegacyPvpFeatureCatalog.Feature feature = getLegacySelectedFeature();
            drawString(fontRendererObj, "MODS  >  LEGACY PVP  >  FEATURE", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, feature == null ? "FEATURE NOT FOUND" : feature.label.toUpperCase(Locale.ROOT), x, panelTop + 40, ACCENT);
            if (feature != null) {
                String status = LegacyPvpFeatureCatalog.getStatusLabel(feature.status);
                if (("blockhit".equals(feature.id) && !LegacyPvpTransformer.isInstalled())
                        || ("missed-swing-delay".equals(feature.id) && !LegacyPvpTransformer.isMissedSwingDelayInstalled())
                        || ("bow-animation".equals(feature.id) && !LegacyPvpTransformer.isBowAnimationInstalled())
                        || ("sword-swing".equals(feature.id) && !LegacyPvpTransformer.isSwordSwingInstalled())
                        || ("rod-animation".equals(feature.id) && !LegacyPvpTransformer.isRodAnimationInstalled())) status = "HOOK NOT LOADED";
                drawString(fontRendererObj, status, x, panelTop + 76, isLegacyToggleAvailable(feature.id) ? 0xFF9CE2AC : 0xFFFFD866);
                drawWrappedTextLimited(feature.detail, x, panelTop + 100, right - x - 4, 0xFFE7E9EE, 8);
                if (!isLegacyToggleAvailable(feature.id)) {
                    drawWrappedTextLimited("No control is available for this feature in the current client build.", x, panelTop + 250, right - x - 4, 0xFFB8BDC8, 3);
                }
            }
            return;
        }
        if ("keystrokes-colors".equals(settingsSubpage)) {
            drawString(fontRendererObj, "MODS  >  KEYSTROKES  >  COLORS", x, panelTop + 30, 0xFFB8BDC8);
            drawString(fontRendererObj, "KEYSTROKES COLORS", x, panelTop + 40, ACCENT);
            String[] labels = {"BACKGROUND", "PRESSED BACKGROUND", "TEXT", "PRESSED TEXT", "BORDER"};
            for (int i = 0; i < keystrokesColorFields.length; i++) {
                drawString(fontRendererObj, labels[i], x, panelTop + 94 + i * 28, 0xFFE7E9EE);
                if (keystrokesColorFields[i] != null) keystrokesColorFields[i].drawTextBox();
            }
            drawWrappedTextLimited("Enter 8-digit AARRGGBB hex values. A 6-digit RGB value is also accepted.",
                    x, panelTop + 232, right - x - 4, 0xFFB8BDC8, 2);
            return;
        }
        drawString(fontRendererObj,"MODULE DETAILS",x,panelTop+40,ACCENT);
        if(module==null)return;
        String id=module.getId();
        boolean specialized="fps".equals(id)||"ping".equals(id)||"cps".equals(id)||"combo-counter".equals(id)
                ||"armor-hud-info".equals(id)||"potion-hud-info".equals(id)||"keystrokes".equals(id)
                ||"legacy-pvp".equals(id)||"name-viewer".equals(id)||"faction-nametags".equals(id);
        if(!specialized)drawWrappedTextLimited(module.getDescription(),x,panelTop+111,right-x-4,0xFFB8BDC8,3);
        if(!module.isImplemented())drawString(fontRendererObj,"This module is not implemented yet.",x,panelTop+154,0xFFFFD866);
        else if(!module.isUnlocked())drawString(fontRendererObj,"Your current rank does not unlock this module.",x,panelTop+154,0xFFFFD866);
        if("name-viewer".equals(id)) {
            drawWrappedTextLimited("Displays your own name and Alpha rank above your player in third person.",
                    x, panelTop + 140, right - x - 4, 0xFFB8BDC8, 3);
            drawWrappedTextLimited("Apollo nametags are custom lines sent by supported servers and displayed above players.",
                    x, panelTop + 184, right - x - 4, 0xFFB8BDC8, 4);
        }
        if("faction-nametags".equals(id))drawWrappedTextLimited(
                "Controls server-provided Apollo nametag lines above other players. Turn this off to hide their Apollo lines without changing your own Name Viewer setting.",
                x,panelTop+184,right-x-4,0xFFB8BDC8,4);
        if("potion-hud-info".equals(id)){
            PotionHudInfoModule p=PotionHudInfoModule.getInstance();
            drawString(fontRendererObj,"Opacity: "+p.getOpacity()+" / 255",x,panelTop+252,0xFFE7E9EE);
            drawString(fontRendererObj,"Scale: "+String.format(Locale.ROOT,"%.2f",p.getScale()),x,panelTop+266,0xFFE7E9EE);
        }
        if(!specialized && module.isImplemented()){
            List<AlphaModuleFeature> features=module.getFeatures();
            int y=panelTop+150;
            drawString(fontRendererObj,"MODULE FEATURES",x,y,ACCENT); y+=12;
            for(int i=0;i<features.size()&&i<8;i++){
                AlphaModuleFeature f=features.get(i);
                drawString(fontRendererObj,f.getName(),x,y,0xFFE7E9EE);
                String status=f.getStatusLabel();
                drawString(fontRendererObj,status,right-4-fontRendererObj.getStringWidth(status),y,
                        f.isAvailable()?0xFF9CE2AC:0xFFB8BDC8);
                y+=15;
            }
        }
    }

    private void refreshPotionEffectIds() {
        potionEffectIds.clear();
        for (int i = 0; i < Potion.potionTypes.length; i++) if (Potion.potionTypes[i] != null) potionEffectIds.add(Integer.valueOf(i));
        potionEffectIndex = Math.max(0, Math.min(potionEffectIndex, Math.max(0, potionEffectIds.size() - 1)));
        potionEffectPage = Math.max(0, Math.min(potionEffectPage, Math.max(0, (potionEffectIds.size() - 1) / POTION_PAGE_SIZE)));
    }
    private int getSelectedPotionEffectId() {
        return potionEffectIds.isEmpty() ? -1 : potionEffectIds.get(Math.max(0, Math.min(potionEffectIndex, potionEffectIds.size() - 1))).intValue();
    }
    private PotionHudInfoEffectSetting getSelectedPotionEffect() {
        int id = getSelectedPotionEffectId();
        return id < 0 ? null : PotionHudInfoModule.getInstance().getEffect(id);
    }
    private void refreshPotionImportSources() {
        potionImportSourceIds.clear();
        int target = getSelectedPotionEffectId();
        for (int i = 0; i < Potion.potionTypes.length; i++) if (Potion.potionTypes[i] != null && i != target) potionImportSourceIds.add(Integer.valueOf(i));
        potionImportSourceIndex = Math.max(0, Math.min(potionImportSourceIndex, Math.max(0, potionImportSourceIds.size() - 1)));
    }
    private int getPotionImportSourceId() {
        return potionImportSourceIds.isEmpty() ? -1 : potionImportSourceIds.get(Math.max(0, Math.min(potionImportSourceIndex, potionImportSourceIds.size() - 1))).intValue();
    }
    private int adjustPotionColor(int color, int shift, int amount) {
        int value = Math.max(0, Math.min(255, ((color >> shift) & 255) + amount));
        return (color & ~(255 << shift)) | (value << shift);
    }
    private void handlePotionEditorAction(int id) {
        PotionHudInfoEffectSetting setting = getSelectedPotionEffect();
        if (setting == null) return;
        if (potionEffectNameField != null) setting.setCustomName(potionEffectNameField.getText());
        int name = setting.getRawNameColor(), timer = setting.getRawTimerColor();
        switch (id) {
            case POTION_NAME_R_DOWN: setting.setNameColor(adjustPotionColor(name, 16, -16)); break;
            case POTION_NAME_G_DOWN: setting.setNameColor(adjustPotionColor(name, 8, -16)); break;
            case POTION_NAME_B_DOWN: setting.setNameColor(adjustPotionColor(name, 0, -16)); break;
            case POTION_TIMER_R_DOWN: setting.setTimerColor(adjustPotionColor(timer, 16, -16)); break;
            case POTION_TIMER_G_DOWN: setting.setTimerColor(adjustPotionColor(timer, 8, -16)); break;
            case POTION_TIMER_B_DOWN: setting.setTimerColor(adjustPotionColor(timer, 0, -16)); break;
            case POTION_NAME_R_UP: setting.setNameColor(adjustPotionColor(name, 16, 16)); break;
            case POTION_NAME_G_UP: setting.setNameColor(adjustPotionColor(name, 8, 16)); break;
            case POTION_NAME_B_UP: setting.setNameColor(adjustPotionColor(name, 0, 16)); break;
            case POTION_TIMER_R_UP: setting.setTimerColor(adjustPotionColor(timer, 16, 16)); break;
            case POTION_TIMER_G_UP: setting.setTimerColor(adjustPotionColor(timer, 8, 16)); break;
            case POTION_TIMER_B_UP: setting.setTimerColor(adjustPotionColor(timer, 0, 16)); break;
            case POTION_CHROMA_NAME: setting.setChromaName(!setting.isChromaName()); break;
            case POTION_CHROMA_TIMER: setting.setChromaTimer(!setting.isChromaTimer()); break;
            case POTION_BOLD: setting.setBold(!setting.isBold()); break;
            case POTION_ITALIC: setting.setItalic(!setting.isItalic()); break;
            case POTION_UNDERLINE: setting.setUnderlined(!setting.isUnderlined()); break;
            case POTION_FLICKER: setting.setFlickerWhenLow(!setting.isFlickerWhenLow()); break;
            case POTION_THRESHOLD_DOWN: setting.setFlickerStartTime(setting.getFlickerStartTime() - 1); break;
            case POTION_THRESHOLD_UP: setting.setFlickerStartTime(setting.getFlickerStartTime() + 1); break;
            case POTION_SPEED_DOWN: setting.setFlickerSpeed(setting.getFlickerSpeed() - 1); break;
            case POTION_SPEED_UP: setting.setFlickerSpeed(setting.getFlickerSpeed() + 1); break;
        }
    }

    private LegacyPvpFeatureCatalog.Feature getLegacySelectedFeature() {
        for (LegacyPvpFeatureCatalog.Feature feature : LegacyPvpFeatureCatalog.getAll()) {
            if (feature.id.equals(legacySelectedFeatureId)) return feature;
        }
        return null;
    }

    private boolean isLegacyToggleAvailable(String id) {
        if ("blockhit".equals(id)) return LegacyPvpTransformer.isInstalled();
        if ("missed-swing-delay".equals(id)) return LegacyPvpTransformer.isMissedSwingDelayInstalled();
        if ("bow-animation".equals(id)) return LegacyPvpTransformer.isBowAnimationInstalled();
        if ("sword-swing".equals(id)) return LegacyPvpTransformer.isSwordSwingInstalled();
        if ("rod-animation".equals(id)) return LegacyPvpTransformer.isRodAnimationInstalled();
        if ("potion-punch".equals(id)) return true;
        return "camera-bobbing".equals(id);
    }

    private String getLegacyToggleLabel(String id) {
        if ("blockhit".equals(id)) return LegacyPvpSettings.isBlockhitEnabled() ? "BLOCKHIT: ON" : "BLOCKHIT: OFF";
        if ("camera-bobbing".equals(id)) return LegacyPvpSettings.isDisableViewBobbing() ? "BOBBING: OFF" : "BOBBING: ON";
        if ("bow-animation".equals(id)) return LegacyPvpSettings.isLegacyBowAnimationEnabled() ? "LEGACY BOW: ON" : "LEGACY BOW: OFF";
        if ("potion-punch".equals(id)) return LegacyPvpSettings.isPotionPunchAnimationEnabled() ? "POTION PUNCH: ON" : "POTION PUNCH: OFF";
        if ("sword-swing".equals(id)) return LegacyPvpSettings.isLegacySwordSwingEnabled() ? "SWORD SWING: ON" : "SWORD SWING: OFF";
        if ("rod-animation".equals(id)) return LegacyPvpSettings.isLegacyRodAnimationEnabled() ? "ROD ANIMATION: ON" : "ROD ANIMATION: OFF";
        if ("food-drink-animation".equals(id)) return LegacyPvpSettings.isFoodDrinkAnimationEnabled() ? "FOOD/DRINK ANIMATION: ON" : "FOOD/DRINK ANIMATION: OFF";
        return LegacyPvpSettings.isRemoveMissedSwingDelayEnabled() ? "MISS DELAY: OFF" : "MISS DELAY: ON";
    }

    private void toggleLegacyFeature(String id) {
        if ("blockhit".equals(id) && LegacyPvpTransformer.isInstalled()) LegacyPvpSettings.setBlockhitEnabled(!LegacyPvpSettings.isBlockhitEnabled());
        else if ("camera-bobbing".equals(id)) LegacyPvpSettings.setDisableViewBobbing(!LegacyPvpSettings.isDisableViewBobbing());
        else if ("missed-swing-delay".equals(id) && LegacyPvpTransformer.isMissedSwingDelayInstalled()) LegacyPvpSettings.setRemoveMissedSwingDelayEnabled(!LegacyPvpSettings.isRemoveMissedSwingDelayEnabled());
        else if ("bow-animation".equals(id) && LegacyPvpTransformer.isBowAnimationInstalled()) LegacyPvpSettings.setLegacyBowAnimationEnabled(!LegacyPvpSettings.isLegacyBowAnimationEnabled());
        else if ("potion-punch".equals(id)) LegacyPvpSettings.setPotionPunchAnimationEnabled(!LegacyPvpSettings.isPotionPunchAnimationEnabled());
        else if ("sword-swing".equals(id) && LegacyPvpTransformer.isSwordSwingInstalled()) LegacyPvpSettings.setLegacySwordSwingEnabled(!LegacyPvpSettings.isLegacySwordSwingEnabled());
        else if ("rod-animation".equals(id) && LegacyPvpTransformer.isRodAnimationInstalled()) LegacyPvpSettings.setLegacyRodAnimationEnabled(!LegacyPvpSettings.isLegacyRodAnimationEnabled());
        else if ("food-drink-animation".equals(id)) LegacyPvpSettings.setFoodDrinkAnimationEnabled(!LegacyPvpSettings.isFoodDrinkAnimationEnabled());
    }

    private void handleModuleSetting(int setting) {
        AlphaModule module=AlphaModuleRegistry.find(selectedModuleId);
        if(module==null||!module.isUnlocked()||!module.isImplemented())return;
        if(setting==0){module.setEnabled(!module.isEnabled());return;}
        String id=module.getId();
        if("fps".equals(id)){if(setting==1)FpsMod.setShowBackground(!FpsMod.isShowBackground());else if(setting==2)FpsMod.cycleColor();}
        else if("ping".equals(id)){if(setting==1)PingMod.setShowBackground(!PingMod.isShowBackground());else if(setting==2)PingMod.cycleColor();}
        else if("cps".equals(id)){
            if(setting==1)CpsMod.setShowBackground(!CpsMod.isShowBackground());
            else if(setting==2)CpsMod.cycleColor();
            else if(setting==3){int m=CpsMod.getDisplayMode();CpsMod.setDisplayMode(m==CpsMod.MODE_BOTH?CpsMod.MODE_LEFT:m==CpsMod.MODE_LEFT?CpsMod.MODE_RIGHT:CpsMod.MODE_BOTH);}
        } else if("combo-counter".equals(id)){
            if(setting==1)ComboCounter.getInstance().setShowBackground(!ComboCounter.getInstance().isShowBackground());
            else if(setting==2)ComboCounter.getInstance().cycleColor();
        } else if("armor-hud-info".equals(id)){
            if(setting==30)InfoHudModules.toggleArmorShowNames();else if(setting==31)InfoHudModules.toggleArmorShowDurability();
            else if(setting==32)InfoHudModules.cycleArmorLayout();else if(setting==33)InfoHudModules.cycleArmorColor();
        } else if("potion-hud-info".equals(id)){
            PotionHudInfoModule p=PotionHudInfoModule.getInstance();
            if(setting==40)p.setRenderIcons(!p.isRenderIcons());else if(setting==41)p.setRenderLevelsAbove4(!p.isRenderLevelsAbove4());
            else if(setting==42)p.setShowWhileChat(!p.isShowWhileChat());else if(setting==43)p.setRomanNumerals(!p.isRomanNumerals());
            else if(setting==44)p.setOpacity(p.getOpacity()-16);else if(setting==45)p.setOpacity(p.getOpacity()+16);
            else if(setting==46)p.setScale(p.getScale()-0.05F);else if(setting==47)p.setScale(p.getScale()+0.05F);
            else if(setting==48){PotionHudInfoModule.getInstance().load();refreshPotionEffectIds();potionEffectIndex=0;potionEffectPage=0;settingsSubpage="potion-effects";initGui();}
        } else if("keystrokes".equals(id)){
            if(setting==10)KeystrokesMod.setShowClicks(!KeystrokesMod.isShowClicks());else if(setting==11)KeystrokesMod.setShowCps(!KeystrokesMod.isShowCps());
            else if(setting==12)KeystrokesMod.setShowSpaceBar(!KeystrokesMod.isShowSpaceBar());else if(setting==13)KeystrokesMod.setShowMovementKeys(!KeystrokesMod.isShowMovementKeys());
            else if(setting==14)KeystrokesMod.setUseArrows(!KeystrokesMod.isUseArrows());else if(setting==15)KeystrokesMod.setBorder(!KeystrokesMod.isBorder());
            else if(setting==16)KeystrokesMod.setTextShadow(!KeystrokesMod.isTextShadow());else if(setting==17)KeystrokesMod.adjustFadeDelay(-25);
            else if(setting==18)KeystrokesMod.adjustFadeDelay(25);else if(setting==19)KeystrokesMod.adjustBoxSize(-1);
            else if(setting==20)KeystrokesMod.adjustBoxSize(1);else if(setting==21)KeystrokesMod.adjustBorderThickness(-0.5F);
            else if(setting==22)KeystrokesMod.adjustBorderThickness(0.5F);else if(setting==23){settingsSubpage="keystrokes-colors";initGui();}
        } else if ("world-edit-rogue".equals(id) && setting == 50) {
            WorldEditCheatSettings.setCheatsEnabled(!WorldEditCheatSettings.areCheatsEnabled());
        } else if ("faction-nametags".equals(id) && setting >= 1 && setting <= 5) {
            int lineIndex = setting - 1;
            AlphaClientConfig.setApolloNametagLineEnabled(lineIndex,
                    !AlphaClientConfig.isApolloNametagLineEnabled(lineIndex));
        } else if ("name-viewer".equals(id) && setting == 1) {
            AlphaClientConfig.setApolloNametagsEnabled(!AlphaClientConfig.isApolloNametagsEnabled());
        }
    }

    private void drawWrappedTextLimited(String text, int x, int y, int maxWidth, int color, int maxLines) {
        if (text == null || text.isEmpty() || maxLines <= 0) return;
        StringBuilder line = new StringBuilder();
        int lines = 0;
        for (String word : text.split(" ")) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (fontRendererObj.getStringWidth(candidate) > maxWidth && line.length() > 0) {
                if (lines >= maxLines - 1) {
                    String last = line.toString();
                    while (last.length() > 3 && fontRendererObj.getStringWidth(last + "...") > maxWidth) last = last.substring(0, last.length() - 1);
                    drawString(fontRendererObj, last + "...", x, y, color);
                    return;
                }
                drawString(fontRendererObj, line.toString(), x, y, color);
                y += 10;
                lines++;
                line = new StringBuilder(word);
            } else line = new StringBuilder(candidate);
        }
        if (line.length() > 0 && lines < maxLines) {
            String last = line.toString();
            if (fontRendererObj.getStringWidth(last) > maxWidth) {
                while (last.length() > 3 && fontRendererObj.getStringWidth(last + "...") > maxWidth) last = last.substring(0, last.length() - 1);
                last += "...";
            }
            drawString(fontRendererObj, last, x, y, color);
        }
    }
    private void drawWrappedText(String text, int x, int y, int maxWidth, int color) {
        if (text == null || text.isEmpty()) return;
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (fontRendererObj.getStringWidth(candidate) > maxWidth && line.length() > 0) {
                drawString(fontRendererObj, line.toString(), x, y, color);
                y += 11;
                line = new StringBuilder(word);
            } else line = new StringBuilder(candidate);
        }
        if (line.length() > 0) drawString(fontRendererObj, line.toString(), x, y, color);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == EXIT) { mc.displayGuiScreen(parent); return; }
        if (button.id == FOLDER_BACK) {
            selectedFolderItemId = "";
            selectedModuleId = "";
            settingsSubpage = "";
            openFolderId = "";
            scrollOffset = 0;
            rebuildAfterMouseClick = true;
            return;
        }
        if (button.id == FOLDER_FEATURE_BACK) {
            // Return to the current folder, not to General or the module browser.
            selectedFolderItemId = "";
            historyScrollOffset = 0;
            selectedModuleId = "";
            settingsSubpage = "";
            rebuildAfterMouseClick = true;
            return;
        }
        if (button.id == FOLDER_FEATURE_TOGGLE) {
            FolderItem item = getSelectedFolderItem();
            if (item != null) item.toggle();
            rebuildAfterMouseClick = true;
            return;
        }
        if (button.id == FOLDER_AUTORECONNECT_DELAY_DOWN
                || button.id == FOLDER_AUTORECONNECT_DELAY_UP) {
            double delta = button.id == FOLDER_AUTORECONNECT_DELAY_DOWN ? -0.5D : 0.5D;
            com.alpharip.staffmod.quality.AutoReconnectMod.setDelaySeconds(
                    com.alpharip.staffmod.quality.AutoReconnectMod.getDelaySeconds() + delta);
            initGui();
            return;
        }
        if (button.id == FOLDER_AUTOGG_DELAY_DOWN || button.id == FOLDER_AUTOGG_DELAY_UP) {
            double delta = button.id == FOLDER_AUTOGG_DELAY_DOWN ? -0.5D : 0.5D;
            com.alpharip.staffmod.quality.AutoGGMod.setDelaySeconds(
                    com.alpharip.staffmod.quality.AutoGGMod.getDelaySeconds() + delta);
            initGui();
            return;
        }
        if (button.id == FOLDER_AFK_DISPLAY) {
            com.alpharip.staffmod.hud.AfkTimerHud.cycleDisplayMode();
            initGui();
            return;
        }
        if (button.id == FOLDER_AFK_BACKGROUND) {
            com.alpharip.staffmod.hud.AfkTimerHud.setShowBackground(
                    !com.alpharip.staffmod.hud.AfkTimerHud.isShowBackground());
            initGui();
            return;
        }
        if (button.id == FOLDER_AFK_COLOR) {
            com.alpharip.staffmod.hud.AfkTimerHud.cycleColor();
            initGui();
            return;
        }
        if (button.id == FOLDER_SESSION_BACKGROUND) {
            com.alpharip.staffmod.hud.SessionTimerHud.setShowBackground(
                    !com.alpharip.staffmod.hud.SessionTimerHud.isShowBackground());
            initGui();
            return;
        }
        if (button.id == FOLDER_SESSION_COLOR) {
            com.alpharip.staffmod.hud.SessionTimerHud.cycleColor();
            initGui();
            return;
        }
        if (button.id == FOLDER_PLAYTIME_FORMAT) {
            cyclePlaytimeFormat();
            initGui();
            return;
        }
        if (button.id == FOLDER_PLAYTIME_BACKGROUND) {
            com.alpharip.staffmod.hud.PlaytimeTrackerHud.setShowBackground(
                    !com.alpharip.staffmod.hud.PlaytimeTrackerHud.isShowBackground());
            initGui();
            return;
        }
        if (button.id == FOLDER_PLAYTIME_COLOR) {
            com.alpharip.staffmod.hud.PlaytimeTrackerHud.cycleColor();
            initGui();
            return;
        }
        if (button.id == FOLDER_BLOCK_PREVIEW_COLLISION) {
            com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.setShowCollision(
                    !com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.isShowCollision());
            initGui();
            return;
        }
        if (button.id == FOLDER_BLOCK_PREVIEW_OPACITY_DOWN || button.id == FOLDER_BLOCK_PREVIEW_OPACITY_UP) {
            float delta = button.id == FOLDER_BLOCK_PREVIEW_OPACITY_DOWN ? -0.1F : 0.1F;
            com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.setOpacity(
                    com.alpharip.staffmod.BlockPlacementPreview.BlockPlacementPreviewSettings.getOpacity() + delta);
            initGui();
            return;
        }
        if (button.id == FOLDER_INVENTORY_SEARCH_MODE) {
            com.alpharip.staffmod.inventorysearch.InventorySearchSettings.setMode(
                    com.alpharip.staffmod.inventorysearch.InventorySearchSettings.getMode().next());
            initGui();
            return;
        }
        if (button.id == FOLDER_HISTORY_CLEAR) {
            FolderItem item = getSelectedFolderItem();
            if (item != null && "server-history".equals(item.id)) {
                com.alpharip.staffmod.serverhistory.ServerHistoryManager.clearHistory();
            } else if (item != null && "fight-history".equals(item.id)) {
                com.alpharip.staffmod.fighthistory.FightHistoryManager.clearHistory();
            }
            historyScrollOffset = 0;
            initGui();
            return;
        }
        if (button.id >= FOLDER_HISTORY_JOIN_BASE
                && button.id < FOLDER_HISTORY_JOIN_BASE + 10
                && "server-history".equals(selectedFolderItemId)) {
            int row = button.id - FOLDER_HISTORY_JOIN_BASE;
            List<com.alpharip.staffmod.serverhistory.ServerHistoryManager.Entry> entries =
                    com.alpharip.staffmod.serverhistory.ServerHistoryManager.getEntries();
            int index = historyScrollOffset + row;
            if (index >= 0 && index < entries.size()) {
                com.alpharip.staffmod.serverhistory.ServerHistoryManager.Entry entry = entries.get(index);
                net.minecraft.client.multiplayer.ServerData server =
                        new net.minecraft.client.multiplayer.ServerData(entry.getName(), entry.getAddress(), false);
                mc.displayGuiScreen(new net.minecraft.client.multiplayer.GuiConnecting(this, mc, server));
            }
            return;
        }
        if (button.id >= FOLDER_ITEM_BASE && button.id < FOLDER_ITEM_BASE + 100) {
            List<FolderItem> items=getFolderItems(); int index=button.id-FOLDER_ITEM_BASE;
            if(index>=0&&index<items.size()){                FolderItem item = items.get(index);
                if (button instanceof FolderItemTileButton
                        && ((FolderItemTileButton) button).wasSwitchClicked()) {
                    item.toggle();
                } else if ("private-vaults".equals(item.id)) {
                    if (hasActiveSingleplayerWorld()) {
                        mc.displayGuiScreen(new AlphaPrivateVaultsGui(this));
                    }
                    return;
                } else {
                    selectedFolderItemId=item.id;
                    historyScrollOffset = 0;
                    searchFocused=false;
                    if(searchField!=null)searchField.setFocused(false);
                }
                rebuildAfterMouseClick = true;
            }
            return;
        }
        if (button.id == POTION_MANAGER_BACK) { settingsSubpage = ""; initGui(); return; }
        if (button.id == POTION_PAGE_PREV) { potionEffectPage = Math.max(0, potionEffectPage - 1); potionEffectIndex = potionEffectPage * POTION_PAGE_SIZE; initGui(); return; }
        if (button.id == POTION_PAGE_NEXT) { potionEffectPage = Math.min(Math.max(0, (potionEffectIds.size() - 1) / POTION_PAGE_SIZE), potionEffectPage + 1); potionEffectIndex = potionEffectPage * POTION_PAGE_SIZE; initGui(); return; }
        if (button.id >= POTION_LIST_BASE && button.id < POTION_LIST_BASE + POTION_PAGE_SIZE) { int selected = potionEffectPage * POTION_PAGE_SIZE + button.id - POTION_LIST_BASE; if (selected < potionEffectIds.size()) potionEffectIndex = selected; initGui(); return; }
        if (button.id == POTION_TOGGLE) { PotionHudInfoEffectSetting setting = getSelectedPotionEffect(); if (setting != null) setting.setEnabled(!setting.isEnabled()); initGui(); return; }
        if (button.id == POTION_EDIT) { potionEffectNameField = null; settingsSubpage = "potion-effect-edit"; initGui(); return; }
        if (button.id == POTION_IMPORT) { refreshPotionImportSources(); settingsSubpage = "potion-effect-import"; initGui(); return; }
        if (button.id == POTION_EDITOR_BACK) { if (potionEffectNameField != null) { PotionHudInfoEffectSetting setting = getSelectedPotionEffect(); if (setting != null) setting.setCustomName(potionEffectNameField.getText()); } potionEffectNameField = null; settingsSubpage = "potion-effects"; initGui(); return; }
        if (button.id == POTION_EDITOR_SAVE) { if (potionEffectNameField != null) { PotionHudInfoEffectSetting setting = getSelectedPotionEffect(); if (setting != null) setting.setCustomName(potionEffectNameField.getText()); } initGui(); return; }
        if (button.id >= POTION_NAME_R_DOWN && button.id <= POTION_SPEED_UP) { handlePotionEditorAction(button.id); initGui(); return; }
        if (button.id == POTION_IMPORT_PREV) { potionImportSourceIndex = Math.max(0, potionImportSourceIndex - 1); initGui(); return; }
        if (button.id == POTION_IMPORT_NEXT) { potionImportSourceIndex = Math.min(potionImportSourceIds.size() - 1, potionImportSourceIndex + 1); initGui(); return; }
        if (button.id == POTION_IMPORT_COPY) { int targetId = getSelectedPotionEffectId(), sourceId = getPotionImportSourceId(); if (targetId >= 0 && sourceId >= 0) { PotionHudInfoEffectSetting target = PotionHudInfoModule.getInstance().getEffect(targetId); PotionHudInfoEffectSetting source = PotionHudInfoModule.getInstance().getEffect(sourceId); if (target != null && source != null) target.copyFrom(source); } settingsSubpage = "potion-effects"; initGui(); return; }
        if (button.id == POTION_IMPORT_BACK) { settingsSubpage = "potion-effects"; initGui(); return; }
        if (button.id == LEGACY_OPEN && "legacy-pvp".equals(selectedModuleId) && settingsSubpage.isEmpty()) {
            LegacyPvpSettings.load();
            legacySelectedFeatureId = "";
            settingsSubpage = "legacy-list";
            initGui();
            return;
        }
        if (button.id == LEGACY_DETAIL_BACK && "legacy-detail".equals(settingsSubpage)) { settingsSubpage = "legacy-list"; initGui(); return; }
        if (button.id == LEGACY_TOGGLE && "legacy-detail".equals(settingsSubpage)) { toggleLegacyFeature(legacySelectedFeatureId); initGui(); return; }
        if ("legacy-list".equals(settingsSubpage) && button.id >= LEGACY_FEATURE_BASE && button.id < LEGACY_FEATURE_BASE + LegacyPvpFeatureCatalog.getAll().length) {
            int featureIndex = button.id - LEGACY_FEATURE_BASE;
            LegacyPvpFeatureCatalog.Feature[] features = LegacyPvpFeatureCatalog.getAll();
            if (featureIndex >= 0 && featureIndex < features.length) { legacySelectedFeatureId = features[featureIndex].id; settingsSubpage = "legacy-detail"; initGui(); }
            return;
        }
        if (button.id == COLOR_BACK) { Keyboard.enableRepeatEvents(false); settingsSubpage = ""; keystrokesColorFields = new GuiTextField[5]; initGui(); return; }
        if (button.id == COLOR_SAVE) {
            int[] parsed = new int[keystrokesColorFields.length];
            try {
                for (int i = 0; i < keystrokesColorFields.length; i++) {
                    String value = keystrokesColorFields[i].getText().trim();
                    if (value.startsWith("#")) value = value.substring(1);
                    if (value.length() == 6) value = "FF" + value;
                    if (value.length() != 8 || !value.matches("[0-9A-Fa-f]{8}")) return;
                    parsed[i] = (int) Long.parseLong(value, 16);
                }
            } catch (NumberFormatException invalidColor) { return; }
            String[] keys = {"background", "pressedBackground", "text", "pressedText", "border"};
            for (int i = 0; i < keys.length; i++) KeystrokesMod.setColor(keys[i], parsed[i]);
            Keyboard.enableRepeatEvents(false); settingsSubpage = ""; keystrokesColorFields = new GuiTextField[5]; initGui(); return;
        }
        if (button.id == SETTINGS_PREVIOUS) {
            List<AlphaModule> modules = getFilteredModules();
            int currentIndex = -1;
            for (int i = 0; i < modules.size(); i++) {
                if (modules.get(i).getId().equals(selectedModuleId)) { currentIndex = i; break; }
            }
            if (currentIndex > 0) {
                selectedModuleId = modules.get(currentIndex - 1).getId();
                settingsSubpage = "";
                potionEffectNameField = null;
                Keyboard.enableRepeatEvents(false);
                initGui();
            }
            return;
        }
        if (button.id == SETTINGS_BACK) {
            settingsSubpage = "";
            selectedModuleId = "";
            potionEffectNameField = null;
            Keyboard.enableRepeatEvents(false);
            initGui();
            return;
        }
        if (button.id >= SETTINGS_BASE && button.id < SETTINGS_BASE + 60) {
            handleModuleSetting(button.id - SETTINGS_BASE);
            initGui();
            return;
        }
        if (button.id == ALPHA_LEVEL) { mc.displayGuiScreen(new AlphaLevelOverviewGui(this)); return; }
        if (button.id == ACCOUNT) { mc.displayGuiScreen(new CommunityLoginGui(this)); return; }
        if (button.id == WAYPOINTS) {
            mc.displayGuiScreen(new WaypointsGui(this));
            return;
        }
        if (button.id == HUD_EDITOR) {
            mc.displayGuiScreen(new HudEditorGui(this));
            return;
        }
        if (button.id == PROFILE_CREATE) {
            mc.displayGuiScreen(new ProfileNameGui(this, false, ""));
            return;
        }
        if (button.id == PROFILE_EDIT) {
            mc.displayGuiScreen(new ProfileNameGui(this, true, ModuleProfileManager.getSelectedProfileName()));
            return;
        }
        if (button.id == PROFILE_DELETE) {
            ModuleProfileManager.deleteSelectedProfile();
            initGui();
            return;
        }
        if (button.id >= PROFILE_SELECT_BASE && button.id < PROFILE_SELECT_BASE + 30) {
            List<ModuleProfileManager.BhopProfile> profiles = ModuleProfileManager.getProfiles();
            int index = profileScrollOffset + button.id - PROFILE_SELECT_BASE;
            if (index >= 0 && index < profiles.size()) {
                ModuleProfileManager.selectProfile(profiles.get(index).getProfileName());
            }
            initGui();
            return;
        }
        if (button.id == STAFF_MODS) {
            if (PermissionService.hasStaffModsAccess()) {
                mc.displayGuiScreen(new StaffModsMenuGui(this));
            }
            return;
        }
        if (button.id >= DONATOR_SUBFOLDER_BASE && button.id < DONATOR_SUBFOLDER_BASE + 5) {
            AlphaModule.Category[] donorCategories = {
                AlphaModule.Category.SCOUT, AlphaModule.Category.ROGUE, AlphaModule.Category.ELITE,
                AlphaModule.Category.ALPHA, AlphaModule.Category.ALPHA_PLUS
            };
            AlphaModule.Category targetCategory = donorCategories[button.id - DONATOR_SUBFOLDER_BASE];
            if (!hasDonatorFolderAccess(targetCategory)) {
                selectedCategory = AlphaModule.Category.DONATOR;
                selectedModuleId = "";
                scrollOffset = 0;
                initGui();
                return;
            }
            if (targetCategory == AlphaModule.Category.SCOUT
                    || targetCategory == AlphaModule.Category.ROGUE) {
                // Open Scout and Rogue as separate folder screens so selecting a
                // rank folder cannot carry the Donator screen's click handling
                // forward into a module tile underneath the same click position.
                mc.displayGuiScreen(new AlphaModMenu(this, targetCategory));
                return;
            }
            selectedCategory = targetCategory;
            selectedModuleId = "";
            scrollOffset = 0;
            initGui();
            return;
        }
        if (button.id >= CATEGORY_BASE
                && button.id < CATEGORY_BASE + AlphaModule.Category.values().length) {
            AlphaModule.Category category = AlphaModule.Category.values()[button.id - CATEGORY_BASE];
            boolean categoryAccess = category == AlphaModule.Category.DONATOR
                    ? hasAnyUnlockedDonatorFolder()
                    : PermissionService.hasAccess(category.getRequiredRank())
                    || (category == AlphaModule.Category.FOUNDER
                    && SupabaseCommunityService.isSignedInFounder());
            // Match the sidebar visibility rule: an unlocked module grants access to its category.
            if (!categoryAccess) {
                for (AlphaModule module : AlphaModuleRegistry.getForCategory(category)) {
                    if (!"staffmods".equals(module.getId()) && module.isUnlocked()) {
                        categoryAccess = true;
                        break;
                    }
                }
            }
            if (categoryAccess) {
                selectedCategory = category;
                selectedModuleId = "";
                openFolderId = "";
                selectedFolderItemId = "";
                scrollOffset = 0;
            }
} else if (button.id >= MODULE_BASE) {
            // Resolve the click against the module instance bound when the tile was rendered.
            // Rebuilding the filtered list here can shift indices and route a click to another module.
            AlphaModule clickedModule = moduleButtons.get(button.id);
            if (clickedModule != null) {
                // Re-check access at the action boundary, not only when drawing the list.
                if (!clickedModule.isUnlocked()) {
                    selectedModuleId = "";
                    initGui();
                    return;
                }
                if ("pixelgarden".equals(clickedModule.getId())) {
                    if (PermissionService.hasCommandPermission("menu.pixelgarden", false)) {
                        mc.displayGuiScreen(new PixelGardenGUI(this));
                    }
                    return;
                }
                if ("singleplayer".equals(clickedModule.getId())
                        || "misc".equals(clickedModule.getId())
                        || "quality".equals(clickedModule.getId())) {
                    if ("singleplayer".equals(clickedModule.getId()) && !hasActiveSingleplayerWorld()) return;
                    searchFocused = false;
                    if (searchField != null) searchField.setFocused(false);
                    openFolderId = clickedModule.getId();
                    selectedFolderItemId = "";
                    selectedModuleId = "";
                    settingsSubpage = "";
                    searchText = "";
                    if (searchField != null) searchField.setText("");
                    scrollOffset = 0;
                    rebuildAfterMouseClick = true;
                    return;
                }
                if ("staffmods".equals(clickedModule.getId())) {
                    if (PermissionService.hasStaffModsAccess()) {
                        mc.displayGuiScreen(new StaffModsMenuGui(this));
                    }
                    return;
                }
                if (button instanceof ModuleTileButton && ((ModuleTileButton) button).wasSwitchClicked()) {
                    if (clickedModule.isImplemented() && clickedModule.isUnlocked()) {
                        clickedModule.setEnabled(!clickedModule.isEnabled());
                    }
                } else {
                    selectedCategory = clickedModule.getCategory();
                    selectedModuleId = clickedModule.getId();
                    // Module settings now open in the right-hand panel of this menu.
                    initGui();
                    return;
                }
            }
        }
        initGui();
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if ("potion-effect-edit".equals(settingsSubpage)) {
            if (keyCode == Keyboard.KEY_ESCAPE) { potionEffectNameField = null; settingsSubpage = "potion-effects"; initGui(); return; }
            if (potionEffectNameField != null) { potionEffectNameField.textboxKeyTyped(typedChar, keyCode); return; }
        }
        if ("potion-effects".equals(settingsSubpage) || "potion-effect-import".equals(settingsSubpage)
                || "legacy-list".equals(settingsSubpage) || "legacy-detail".equals(settingsSubpage)) {
            if (keyCode == Keyboard.KEY_ESCAPE) {
                if ("legacy-detail".equals(settingsSubpage)) settingsSubpage = "legacy-list";
                else if ("potion-effect-edit".equals(settingsSubpage) || "potion-effect-import".equals(settingsSubpage)) settingsSubpage = "potion-effects";
                else settingsSubpage = "";
                initGui(); return;
            }
        }
        if ("keystrokes-colors".equals(settingsSubpage)) {
            if (keyCode == Keyboard.KEY_ESCAPE) { Keyboard.enableRepeatEvents(false); settingsSubpage = ""; keystrokesColorFields = new GuiTextField[5]; initGui(); return; }
            for (GuiTextField field : keystrokesColorFields) {
                if (field != null && field.isFocused()) { field.textboxKeyTyped(typedChar, keyCode); return; }
            }
            return;
        }
        if (searchField != null && searchField.isFocused()) {
            if (keyCode == Keyboard.KEY_ESCAPE) {
                searchFocused = false;
                searchField.setFocused(false);
            } else {
                searchField.textboxKeyTyped(typedChar, keyCode);
                searchText = searchField.getText();
                searchFocused = true;
                if (!searchText.trim().isEmpty()) {
                    openFolderId = "";
                    selectedFolderItemId = "";
                    selectedModuleId = "";
                }
                scrollOffset = 0;
                initGui();
            }
            return;
        }
        if (keyCode == Keyboard.KEY_ESCAPE && isFolderFeatureSettingsOpen()) {
            selectedFolderItemId = "";
            selectedModuleId = "";
            settingsSubpage = "";
            initGui();
            return;
        }
        if (keyCode == Keyboard.KEY_ESCAPE && isFolderOpen()) {
            openFolderId = "";
            selectedFolderItemId = "";
            initGui();
            return;
        }
        if (keyCode == Keyboard.KEY_ESCAPE && isModuleSettingsOpen()) {
            selectedModuleId = "";
            initGui();
            return;
        }
        if (keyCode == Keyboard.KEY_SLASH) {
            searchFocused = true;
            searchField.setFocused(true);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (rebuildAfterMouseClick) {
            rebuildAfterMouseClick = false;
            initGui();
            return;
        }
        if (searchField != null) {
            searchField.mouseClicked(mouseX, mouseY, mouseButton);
            searchFocused = searchField.isFocused();
        }
        if ("keystrokes-colors".equals(settingsSubpage)) {
            for (GuiTextField field : keystrokesColorFields) if (field != null) field.mouseClicked(mouseX, mouseY, mouseButton);
        }
        if ("potion-effect-edit".equals(settingsSubpage) && potionEffectNameField != null) potionEffectNameField.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void handleMouseInput() throws IOException {
        // Read the accumulated wheel delta before GuiScreen consumes queued events.
        // getEventDWheel() is only valid while Mouse.next() is advancing the event queue;
        // reading it here can return zero/stale data, preventing the list from scrolling.
        int wheel = org.lwjgl.input.Mouse.getDWheel();
        super.handleMouseInput();
        if (wheel != 0) {
            int mouseX = org.lwjgl.input.Mouse.getEventX() * width / mc.displayWidth;
            int mouseY = height - org.lwjgl.input.Mouse.getEventY() * height / mc.displayHeight - 1;
            if (mouseX >= panelLeft && mouseX <= panelLeft + sidebarWidth
                    && mouseY >= panelTop + 65 && mouseY <= panelTop + panelHeight - 40) {
                int sidebarCount = 0;
                for (AlphaModule.Category category : AlphaModule.Category.values()) {
                    if (isStaffRankCategory(category)
                            || isDonatorRankCategory(category)) continue;
                    boolean allowed = category == AlphaModule.Category.DONATOR
                            ? hasAnyUnlockedDonatorFolder()
                            : PermissionService.hasAccess(category.getRequiredRank());
                    if (!allowed) allowed = hasUnlockedModuleInCategory(category);
                    if (allowed) sidebarCount++;
                }
                if (PermissionService.hasStaffModsAccess()) sidebarCount++;
                int slots = Math.max(1, (panelTop + panelHeight - 43 - (panelTop + 68)) / 23);
                int maxCategoryOffset = Math.max(0, sidebarCount - slots);
                categoryScrollOffset = Math.max(0, Math.min(maxCategoryOffset,
                        categoryScrollOffset + (wheel < 0 ? 1 : -1)));
                initGui();
                return;
            }
            // Scroll the profile list only when the mouse is over the right-hand
            // profile/settings panel. Otherwise the wheel must scroll module tiles.
            if (mouseX >= settingsLeft && mouseX <= panelLeft + panelWidth - 8
                    && mouseY >= panelTop + 62 && mouseY <= panelTop + panelHeight - 42
                    && !isModuleSettingsOpen() && !isFolderFeatureSettingsOpen()) {
                List<ModuleProfileManager.BhopProfile> profiles = ModuleProfileManager.getProfiles();
                int profileTop = panelTop + 86;
                int actionY = panelTop + panelHeight - 48;
                int visibleProfiles = Math.max(1, (actionY - 8 - profileTop) / 21);
                int maxProfileOffset = Math.max(0, profiles.size() - visibleProfiles);
                profileScrollOffset = Math.max(0, Math.min(maxProfileOffset,
                        profileScrollOffset + (wheel < 0 ? 1 : -1)));
                initGui();
                return;
            }
            // Ignore wheel events outside the module grid; inside it, scroll the
            // complete filtered module list so lower entries such as CPS remain reachable.
            if (isFolderFeatureSettingsOpen()
                    && mouseX >= contentLeft && mouseX <= contentRight
                    && mouseY >= panelTop + 160 && mouseY <= panelTop + panelHeight - 20
                    && ("server-history".equals(selectedFolderItemId)
                    || "fight-history".equals(selectedFolderItemId))) {
                int count = "server-history".equals(selectedFolderItemId)
                        ? com.alpharip.staffmod.serverhistory.ServerHistoryManager.getEntries().size()
                        : com.alpharip.staffmod.fighthistory.FightHistoryManager.getEntries().size();
                int visible = getFolderHistoryVisibleRows(selectedFolderItemId);
                historyScrollOffset = Math.max(0, Math.min(Math.max(0, count - visible),
                        historyScrollOffset + (wheel < 0 ? 1 : -1)));
                initGui();
                return;
            }
            if (mouseX < contentLeft || mouseX > contentRight
                    || mouseY < contentTop || mouseY > contentBottom) return;
            if (isFolderOpen() && !isFolderFeatureSettingsOpen()) {
                int maxOffset = Math.max(0, getFolderItems().size() - visibleRows() * 2);
                scrollOffset = Math.max(0, Math.min(maxOffset, scrollOffset + (wheel < 0 ? 2 : -2)));
                initGui();
                return;
            }
            List<AlphaModule> modules = getFilteredModules();
            int maxOffset = Math.max(0, modules.size() - moduleVisibleRows() * 2);
            scrollOffset = Math.max(0, Math.min(maxOffset, scrollOffset + (wheel < 0 ? 2 : -2)));
            initGui();
        }
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }

    /** Compact horizontal toggle used only by the Factions Nametags settings. */
    private static final class ApolloLineToggle extends GuiButton {
        private final String label;
        private final boolean active;

        private ApolloLineToggle(int id, int x, int y, int width, int height,
                                 String label, boolean active) {
            super(id, x, y, width, height, "");
            this.label = label;
            this.active = active;
        }

        @Override
        public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
            if (!visible || minecraft == null || minecraft.fontRendererObj == null) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;

            int labelColor = hovered ? 0xFFFFD866 : 0xFFE6E8ED;
            minecraft.fontRendererObj.drawString(label, xPosition + 7,
                    yPosition + (height - 8) / 2, labelColor);

            int trackX = xPosition + width - 32;
            int trackY = yPosition + (height - 12) / 2;
            int trackColor = active ? 0xFFD6A83E : 0xFF343A45;
            AlphaMenuRender.roundedRect(trackX, trackY, trackX + 25, trackY + 12, 6.0F, trackColor);
            AlphaMenuRender.roundedOutline(trackX, trackY, trackX + 25, trackY + 12,
                    6.0F, active ? 0xFFFFD866 : 0x66515A68);

            int knobX = active ? trackX + 14 : trackX + 3;
            AlphaMenuRender.roundedRect(knobX, trackY + 2, knobX + 8, trackY + 10,
                    4.0F, 0xFFF4F5F7);
        }
    }

}