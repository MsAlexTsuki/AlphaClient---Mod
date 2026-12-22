// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.Cosmetics.System.CosmeticAccountService;
import com.alpharip.staffmod.Cosmetics.System.CosmeticDefinition;
import com.alpharip.staffmod.Cosmetics.System.CosmeticPlayerData;
import com.alpharip.staffmod.Cosmetics.System.CosmeticRegistry;
import com.alpharip.staffmod.Cosmetics.System.CosmeticType;
import com.alpharip.staffmod.Cosmetics.System.EmoteWheelConfig;
import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import com.alpharip.staffmod.Cosmetics.System.CosmeticsRuntime;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** Existing Alpha Cosmetics screen: category list, owned status and equipment controls. */
public final class CosmeticsMenuGui extends AlphaGuiScreen {
    private static final int BACK = 1;
    private static final int CATEGORY_BASE = 20;
    private static final int SUBCATEGORY_BASE = 40;
    private static final int ITEM_BASE = 100;
    private static final int EQUIP = 200;
    private static final int UNEQUIP = 201;
    private static final int WHEEL_TOGGLE = 202;
    private static final ResourceLocation ALPHA_LOGO =
            new ResourceLocation("alphastaffmod", "textures/gui/alpha_client_logo.png");
    private static final int ACCENT = 0xFFFFD866;

    private final GuiScreen parent;
    private final boolean ownedOnly;
    private final List<CosmeticDefinition> visibleCosmetics = new ArrayList<CosmeticDefinition>();
    private CosmeticRegistry renderedRegistry;
    private volatile boolean ownershipRefreshPending;
    private CosmeticType selectedType;
    private String selectedCosmeticId;
    private volatile CosmeticPlayerData playerData;
    private volatile CosmeticAccountService accountService;
    private volatile String status = "Loading cosmetic ownership...";
    private volatile boolean loading = true;
    private volatile boolean saving;
    private int panelLeft;
    private int panelTop;
    private int panelWidth;
    private int panelHeight;
    private int sidebarWidth;
    private int contentLeft;
    private int contentRight;
    private int previewLeft;
    private int cosmeticScrollRow;
    private EntityOtherPlayerMP previewPlayer;
    private boolean previewDragging;
    private int previewLastMouseX;
    private int previewLastMouseY;
    private float previewDragX;
    private float previewDragY;

    public CosmeticsMenuGui(GuiScreen parent) {
        this(parent, false);
    }

