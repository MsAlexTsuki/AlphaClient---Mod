package com.alpharip.staffmod.gui;

import com.alpharip.staffmod.Cosmetics.System.CosmeticAccountService;
import com.alpharip.staffmod.Cosmetics.System.CosmeticDefinition;
import com.alpharip.staffmod.Cosmetics.System.CosmeticPlayerData;
import com.alpharip.staffmod.Cosmetics.System.CosmeticRegistry;
import com.alpharip.staffmod.Cosmetics.System.CosmeticType;
import com.alpharip.staffmod.Cosmetics.System.CosmeticsRuntime;
import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Account-scoped inventory and equip screen for the bundled Alpha cosmetics. */
public final class CosmeticsGui extends AlphaGuiScreen {
    private static final int BACK = 1200;
    private static final int SELECT_BASE = 1210;
    private static final int EQUIP = 1220;
    private static final int UNEQUIP = 1221;

    private final net.minecraft.client.gui.GuiScreen parent;
    private final List<CosmeticDefinition> capes = new ArrayList<CosmeticDefinition>();
    private volatile CosmeticPlayerData playerData;
    private volatile CosmeticAccountService accountService;
    private volatile String status = "Loading your Alpha Cosmetics...";
    private volatile boolean loading = true;
    private volatile boolean saving;
    private String selectedId;

    public CosmeticsGui(net.minecraft.client.gui.GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        capes.clear();
        CosmeticRegistry registry = CosmeticsRuntime.getInstance().getRegistry();
        if (registry != null) {
            for (CosmeticDefinition definition : registry.getByType(CosmeticType.CAPE)) {
                capes.add(definition);
            }
        }

        int panelWidth = Math.min(420, width - 24);
        int left = (width - panelWidth) / 2;
        int top = (height - 230) / 2;
        buttonList.add(new GuiButton(BACK, left + 10, top + 194, 80, 20, "BACK"));
        buttonList.add(new GuiButton(EQUIP, left + panelWidth - 180, top + 194, 80, 20, "EQUIP"));
        buttonList.add(new GuiButton(UNEQUIP, left + panelWidth - 94, top + 194, 84, 20, "UNEQUIP"));
        for (int i = 0; i < capes.size() && i < 2; i++) {
            buttonList.add(new GuiButton(SELECT_BASE + i, left + 18 + i * (panelWidth / 2),
                    top + 145, panelWidth / 2 - 28, 20, "SELECT"));
        }

        if (loading && accountService == null) loadAccount();
    }