    public CosmeticsMenuGui(GuiScreen parent, boolean ownedOnly) {
        this.parent = parent;
        this.ownedOnly = ownedOnly;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        panelWidth = Math.min(520, Math.max(280, width - 20));
        panelHeight = Math.min(340, Math.max(210, height - 24));
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;
        sidebarWidth = 70;
        contentLeft = panelLeft + sidebarWidth + 10;
        int previewWidth = Math.max(150, Math.min(220, (int) (panelWidth * 0.36F)));
        contentRight = panelLeft + panelWidth - previewWidth - 16;
        previewLeft = contentRight + 8;

        buttonList.add(new AlphaMenuButton(BACK, panelLeft + panelWidth - 23,
                panelTop + 5, 16, 16, "X"));

        int categoryY = panelTop + 68;
        int categoryHeight = panelHeight < 250 ? 16 : 18;
        int categoryGap = 2;
        buttonList.add(new AlphaMenuButton(CATEGORY_BASE, panelLeft + 5, categoryY,
                sidebarWidth - 10, categoryHeight, "ALL", selectedType == null));
        categoryY += categoryHeight + categoryGap;

        CosmeticType[] topLevelTypes = getTopLevelTypes();
        for (int i = 0; i < topLevelTypes.length; i++) {
            CosmeticType type = topLevelTypes[i];
            boolean otherSelected = type == CosmeticType.OTHER
                    && (selectedType == CosmeticType.OTHER || isOtherSubcategory(selectedType));
             buttonList.add(new AlphaMenuButton(CATEGORY_BASE + i + 1,
                    panelLeft + 5, categoryY, sidebarWidth - 10, categoryHeight,
                    getTypeLabel(type), type == selectedType || otherSelected));
            categoryY += categoryHeight + categoryGap;

        }

        refreshVisibleCosmetics();
        if (selectedType == CosmeticType.OTHER) {
            CosmeticType[] subcategories = getOtherSubcategories();
            int tileGap = 8;
            int tileWidth = Math.max(80, (contentRight - contentLeft - 16) / 2);
            int tileHeight = 62;
            int tileTop = panelTop + 48;
            for (int i = 0; i < subcategories.length; i++) {
                int column = i % 2;
                int row = i / 2;
                int tileX = contentLeft + 4 + column * (tileWidth + tileGap);
                int tileY = tileTop + row * (tileHeight + tileGap);
                buttonList.add(new AlphaMenuButton(SUBCATEGORY_BASE + i, tileX, tileY,
                        tileWidth, tileHeight, getTypeLabel(subcategories[i])));
            }
        }
        int listGap = 8;
        int cardWidth = Math.max(80, (contentRight - contentLeft - 16) / 2);
        int rowHeight = 78;
        int rowY = panelTop + 42;
        int visibleRows = getVisibleRowCount();
        int visibleSlots = visibleRows * 2;
        int firstIndex = cosmeticScrollRow * 2;
        for (int slot = 0; slot < visibleSlots && firstIndex + slot < visibleCosmetics.size(); slot++) {
            int column = slot % 2;
            int row = slot / 2;
            int cardX = contentLeft + 4 + column * (cardWidth + listGap);
            int cardY = rowY + row * (rowHeight + listGap);
            CosmeticDefinition definition = visibleCosmetics.get(firstIndex + slot);
            buttonList.add(new AlphaMenuButton(ITEM_BASE + slot, cardX, cardY,
                    cardWidth, rowHeight, "",
                    definition.getId().equals(selectedCosmeticId)));
        }
        int previewButtonWidth = Math.max(70, panelLeft + panelWidth - previewLeft - 28);
        buttonList.add(new AlphaMenuButton(EQUIP, previewLeft + 10, panelTop + panelHeight - 57,
                previewButtonWidth, 22, "EQUIP"));
        buttonList.add(new AlphaMenuButton(UNEQUIP, previewLeft + 10, panelTop + panelHeight - 30,
                previewButtonWidth, 22, "UNEQUIP"));
        buttonList.add(new AlphaMenuButton(WHEEL_TOGGLE, previewLeft + 10,
                panelTop + panelHeight - 43, previewButtonWidth, 22, "ADD TO WHEEL"));

        if (loading && accountService == null) loadAccount();
    }

    private void refreshVisibleCosmetics() {
        visibleCosmetics.clear();
        CosmeticRegistry registry = CosmeticsRuntime.getInstance().getRegistry();
        renderedRegistry = registry;
        if (registry == null) return;
        Collection<CosmeticDefinition> definitions = selectedType == null
                ? registry.getAll() : registry.getByType(selectedType);
        for (CosmeticDefinition definition : definitions) {
            if (!ownedOnly || (playerData != null && playerData.owns(definition.getId()))) {
                visibleCosmetics.add(definition);
            }
        }
        cosmeticScrollRow = Math.min(cosmeticScrollRow, getMaximumScrollRow());
    }

    private int getVisibleRowCount() {
        return Math.max(1, Math.min(3, (panelHeight - 82) / 86));
    }

    private int getMaximumScrollRow() {
        int totalRows = (visibleCosmetics.size() + 1) / 2;
        return Math.max(0, totalRows - getVisibleRowCount());
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel == 0) return;

        int mouseX = Mouse.getEventX() * width / mc.displayWidth;
        int mouseY = height - Mouse.getEventY() * height / mc.displayHeight - 1;
        int right = panelLeft + panelWidth;
        int bottom = panelTop + panelHeight;
        boolean overGrid = mouseX >= contentLeft && mouseX <= contentRight
                && mouseY >= panelTop + 29 && mouseY <= bottom - 28;
        if (!overGrid) return;

        int previousRow = cosmeticScrollRow;
        cosmeticScrollRow += wheel > 0 ? -1 : 1;
        cosmeticScrollRow = Math.max(0, Math.min(cosmeticScrollRow, getMaximumScrollRow()));
        if (cosmeticScrollRow != previousRow) initGui();
    }

    private static CosmeticType[] getTopLevelTypes() {
        return new CosmeticType[] {
                CosmeticType.CAPE,
                CosmeticType.WINGS,
                CosmeticType.HAT,
                CosmeticType.EMOTE,
                CosmeticType.ALPHA,
                CosmeticType.PARTNER,
                CosmeticType.STAFF,
                CosmeticType.OTHER
        };
    }

     private static CosmeticType[] getOtherSubcategories() {
        return new CosmeticType[] {
                CosmeticType.PARTICLE,
                CosmeticType.AURA,
                CosmeticType.TRAIL,
                CosmeticType.NAMETAG,
                CosmeticType.CHAT_BADGE,
                CosmeticType.UI
        };
    }

     private static boolean isOtherSubcategory(CosmeticType type) {
        if (type == null) return false;
        for (CosmeticType subcategory : getOtherSubcategories()) {
            if (subcategory == type) return true;
        }
        return false;
    }

    private static String getTypeLabel(CosmeticType type) {
        switch (type) {
            case CAPE: return "CAPES";
            case WINGS: return "WINGS";
            case HAT: return "HATS";
            case PARTICLE: return "PARTICLES";
            case AURA: return "AURAS";
            case TRAIL: return "TRAILS";
            case EMOTE: return "EMOTES";
            case NAMETAG: return "NAMETAGS";
            case CHAT_BADGE: return "CHAT BADGES";
            case UI: return "UI";
            case ALPHA: return "ALPHA";
            case PARTNER: return "PARTNER";
            case STAFF: return "STAFF";
            case OTHER: return "OTHER";
            default: return type.name();
        }
    }

    private static String truncate(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) return value == null ? "" : value;
        return value.substring(0, Math.max(0, maxLength - 3)) + "...";
    }

    private void loadAccount() {
        final String accountId = SupabaseCommunityService.getSignedInUserId();
        if (accountId == null || accountId.trim().isEmpty()) {
            loading = false;
            status = "Sign in to your Alpha Account to check ownership and equip cosmetics.";
            return;
        }
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    CosmeticAccountService service =
                            new CosmeticAccountService(CosmeticsRuntime.getInstance().getRegistry());
                    CosmeticPlayerData loaded = service.load();
                    if (!accountId.equals(SupabaseCommunityService.getSignedInUserId())) return;
                    accountService = service;
                    playerData = loaded;
                    CosmeticsRuntime.getInstance().setPlayerData(loaded, accountId);
                    status = "Select a cosmetic to view its ownership and equipment status.";
                } catch (Exception exception) {
                    status = "Ownership unavailable: " + safeMessage(exception);
                } finally {
                    loading = false;
                    ownershipRefreshPending = true;
                }
            }
        }, "AlphaClient-Cosmetics-Ownership");
        worker.setDaemon(true);
        worker.start();
    }

    private void updateEquipment(final boolean equip) {
        final CosmeticAccountService service = accountService;
        final CosmeticPlayerData data = playerData;
        final CosmeticDefinition selected = getSelectedDefinition();
        if (saving || service == null || data == null) return;
        if (equip && selected == null) {
            status = "Select a cosmetic first.";
            return;
        }
        if (equip && !data.owns(selected.getId())) {
            status = "This cosmetic is not owned by the active Alpha Account.";
            return;
        }
        saving = true;
        status = equip ? "Equipping cosmetic..." : "Unequipping cosmetic...";
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String accountId = service.getAccountId();
                    if (equip) service.equip(data, selected.getId());
                    else {
                        CosmeticType type = getUnequipType();
                        if (type == null) {
                            status = "Select a cosmetic before unequipping it.";
                            return;
                        }
                        service.unequip(data, type);
                    }
                    CosmeticsRuntime.getInstance().setPlayerData(data, accountId);
                    status = equip ? "Equipped " + selected.getDisplayName() + "." : "Cosmetic unequipped.";
                } catch (Exception exception) {
                    status = "Could not update cosmetic: " + safeMessage(exception);
                } finally {
                    saving = false;
                }
            }
        }, "AlphaClient-Cosmetics-Equipment");
        worker.setDaemon(true);
        worker.start();
    }

    private CosmeticDefinition getSelectedDefinition() {
        if (selectedCosmeticId == null) return null;
        for (CosmeticDefinition definition : visibleCosmetics) {
            if (selectedCosmeticId.equals(definition.getId())) return definition;
        }
        return null;
    }

    /**
     * Secondary categories such as ALPHA do not represent equipment slots.
     * Resolve the real slot from the selected cosmetic instead of treating
     * the secondary category as a wearable type.
     */
    private CosmeticType getUnequipType() {
        CosmeticDefinition selected = getSelectedDefinition();
        if (selected != null) return selected.getType();
        if (selectedType == null) return CosmeticType.CAPE;
        if (selectedType == CosmeticType.ALPHA) return null;
        return selectedType;
    }

    private static String safeMessage(Exception exception) {
        String message = exception.getMessage();
        return message == null || message.trim().isEmpty()
                ? exception.getClass().getSimpleName() : message;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == BACK) {
            mc.displayGuiScreen(parent);
            return;
        }
        if (button.id == EQUIP) {
            updateEquipment(true);
            return;
        }
        if (button.id == UNEQUIP) {
            updateEquipment(false);
            return;
        }
        if (button.id == WHEEL_TOGGLE) {
            CosmeticDefinition selected = getSelectedDefinition();
            boolean ownedEmote = selected != null && playerData != null
                    && playerData.owns(selected.getId());
            boolean builtInEmote = selected != null
                    && selected.getType() == CosmeticType.EMOTE
                    && EmoteController.isBuiltInEmote(selected.getId());
            if (selected == null || selected.getType() != CosmeticType.EMOTE
                    || (!ownedEmote && !builtInEmote)) {
                status = "Select an owned or built-in emote first.";
                return;
            }
            if (EmoteWheelConfig.contains(selected.getId())) {
                EmoteWheelConfig.remove(selected.getId());
                status = selected.getDisplayName() + " removed from the Emote Wheel.";
            } else {
                EmoteWheelConfig.add(selected.getId());
                status = selected.getDisplayName() + " added to the Emote Wheel.";
            }
            initGui();
            return;
        }
        if (button.id == CATEGORY_BASE) {
            selectedType = null;
            selectedCosmeticId = null;
            initGui();
            return;
        }
        CosmeticType[] topLevelTypes = getTopLevelTypes();
        if (button.id > CATEGORY_BASE && button.id <= CATEGORY_BASE + topLevelTypes.length) {
            CosmeticType clickedType = topLevelTypes[button.id - CATEGORY_BASE - 1];
            if (clickedType == CosmeticType.OTHER) {
                selectedType = CosmeticType.OTHER;
            } else {
                selectedType = clickedType;
            }
            selectedCosmeticId = null;
            initGui();
            return;
        }
        CosmeticType[] otherSubcategories = getOtherSubcategories();
        if (selectedType == CosmeticType.OTHER && button.id >= SUBCATEGORY_BASE
                && button.id < SUBCATEGORY_BASE + otherSubcategories.length) {
            selectedType = otherSubcategories[button.id - SUBCATEGORY_BASE];
            selectedCosmeticId = null;
            initGui();
            return;
        }
        int visibleSlots = getVisibleRowCount() * 2;
        if (button.id >= ITEM_BASE && button.id < ITEM_BASE + visibleSlots) {
            int index = cosmeticScrollRow * 2 + button.id - ITEM_BASE;
            if (index < visibleCosmetics.size()) {
                selectedCosmeticId = visibleCosmetics.get(index).getId();
                previewDragging = false;
                previewDragX = 0F;
                previewDragY = 0F;
                status = loading ? "Ownership is still loading." : "Cosmetic selected.";
                initGui();
            }
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        int previewRight = panelLeft + panelWidth - 9;
        int previewBottom = panelTop + panelHeight - 65;
        if (mouseButton == 0 && getSelectedDefinition() != null
                && (getSelectedDefinition().has3DModel()
                || getSelectedDefinition().getType() == CosmeticType.EMOTE)
                && mouseX >= previewLeft && mouseX <= previewRight
                && mouseY >= panelTop + 29 && mouseY <= previewBottom) {
            previewDragging = true;
            previewLastMouseX = mouseX;
            previewLastMouseY = mouseY;
        }
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton,
                                  long timeSinceLastClick) {
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        if (!previewDragging || clickedMouseButton != 0) return;
        previewDragX += mouseX - previewLastMouseX;
        previewDragY += mouseY - previewLastMouseY;
        previewLastMouseX = mouseX;
        previewLastMouseY = mouseY;
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        if (state == 0) previewDragging = false;
        super.mouseReleased(mouseX, mouseY, state);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        if (ownershipRefreshPending) {
            ownershipRefreshPending = false;
            initGui();
        }
        if (!loading && CosmeticsRuntime.getInstance().getRegistry() != renderedRegistry) {
            initGui();
        }
        drawRect(0, 0, width, height, 0x18000000);
        int right = panelLeft + panelWidth;
        int bottom = panelTop + panelHeight;
        AlphaMenuRender.roundedRect(panelLeft + 2, panelTop + 3, right + 2, bottom + 3, 11, 0x55000000);
        AlphaMenuRender.roundedRect(panelLeft, panelTop, right, bottom, 11, 0xF20D1017);
        AlphaMenuRender.roundedOutline(panelLeft, panelTop, right, bottom, 11, 0x99515A68);
        AlphaMenuRender.roundedRect(panelLeft + 5, panelTop + 5,
                panelLeft + sidebarWidth - 5, bottom - 5, 8, 0xA9151922);
        AlphaMenuRender.roundedRect(panelLeft + sidebarWidth + 5, panelTop + 8,
                panelLeft + sidebarWidth + 6, bottom - 8, 1, 0x66515A68);
        AlphaMenuRender.roundedRect(contentLeft, panelTop + 29, contentRight - 2, bottom - 9, 8, 0x55191D26);
        AlphaMenuRender.roundedRect(previewLeft, panelTop + 29, right - 9, bottom - 9, 8, 0x55191D26);

        mc.getTextureManager().bindTexture(ALPHA_LOGO);
        GlStateManager.color(1F, 1F, 1F, 1F);
        drawScaledCustomSizeModalRect(panelLeft + 18, panelTop + 8, 0F, 0F, 1024, 1024,
                34, 34, 1024F, 1024F);
        drawString(fontRendererObj, "Cosmetics",
                panelLeft + (sidebarWidth - fontRendererObj.getStringWidth("Cosmetics")) / 2,
                panelTop + 45, 0xFFF0F1F4);
        drawString(fontRendererObj, "COSMETIC TYPES", panelLeft + 10, panelTop + 58, 0xFFB8BDC8);

        String categoryTitle = selectedType == null
                ? (ownedOnly ? "Owned cosmetics" : "All cosmetics") : getTypeLabel(selectedType);
        drawString(fontRendererObj, categoryTitle, contentLeft + 4, panelTop + 10, ACCENT);
        drawString(fontRendererObj, "PREVIEW", previewLeft + 8, panelTop + 10, 0xFFB8BDC8);

        CosmeticDefinition selected = getSelectedDefinition();
        if (selected == null || selected.getType() != CosmeticType.EMOTE) {
            EmoteController.clearPreview();
        }
        if (selected == null) {
            drawCenteredString(fontRendererObj, "Select a cosmetic",
                    previewLeft + (right - previewLeft - 9) / 2, panelTop + 112, 0xFF8F96A3);
        } else {
            boolean isEmotePreview = selected.getType() == CosmeticType.EMOTE;
            if (!isEmotePreview) {
                drawCenteredString(fontRendererObj, selected.getDisplayName(),
                        previewLeft + (right - previewLeft - 9) / 2, panelTop + 43, 0xFFF0F1F4);
                drawCenteredString(fontRendererObj, "Preview on MsAlexTsuki",
                        previewLeft + (right - previewLeft - 9) / 2, panelTop + 57, 0xFFB8BDC8);
            }
            boolean owned = playerData != null && playerData.owns(selected.getId());
            boolean equipped = owned && selected.getId().equals(playerData.getEquippedId(selected.getType()));
            String state = loading ? "CHECKING..." : equipped ? "EQUIPPED"
                    : owned ? "OWNED" : EmoteController.isBuiltInEmote(selected.getId())
                    ? "AVAILABLE" : "LOCKED";
            if (!isEmotePreview) {
                drawCenteredString(fontRendererObj, state,
                        previewLeft + (right - previewLeft - 9) / 2, bottom - 86,
                        (owned || EmoteController.isBuiltInEmote(selected.getId()))
                                ? 0xFF9CE2AC : 0xFFFF9A9A);
            }
        }

        String emptyMessage = "";
        if (visibleCosmetics.isEmpty() && selectedType != CosmeticType.OTHER) {
            if (ownedOnly) {
                if (loading) emptyMessage = "Loading owned cosmetics...";
                else if (status.startsWith("Ownership unavailable:")) {
                    emptyMessage = "Owned cosmetics could not be loaded.";
                } else if (playerData == null) {
                    emptyMessage = "Sign in to view owned cosmetics.";
                } else {
                    emptyMessage = "You do not own any cosmetics yet.";
                }
            } else {
                emptyMessage = selectedType == null ? "No cosmetics registered yet."
                        : "No " + getTypeLabel(selectedType).toLowerCase(java.util.Locale.ROOT)
                        + " registered yet.";
            }
        }
        if (!emptyMessage.isEmpty()) drawCenteredString(fontRendererObj, emptyMessage,
                contentLeft + (contentRight - contentLeft - 2) / 2, panelTop + 94, 0xFFE6E8ED);

        drawString(fontRendererObj, status, contentLeft + 4, bottom - 20, 0xFFB8BDC8);
        boolean selectedOwnedEmote = ownedOnly && selected != null
                && selected.getType() == CosmeticType.EMOTE
                && playerData != null && playerData.owns(selected.getId());
        boolean selectedBuiltInEmote = selected != null
                && selected.getType() == CosmeticType.EMOTE
                && EmoteController.isBuiltInEmote(selected.getId());
        for (Object value : buttonList) {
            GuiButton button = (GuiButton) value;
            if (button.id == EQUIP) {
                button.visible = !selectedOwnedEmote;
                button.enabled = !loading && !saving && selected != null
                        && playerData != null && playerData.owns(selected.getId());
            } else if (button.id == UNEQUIP) {
                button.visible = !selectedOwnedEmote;
                CosmeticType type = getUnequipType();
                button.enabled = !loading && !saving && playerData != null && type != null
                        && playerData.getEquippedId(type) != null;
            } else if (button.id == WHEEL_TOGGLE) {
                boolean canAddToWheel = selectedOwnedEmote || selectedBuiltInEmote;
                button.visible = canAddToWheel;
                button.enabled = !loading && !saving && canAddToWheel;
                button.displayString = selected != null && EmoteWheelConfig.contains(selected.getId())
                        ? "REMOVE FROM WHEEL" : "ADD TO WHEEL";
            }
        }
        super.drawScreen(mouseX, mouseY, partialTicks);

        // Prepare one isolated player model for the emote thumbnails in the middle grid.
        boolean hasVisibleEmotes = false;
        for (CosmeticDefinition definition : visibleCosmetics) {
            if (definition.getType() == CosmeticType.EMOTE) {
                hasVisibleEmotes = true;
                break;
            }
        }
        if (hasVisibleEmotes && mc.thePlayer != null && mc.theWorld != null) {
            if (previewPlayer == null || previewPlayer.worldObj != mc.theWorld
                    || !previewPlayer.getUniqueID().equals(mc.thePlayer.getUniqueID())) {
                previewPlayer = new EntityOtherPlayerMP(mc.theWorld, mc.thePlayer.getGameProfile()) {
                    @Override
                    public ResourceLocation getLocationCape() {
                        return null;
                    }
                };
            }
            previewPlayer.copyLocationAndAnglesFrom(mc.thePlayer);
            previewPlayer.setSneaking(false);
            previewPlayer.rotationYawHead = 0F;
            previewPlayer.renderYawOffset = 0F;
            previewPlayer.rotationYaw = 0F;
            previewPlayer.prevRotationYaw = 0F;
            previewPlayer.prevRotationYawHead = 0F;
            previewPlayer.prevRenderYawOffset = 0F;
            previewPlayer.prevPosX = previewPlayer.posX;
            previewPlayer.prevPosY = previewPlayer.posY;
            previewPlayer.prevPosZ = previewPlayer.posZ;
            previewPlayer.prevChasingPosX = previewPlayer.chasingPosX = previewPlayer.posX;
            previewPlayer.prevChasingPosY = previewPlayer.chasingPosY = previewPlayer.posY;
            previewPlayer.prevChasingPosZ = previewPlayer.chasingPosZ = previewPlayer.posZ;
            previewPlayer.prevDistanceWalkedModified = previewPlayer.distanceWalkedModified = 0F;
            previewPlayer.prevCameraYaw = previewPlayer.cameraYaw = 0F;
        }

        // Two-column cosmetic cards show a larger, face-on OBJ thumbnail beside each name.
        int rowHeight = 78;
        int listGap = 8;
        int cardWidth = Math.max(80, (contentRight - contentLeft - 16) / 2);
        int rowY = panelTop + 42;
        int visibleRows = getVisibleRowCount();
        int visibleSlots = visibleRows * 2;
        int firstIndex = cosmeticScrollRow * 2;
        for (int slot = 0; slot < visibleSlots && firstIndex + slot < visibleCosmetics.size(); slot++) {
            CosmeticDefinition definition = visibleCosmetics.get(firstIndex + slot);
            int column = slot % 2;
            int row = slot / 2;
            int cardX = contentLeft + 4 + column * (cardWidth + listGap);
            int cardY = rowY + row * (rowHeight + listGap);
            boolean isCape = definition.getType() == CosmeticType.CAPE;
            boolean isEmote = definition.getType() == CosmeticType.EMOTE;
            int nameColor = definition.getId().equals(selectedCosmeticId) ? ACCENT : 0xFFF0F1F4;
            if (isEmote) {
                // Emote cards use the same centered animated player preview as the main panel.
                if (previewPlayer != null) {
                    EmoteController.beginPreview(previewPlayer, definition.getId());
                    int thumbnailX = cardX + cardWidth / 2;
                    int thumbnailY = cardY + 53;
                    GL11.glPushMatrix();
                    try {
                        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
                        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
                        try {
                            GlStateManager.depthMask(true);
                            GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
                            GlStateManager.enableDepth();
                            GuiInventory.drawEntityOnScreen(thumbnailX, thumbnailY, 18,
                                    0F, 0F, previewPlayer);
                        } finally {
                            GlStateManager.depthMask(depthMask);
                            if (depthEnabled) GlStateManager.enableDepth();
                            else GlStateManager.disableDepth();
                        }
                    } finally {
                        GL11.glPopMatrix();
                    }
                }
                // Keep the local player's username visible alongside the rank badge in emote thumbnails.
                drawCenteredString(fontRendererObj, mc.thePlayer.getName(),
                        cardX + cardWidth / 2, cardY + 5, 0xFFF0F1F4);
                drawCenteredString(fontRendererObj, truncate(definition.getDisplayName(), 18),
                        cardX + cardWidth / 2, cardY + rowHeight - fontRendererObj.FONT_HEIGHT - 5,
                        nameColor);
            } else if (isCape) {
                // Cape thumbnails are centered in their card, with the name directly underneath.
                if (definition.has3DModel()) {
                    int thumbnailX = cardX + cardWidth / 2;
                    int thumbnailY = cardY + 8;
                    GL11.glPushMatrix();
                    try {
                        GL11.glTranslatef(thumbnailX, thumbnailY, 0F);
                        // Present the cape as a freestanding 3D product tile, with its side
                        // thickness clearly visible like the angled cloak previews in the Lunar Store.
                        GL11.glRotatef(10.8F, 1F, 0F, 0F);
                        GL11.glRotatef(210F, 0F, 1F, 0F);
                        GL11.glScalef(3.0F, 3.0F, 3.0F);
                        CosmeticsRuntime.getInstance().renderStandalonePreview(definition);
                    } finally {
                        GL11.glPopMatrix();
                    }
                }
                drawCenteredString(fontRendererObj, truncate(definition.getDisplayName(), 18),
                        cardX + cardWidth / 2, cardY + rowHeight - fontRendererObj.FONT_HEIGHT - 5,
                        nameColor);
            } else {
                drawString(fontRendererObj, truncate(definition.getDisplayName(), 12),
                        cardX + 9, cardY + (rowHeight - fontRendererObj.FONT_HEIGHT) / 2,
                        nameColor);
                if (definition.has3DModel()) {
                    int thumbnailX = cardX + cardWidth - 22;
                    int thumbnailY = cardY + rowHeight / 2;
                    GL11.glPushMatrix();
                    try {
                        GL11.glTranslatef(thumbnailX, thumbnailY, 0F);
                        GL11.glRotatef(8F, 1F, 0F, 0F);
                        GL11.glScalef(2.0F, -2.0F, 2.0F);
                        CosmeticsRuntime.getInstance().renderStandalonePreview(definition);
                    } finally {
                        GL11.glPopMatrix();
                    }
                }
            }
        }

        // Render a separate player entity with the local profile/skin but an empty inventory.
        // This keeps the preview independent from the armor and held items in the live world.
        if (selected != null && (selected.has3DModel()
                || selected.getType() == CosmeticType.EMOTE)
                && mc.thePlayer != null && mc.theWorld != null) {
            if (previewPlayer == null || previewPlayer.worldObj != mc.theWorld
                    || !previewPlayer.getUniqueID().equals(mc.thePlayer.getUniqueID())) {
                previewPlayer = new EntityOtherPlayerMP(mc.theWorld, mc.thePlayer.getGameProfile()) {
                    @Override
                    public ResourceLocation getLocationCape() {
                        // The Cosmetics preview must show Alpha's cape only, never the account's vanilla cape.
                        return null;
                    }
                };
            }
            previewPlayer.copyLocationAndAnglesFrom(mc.thePlayer);
            previewPlayer.setSneaking(mc.thePlayer.isSneaking());
            previewPlayer.rotationYawHead = mc.thePlayer.rotationYawHead;
            previewPlayer.renderYawOffset = mc.thePlayer.renderYawOffset;

            // The preview clone is stationary. Reset all cape interpolation inputs so
            // stale world motion cannot make its cape swing or jump unpredictably.
            previewPlayer.prevPosX = previewPlayer.posX;
            previewPlayer.prevPosY = previewPlayer.posY;
            previewPlayer.prevPosZ = previewPlayer.posZ;
            previewPlayer.prevChasingPosX = previewPlayer.chasingPosX = previewPlayer.posX;
            previewPlayer.prevChasingPosY = previewPlayer.chasingPosY = previewPlayer.posY;
            previewPlayer.prevChasingPosZ = previewPlayer.chasingPosZ = previewPlayer.posZ;
            previewPlayer.prevRenderYawOffset = previewPlayer.renderYawOffset;
            previewPlayer.prevDistanceWalkedModified = previewPlayer.distanceWalkedModified = 0F;
            previewPlayer.prevCameraYaw = previewPlayer.cameraYaw = 0F;

            boolean isEmotePreview = selected.getType() == CosmeticType.EMOTE;
            int previewCenterX = previewLeft + (right - previewLeft) / 2;
            // Leave room beneath the animated player model for the emote name and ownership state.
            int previewBottomY = bottom - (isEmotePreview ? 128 : 112);
            CosmeticsRuntime runtime = CosmeticsRuntime.getInstance();
            if (selected.getType() == CosmeticType.EMOTE) {
                EmoteController.beginPreview(previewPlayer, selected.getId());
            }
            GL11.glPushMatrix();
            try {
                // Capes are previewed from behind; emotes face the viewer so the gesture is visible.
                if (!isEmotePreview) {
                    GL11.glTranslatef(previewCenterX, previewBottomY, 0F);
                    GL11.glRotatef(180F, 0F, 1F, 0F);
                    GL11.glTranslatef(-previewCenterX, -previewBottomY, 0F);
                }
                runtime.beginGuiPreview(selected);
                boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
                boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
                try {
                    // The 2D panel backgrounds have already written to the depth buffer.
                    // Clear it so the 3D player preview is not hidden behind the GUI.
                    GlStateManager.depthMask(true);
                    GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
                    GlStateManager.enableDepth();

                    // The clone uses the same Minecraft profile/skin, but no live equipment.
                    GuiInventory.drawEntityOnScreen(previewCenterX, previewBottomY, 54,
                            -previewDragX, -previewDragY, previewPlayer);
                } finally {
                    GlStateManager.depthMask(depthMask);
                    if (depthEnabled) GlStateManager.enableDepth();
                    else GlStateManager.disableDepth();
                    runtime.endGuiPreview();
                }
            } finally {
                GL11.glPopMatrix();
            }
            if (isEmotePreview) {
                int previewTextCenter = previewCenterX;
                // Keep the local player's username visible alongside the rank badge in the main preview.
                drawCenteredString(fontRendererObj, mc.thePlayer.getName(),
                        previewTextCenter, panelTop + 31, 0xFFF0F1F4);
                drawCenteredString(fontRendererObj, selected.getDisplayName(),
                        previewTextCenter, bottom - 108, 0xFFF0F1F4);
                boolean owned = playerData != null && playerData.owns(selected.getId());
                boolean equipped = owned && selected.getId().equals(playerData.getEquippedId(selected.getType()));
                String state = loading ? "CHECKING..." : equipped ? "EQUIPPED"
                        : owned ? "OWNED" : EmoteController.isBuiltInEmote(selected.getId())
                        ? "AVAILABLE" : "LOCKED";
                drawCenteredString(fontRendererObj, state,
                        previewTextCenter, bottom - 91,
                        owned ? 0xFF9CE2AC : 0xFFFF9A9A);
            }
        }
    }

    @Override
    public void onGuiClosed() {
        previewDragging = false;
        EmoteController.clearPreview();
        super.onGuiClosed();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