    private void loadAccount() {
        loading = true;
        status = "Loading your Alpha Cosmetics...";
        final String requestedAccountId = SupabaseCommunityService.getSignedInUserId();
        if (requestedAccountId == null || requestedAccountId.trim().isEmpty()) {
            loading = false;
            status = "Sign in to your Alpha Account to view ownership and equip capes.";
            return;
        }

        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    CosmeticAccountService service = new CosmeticAccountService(CosmeticsRuntime.getInstance().getRegistry());
                    CosmeticPlayerData loaded = service.load();
                    if (!requestedAccountId.equals(SupabaseCommunityService.getSignedInUserId())) return;
                    accountService = service;
                    playerData = loaded;
                    CosmeticsRuntime.getInstance().setPlayerData(loaded, requestedAccountId);
                    status = capes.isEmpty() ? "No cape cosmetics are registered." : "Select an owned cape, then choose EQUIP.";
                } catch (Exception exception) {
                    status = "Could not load cosmetics: " + safeMessage(exception);
                } finally {
                    loading = false;
                }
            }
        }, "AlphaClient-Cosmetics-GUI-Load");
        worker.setDaemon(true);
        worker.start();
    }

    private void changeEquipment(final boolean equip) {
        final CosmeticAccountService service = accountService;
        final CosmeticPlayerData data = playerData;
        final String cosmeticId = selectedId;
        if (saving || service == null || data == null) return;
        if (equip && cosmeticId == null) {
            status = "Select a cape first.";
            return;
        }

        saving = true;
        status = equip ? "Equipping cape..." : "Removing equipped cape...";
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    String accountId = service.getAccountId();
                    if (equip) {
                        if (!service.equip(data, cosmeticId)) {
                            status = "This cape is not owned by the active Alpha Account.";
                        } else {
                            status = "Cape equipped: " + getDisplayName(cosmeticId);
                        }
                    } else {
                        service.unequip(data, CosmeticType.CAPE);
                        status = "Cape unequipped.";
                    }
                    CosmeticsRuntime.getInstance().setPlayerData(data, accountId);
                } catch (Exception exception) {
                    status = "Could not update cape: " + safeMessage(exception);
                } finally {
                    saving = false;
                }
            }
        }, "AlphaClient-Cosmetics-GUI-Update");
        worker.setDaemon(true);
        worker.start();
    }

    private String getDisplayName(String id) {
        for (CosmeticDefinition definition : capes) {
            if (definition.getId().equals(id)) return definition.getDisplayName();
        }
        return id;
    }

    private static String safeMessage(Exception exception) {
        String message = exception.getMessage();
        return message == null || message.trim().isEmpty() ? exception.getClass().getSimpleName() : message;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;
        if (button.id == BACK) {
            mc.displayGuiScreen(parent);
            return;
        }
        if (button.id == EQUIP) {
            changeEquipment(true);
            return;
        }
        if (button.id == UNEQUIP) {
            changeEquipment(false);
            return;
        }
        if (button.id >= SELECT_BASE && button.id < SELECT_BASE + 2) {
            int index = button.id - SELECT_BASE;
            if (index >= 0 && index < capes.size()) {
                CosmeticDefinition definition = capes.get(index);
                if (playerData != null && playerData.owns(definition.getId())) {
                    selectedId = definition.getId();
                    status = "Selected " + definition.getDisplayName() + ". Choose EQUIP to wear it.";
                } else {
                    selectedId = null;
                    status = definition.getDisplayName() + " is not owned by this Alpha Account.";
                }
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int panelWidth = Math.min(420, width - 24);
        int left = (width - panelWidth) / 2;
        int top = (height - 230) / 2;
        drawRect(left, top, left + panelWidth, top + 226, 0xF20D1017);
        drawRect(left + 1, top + 1, left + panelWidth - 1, top + 2, 0xFFFFD866);
        drawCenteredString(fontRendererObj, "ALPHA COSMETICS", width / 2, top + 14, 0xFFFFD866);
        drawCenteredString(fontRendererObj, "CAPES", width / 2, top + 34, 0xFFE7E9EE);

        if (capes.isEmpty()) {
            drawCenteredString(fontRendererObj, "No capes are registered in this client build.", width / 2, top + 86, 0xFFB8BDC8);
        } else {
            int cardWidth = (panelWidth - 42) / 2;
            for (int i = 0; i < capes.size() && i < 2; i++) {
                CosmeticDefinition definition = capes.get(i);
                int cardLeft = left + 14 + i * (cardWidth + 14);
                int cardTop = top + 52;
                boolean selected = definition.getId().equals(selectedId);
                drawRect(cardLeft, cardTop, cardLeft + cardWidth, cardTop + 84,
                        selected ? 0xFF34303A : 0xFF202630);
                drawRect(cardLeft, cardTop, cardLeft + cardWidth, cardTop + 1,
                        selected ? 0xFFFFD866 : 0xFF515A68);
                drawCenteredString(fontRendererObj, definition.getDisplayName(),
                        cardLeft + cardWidth / 2, cardTop + 12, 0xFFF3F4F6);
                drawCenteredString(fontRendererObj, definition.getDescription(),
                        cardLeft + cardWidth / 2, cardTop + 30, 0xFFB8BDC8);
                boolean owned = playerData != null && playerData.owns(definition.getId());
                String state = loading ? "CHECKING OWNERSHIP..."
                        : owned ? (definition.getId().equals(playerData.getEquippedId(CosmeticType.CAPE)) ? "EQUIPPED" : "OWNED")
                        : "LOCKED";
                int stateColor = owned ? 0xFF9CE2AC : 0xFFFF9A9A;
                drawCenteredString(fontRendererObj, state, cardLeft + cardWidth / 2, cardTop + 56,
                        loading ? 0xFFB8BDC8 : stateColor);
                if (definition.getId().equals(selectedId)) {
                    drawCenteredString(fontRendererObj, "SELECTED", cardLeft + cardWidth / 2, cardTop + 70, 0xFFFFD866);
                }
            }
        }

        drawCenteredString(fontRendererObj, status, width / 2, top + 178, 0xFFB8BDC8);
        for (Object value : buttonList) {
            GuiButton button = (GuiButton) value;
            if (button.id == EQUIP) button.enabled = !loading && !saving && playerData != null && selectedId != null;
            else if (button.id == UNEQUIP) button.enabled = !loading && !saving && playerData != null
                    && playerData.getEquippedId(CosmeticType.CAPE) != null;
            else if (button.id >= SELECT_BASE && button.id < SELECT_BASE + 2) button.enabled = !loading && !saving;
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
