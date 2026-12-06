package com.alpharip.staffmod.Cosmetics.System;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

import java.io.IOException;
import java.io.File;
import javax.imageio.ImageIO;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


/**
 * Loads the public cosmetic catalog, refreshes the signed-in account's equipment
 * and active remote players' equipped capes off the render thread, then renders
 * those cosmetics without using ownership as a visibility check.
 */
public final class CosmeticsRuntime {
    private static final CosmeticsRuntime INSTANCE = new CosmeticsRuntime();
    private static final long ACCOUNT_REFRESH_INTERVAL_MS = 10000L;
    private static final long REMOTE_CAPE_REFRESH_INTERVAL_MS = 10000L;
    private static final FloatBuffer COLOR_BUFFER = org.lwjgl.BufferUtils.createFloatBuffer(16);

    private volatile CosmeticRegistry registry = new CosmeticRegistry();
    private volatile CosmeticPlayerData playerData;
    private volatile String loadedAccountId;
    private volatile boolean loadingAccount;
    private volatile long lastAccountRefresh;
    private volatile Map<String, String> remoteEquippedCapes = Collections.emptyMap();
    private volatile boolean loadingRemoteCapes;
    private volatile long lastRemoteCapeRefresh;
    private volatile CosmeticDefinition guiPreviewDefinition;
    private volatile boolean guiPreviewRendering;
    private final Map<String, CosmeticObjModel> modelCache = new HashMap<String, CosmeticObjModel>();
    private final Set<String> failedModels = new HashSet<String>();
    private final Set<String> missingModelWarnings = new HashSet<String>();
    private final Set<String> missingTextureWarnings = new HashSet<String>();
    private final Map<String, ResourceLocation> externalTextureCache = new HashMap<String, ResourceLocation>();
    private final Map<String, Integer> animationPreloadIndexes = new HashMap<String, Integer>();
    private final Set<String> animationPreloadPending = new HashSet<String>();
    private final ExecutorService animationImageLoader = Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() {
        @Override
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AlphaClient-Cosmetic-Frame-Loader");
            thread.setDaemon(true);
            return thread;
        }
    });
    private final Map<RenderPlayer, Boolean> capeLayers = Collections.synchronizedMap(
            new WeakHashMap<RenderPlayer, Boolean>());

    private CosmeticsRuntime() {
    }

    public static CosmeticsRuntime getInstance() {
        return INSTANCE;
    }

    public CosmeticRegistry getRegistry() {
        return registry;
    }

    /** Publishes an account profile loaded or changed by the Cosmetics screen. */
    public void setPlayerData(CosmeticPlayerData data, String accountId) {
        String currentAccountId = SupabaseCommunityService.getSignedInUserId();
        if (accountId == null || !accountId.equals(currentAccountId)) return;
        loadedAccountId = accountId;
        playerData = data;
        lastAccountRefresh = System.currentTimeMillis();
    }

    /** Enables the selected cosmetic override only while the GUI renders the local player model. */
    public void beginGuiPreview(CosmeticDefinition definition) {
        guiPreviewDefinition = definition;
        guiPreviewRendering = definition != null;
    }

    /** Clears the temporary GUI-only cosmetic override. */
    public void endGuiPreview() {
        guiPreviewRendering = false;
        guiPreviewDefinition = null;
    }

    /** Renders a registered cosmetic's actual 3D mesh and texture as a standalone GUI thumbnail. */
    public void renderStandalonePreview(CosmeticDefinition definition) {
        if (definition == null || !definition.has3DModel()) return;
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.getResourceManager() == null) return;
        CosmeticModelDefinition modelDefinition = definition.getModel();
        CosmeticObjModel model = getModel(modelDefinition.getModelResource(), minecraft);
        if (model == null) return;

        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean cullEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean textureEnabled = GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        int blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        int blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        int blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        int blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);

        COLOR_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, COLOR_BUFFER);
        float red = COLOR_BUFFER.get(0);
        float green = COLOR_BUFFER.get(1);
        float blue = COLOR_BUFFER.get(2);
        float alpha = COLOR_BUFFER.get(3);

        try {
            GlStateManager.enableTexture2D();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableCull();
            // The six cape faces must depth-test against one another so the top and
            // side surfaces wrap around the front/back panels instead of overlaying them.
            GlStateManager.enableDepth();
            GlStateManager.depthMask(true);
            GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
            GlStateManager.color(1F, 1F, 1F, 1F);
            if (bindCosmeticTexture(definition, minecraft, System.currentTimeMillis())) {
                CosmeticObjModelRenderer.render(model);
            }
        } finally {
            GlStateManager.depthMask(depthMask);
            if (depthEnabled) GlStateManager.enableDepth();
            else GlStateManager.disableDepth();
            GlStateManager.tryBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            restoreCapability(GL11.GL_BLEND, blendEnabled);
            restoreCapability(GL11.GL_CULL_FACE, cullEnabled);
            restoreCapability(GL11.GL_TEXTURE_2D, textureEnabled);
            GlStateManager.color(red, green, blue, alpha);
        }
    }

    /** Loads cosmetic metadata exclusively from the external cosmetics catalog. */
    public void initialize() {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.mcDataDir == null) {
            System.err.println("[AlphaClient] Cosmetics could not access the Minecraft game directory.");
            return;
        }

        registry = new CosmeticRegistry();
        registerBuiltInEmotes(registry);
        try {
            CosmeticRegistry bundledRegistry = CosmeticCatalogLoader.load(
                    new ResourceLocation("alphastaffmod:cosmetics/catalog.json"),
                    minecraft.getResourceManager());
            registerBuiltInEmotes(bundledRegistry);
            registry = bundledRegistry;
            System.out.println("[AlphaClient] Activated " + registry.size()
                    + " bundled cosmetic definitions as the initial catalog.");
        } catch (IOException exception) {
            System.err.println("[AlphaClient] Could not load the bundled cosmetics catalog: "
                    + exception.getMessage());
        }
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(this);

        final Minecraft client = minecraft;
        Thread externalLoader = new Thread(new Runnable() {
            @Override
            public void run() {
                if (!CosmeticExternalAssets.downloadCatalogAndAssets(client)) {
                    System.err.println("[AlphaClient] External cosmetics catalog is unavailable; keeping the bundled cosmetics catalog.");
                    return;
                }
                try {
                    CosmeticRegistry externalRegistry =
                            CosmeticCatalogLoader.load(CosmeticExternalAssets.getCatalogFile());
                    registerBuiltInEmotes(externalRegistry);
                    // The external catalog supplies current cosmetic assets and metadata,
                    // while the bundled catalog remains the source of built-in category assignments.
                    externalRegistry.mergeAdditionalCategoriesFrom(registry);
                    registry = externalRegistry;
                    loadedAccountId = null;
                    playerData = null;
                    lastAccountRefresh = 0L;
                    System.out.println("[AlphaClient] Activated " + registry.size()
                            + " externally loaded cosmetic definitions.");
                } catch (IOException exception) {
                    System.err.println("[AlphaClient] External cosmetics catalog was rejected; keeping the bundled catalog: "
                            + exception.getMessage());
                }
            }
        }, "AlphaClient-ExternalCosmetics");
        externalLoader.setDaemon(true);
        externalLoader.start();
    }

    private static void registerBuiltInEmotes(CosmeticRegistry target) {
        // The first built-in emote is a player animation, not an OBJ attachment.
        // Its arm pose is applied by ModelBipedEmoteMixin during local-player rendering.
        if (!target.contains("wave")) {
            target.register(new CosmeticDefinition("wave", "Wave", CosmeticType.EMOTE,
                    "A one-shot 2.4-second player wave animation."));
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        String currentAccountId = SupabaseCommunityService.getSignedInUserId();
        if (currentAccountId == null || currentAccountId.trim().isEmpty()) {
            if (loadedAccountId != null) {
                loadedAccountId = null;
                playerData = null;
                lastAccountRefresh = 0L;
                remoteEquippedCapes = Collections.emptyMap();
                lastRemoteCapeRefresh = 0L;
            }
            refreshRemoteCapeSelections(Minecraft.getMinecraft(), null, System.currentTimeMillis());
            return;
        }

        if (!currentAccountId.equals(loadedAccountId)) {
            loadedAccountId = currentAccountId;
            playerData = null;
            lastAccountRefresh = 0L;
            remoteEquippedCapes = Collections.emptyMap();
            lastRemoteCapeRefresh = 0L;
        }

        long now = System.currentTimeMillis();
        Minecraft minecraft = Minecraft.getMinecraft();
        refreshRemoteCapeSelections(minecraft, currentAccountId, now);
        preloadNextActiveCapeAnimationFrame(minecraft);
        if (loadingAccount || now - lastAccountRefresh < ACCOUNT_REFRESH_INTERVAL_MS) return;

        loadingAccount = true;
        final String requestedAccountId = currentAccountId;
        Thread loader = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    CosmeticAccountService accountService = new CosmeticAccountService(registry);
                    if (!requestedAccountId.equals(accountService.getAccountId())) return;
                    CosmeticPlayerData loaded = accountService.load();
                    if (requestedAccountId.equals(SupabaseCommunityService.getSignedInUserId())
                            && requestedAccountId.equals(loadedAccountId)) {
                        if (CosmeticExternalAssets.isReady()
                                && !CosmeticExternalAssets.downloadOwnedAssets(
                                        Minecraft.getMinecraft(), requestedAccountId,
                                        loaded.getOwnedCosmeticIds())) {
                            throw new IOException("One or more owned non-cape cosmetic assets could not be downloaded. "
                                    + "The account cosmetics will be retried.");
                        }
                        playerData = loaded;
                    }
                } catch (Exception exception) {
                    System.err.println("[AlphaClient] Could not refresh equipped cosmetics: "
                            + exception.getMessage());
                } finally {
                    lastAccountRefresh = System.currentTimeMillis();
                    loadingAccount = false;
                }
            }
        }, "AlphaClient-Cosmetics-Account");
        loader.setDaemon(true);
        loader.start();
    }

    /**
     * Refreshes the equipped cape IDs for other AlphaClient players in the current world.
     * The request is batched and performed off the render thread; ownership is not queried.
     */
    private void refreshRemoteCapeSelections(final Minecraft minecraft,
                                             final String requestedAccountId,
                                             long now) {
        if (minecraft == null || minecraft.theWorld == null) {
            remoteEquippedCapes = Collections.emptyMap();
            lastRemoteCapeRefresh = 0L;
            return;
        }
        if (loadingRemoteCapes
                || now - lastRemoteCapeRefresh < REMOTE_CAPE_REFRESH_INTERVAL_MS) return;

        Set<String> playerUuids = new HashSet<String>();
        for (Object entity : minecraft.theWorld.playerEntities) {
            if (!(entity instanceof EntityPlayer)) continue;
            EntityPlayer player = (EntityPlayer) entity;
            if (player.getUniqueID() == null) continue;
            if (minecraft.thePlayer != null
                    && minecraft.thePlayer.getUniqueID().equals(player.getUniqueID())) continue;
            playerUuids.add(player.getUniqueID().toString());
        }

        lastRemoteCapeRefresh = now;
        if (playerUuids.isEmpty()) {
            remoteEquippedCapes = Collections.emptyMap();
            return;
        }

        loadingRemoteCapes = true;
        final Set<String> requestedUuids = new HashSet<String>(playerUuids);
        Thread loader = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    JsonArray rows = SupabaseCommunityService.getActivePlayerCapes(requestedUuids);
                    Map<String, String> refreshed = new HashMap<String, String>();
                    for (JsonElement element : rows) {
                        if (element == null || !element.isJsonObject()) continue;
                        JsonObject row = element.getAsJsonObject();
                        JsonElement uuidElement = row.get("mc_uuid");
                        JsonElement cosmeticElement = row.get("cosmetic_id");
                        if (uuidElement == null || uuidElement.isJsonNull()
                                || cosmeticElement == null || cosmeticElement.isJsonNull()) continue;
                        String uuid = uuidElement.getAsString();
                        String cosmeticId = cosmeticElement.getAsString();
                        CosmeticDefinition definition = registry.get(cosmeticId);
                        if (definition != null && definition.getType() == CosmeticType.CAPE
                                && definition.has3DModel()) {
                            refreshed.put(uuid, definition.getId());
                        }
                    }
                    String activeAccountId = SupabaseCommunityService.getSignedInUserId();
                    if ((requestedAccountId == null && activeAccountId == null)
                            || (requestedAccountId != null && requestedAccountId.equals(activeAccountId))) {
                        remoteEquippedCapes = Collections.unmodifiableMap(refreshed);
                    }
                } catch (Exception exception) {
                    System.err.println("[AlphaClient] Could not refresh other players' equipped capes: "
                            + exception.getMessage());
                } finally {
                    loadingRemoteCapes = false;
                }
            }
        }, "AlphaClient-Remote-Capes");
        loader.setDaemon(true);
        loader.start();
    }

    /**
     * Install the custom cape as a normal player render layer. This makes the
     * same attachment path run for both the live player and the isolated GUI clone.
     */
    @SubscribeEvent
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
        if (event == null || event.renderer == null) return;
        RenderPlayer renderer = event.renderer;

        // LayerCape is a normal player render layer; Specials.Pre does not disable it.
        // Wrap it in place so each player's vanilla cape is skipped only when that
        // player has an active Alpha cape. Players without one keep their vanilla cape.
        try {
            List<LayerRenderer> layers = (List<LayerRenderer>) (List<?>)
                    ObfuscationReflectionHelper.getPrivateValue(
                            RendererLivingEntity.class, renderer, "field_177097_h");
            if (layers != null) {
                for (int i = 0; i < layers.size(); i++) {
                    LayerRenderer layer = layers.get(i);
                    if (layer instanceof LayerCape) {
                        layers.set(i, new ConditionalVanillaCapeLayer((LayerCape) layer));
                    }
                }
            }
        } catch (RuntimeException exception) {
            System.err.println("[AlphaClient] Could not replace the vanilla cape layer: "
                    + exception.getMessage());
        }

        synchronized (capeLayers) {
            if (!capeLayers.containsKey(renderer)
                    && renderer.addLayer(new CosmeticCapeLayer(renderer))) {
                capeLayers.put(renderer, Boolean.TRUE);
            }
        }
    }

    private final class ConditionalVanillaCapeLayer implements LayerRenderer<AbstractClientPlayer> {
        private final LayerCape vanillaLayer;

        private ConditionalVanillaCapeLayer(LayerCape vanillaLayer) {
            this.vanillaLayer = vanillaLayer;
        }

        @Override
        public void doRenderLayer(AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                                  float partialTicks, float ageInTicks, float netHeadYaw,
                                  float headPitch, float scale) {
            Minecraft minecraft = Minecraft.getMinecraft();
            CosmeticDefinition activeCape = getActiveCape(minecraft, player);
            if (activeCape != null && activeCape.has3DModel()) return;

            vanillaLayer.doRenderLayer(player, limbSwing, limbSwingAmount, partialTicks,
                    ageInTicks, netHeadYaw, headPitch, scale);
        }

        @Override
        public boolean shouldCombineTextures() {
            return vanillaLayer.shouldCombineTextures();
        }
    }

    /**
     * Suppress the vanilla cape only when Alpha has an active custom cape.
     * The custom layer is appended after the vanilla cape layer.
     */
    @SubscribeEvent
    public void onRenderPlayerSpecials(RenderPlayerEvent.Specials.Pre event) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.thePlayer == null
                || event == null || event.entityPlayer == null) return;
        EntityPlayer player = event.entityPlayer;
        if (player.isInvisible()) return;

        CosmeticDefinition definition = getActiveCape(minecraft, player);
        if (definition != null && definition.has3DModel()) event.renderCape = false;
    }

    private CosmeticDefinition getActiveCape(Minecraft minecraft, EntityPlayer player) {
        if (minecraft == null || minecraft.theWorld == null || player == null) return null;

        boolean isLocalPlayer = minecraft.thePlayer != null
                && minecraft.thePlayer.getUniqueID().equals(player.getUniqueID());
        if (guiPreviewRendering && isLocalPlayer) return guiPreviewDefinition;

        if (isLocalPlayer) {
            if (minecraft.gameSettings.thirdPersonView == 0) return null;
            CosmeticPlayerData currentData = playerData;
            if (currentData == null) return null;
            return registry.get(currentData.getEquippedId(CosmeticType.CAPE));
        }

        String cosmeticId = remoteEquippedCapes.get(player.getUniqueID().toString());
        return cosmeticId == null ? null : registry.get(cosmeticId);
    }

    private void renderCapeLayer(EntityPlayer player, RenderPlayer renderer, float partialTicks) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || player == null || player.isInvisible()) return;

        CosmeticDefinition definition = getActiveCape(minecraft, player);
        if (definition == null || !definition.has3DModel()) return;

        CosmeticModelDefinition modelDefinition = definition.getModel();
        CosmeticObjModel model = getModel(modelDefinition.getModelResource(), minecraft);
        if (model != null && player instanceof AbstractClientPlayer) {
            renderCape(renderer, (AbstractClientPlayer) player, partialTicks, minecraft,
                    definition, modelDefinition, model);
        }
    }

    private final class CosmeticCapeLayer implements LayerRenderer<EntityPlayer> {
        private final RenderPlayer renderer;

        private CosmeticCapeLayer(RenderPlayer renderer) {
            this.renderer = renderer;
        }

        @Override
        public void doRenderLayer(EntityPlayer player, float limbSwing, float limbSwingAmount,
                                  float partialTicks, float ageInTicks, float netHeadYaw,
                                  float headPitch, float scale) {
            renderCapeLayer(player, renderer, partialTicks);
        }

        @Override
        public boolean shouldCombineTextures() {
            return false;
        }
    }

    private CosmeticObjModel getModel(String resource, Minecraft minecraft) {
        synchronized (modelCache) {
            CosmeticObjModel cached = modelCache.get(resource);
            if (cached != null) return cached;
            if (failedModels.contains(resource)) return null;

            File externalModel = CosmeticExternalAssets.getAssetFile(resource);
            try {
                CosmeticObjModel loaded;
                if (externalModel != null) {
                    loaded = CosmeticObjModelLoader.load(externalModel);
                } else {
                    loaded = CosmeticObjModelLoader.load(resource, minecraft.getResourceManager());
                }
                modelCache.put(resource, loaded);
                missingModelWarnings.remove(resource);
                return loaded;
            } catch (IOException exception) {
                if (externalModel == null) {
                    if (missingModelWarnings.add(resource)) {
                        System.err.println("[AlphaClient] Cosmetic model is not available in the local resources or account cache yet: "
                                + resource);
                    }
                } else {
                    failedModels.add(resource);
                    System.err.println("[AlphaClient] Could not parse cosmetic model " + resource
                            + ": " + exception.getMessage());
                }
                return null;
            }
        }
    }

    private void renderCape(RenderPlayer renderer, AbstractClientPlayer player, float partialTicks,
                            Minecraft minecraft, CosmeticDefinition cosmeticDefinition,
                            CosmeticModelDefinition definition, CosmeticObjModel model) {
        if (renderer == null || !(renderer.getMainModel() instanceof ModelBiped)) return;

        boolean blendEnabled = GL11.glIsEnabled(GL11.GL_BLEND);
        boolean cullEnabled = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        boolean textureEnabled = GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
        boolean depthEnabled = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
        boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        int blendSrcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
        int blendDstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        int blendSrcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
        int blendDstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);

        COLOR_BUFFER.clear();
        GL11.glGetFloat(GL11.GL_CURRENT_COLOR, COLOR_BUFFER);
        float red = COLOR_BUFFER.get(0);
        float green = COLOR_BUFFER.get(1);
        float blue = COLOR_BUFFER.get(2);
        float alpha = COLOR_BUFFER.get(3);

        GlStateManager.pushMatrix();
        try {
            // Match Minecraft 1.8.9's vanilla LayerCape transform. The OBJ uses
            // cape-model pixel coordinates, so it follows player yaw and movement
            // rather than inheriting the body's local rotation.
            GlStateManager.translate(0.0F, 0.0F, 0.125F);
            double d0 = player.prevChasingPosX
                    + (player.chasingPosX - player.prevChasingPosX) * (double) partialTicks
                    - (player.prevPosX + (player.posX - player.prevPosX) * (double) partialTicks);
            double d1 = player.prevChasingPosY
                    + (player.chasingPosY - player.prevChasingPosY) * (double) partialTicks
                    - (player.prevPosY + (player.posY - player.prevPosY) * (double) partialTicks);
            double d2 = player.prevChasingPosZ
                    + (player.chasingPosZ - player.prevChasingPosZ) * (double) partialTicks
                    - (player.prevPosZ + (player.posZ - player.prevPosZ) * (double) partialTicks);
            float yaw = player.prevRenderYawOffset
                    + (player.renderYawOffset - player.prevRenderYawOffset) * partialTicks;
            double sinYaw = MathHelper.sin(yaw * (float) Math.PI / 180.0F);
            double cosYaw = -MathHelper.cos(yaw * (float) Math.PI / 180.0F);
            float verticalSwing = MathHelper.clamp_float((float) d1 * 10.0F, -6.0F, 32.0F);
            float forwardSwing = (float) (d0 * sinYaw + d2 * cosYaw) * 100.0F;
            float sidewaysSwing = (float) (d0 * cosYaw - d2 * sinYaw) * 100.0F;
            if (forwardSwing < 0.0F) forwardSwing = 0.0F;
            float cameraYaw = player.prevCameraYaw
                    + (player.cameraYaw - player.prevCameraYaw) * partialTicks;
            verticalSwing += MathHelper.sin((player.prevDistanceWalkedModified
                    + (player.distanceWalkedModified - player.prevDistanceWalkedModified) * partialTicks)
                    * 6.0F) * 32.0F * cameraYaw;
            if (player.isSneaking()) {
                verticalSwing += 25.0F;
                // Match vanilla LayerCape's sneaking offset so the cape follows
                // the lowered upper-body attachment point instead of clipping
                // through the back of the player's head.
                GlStateManager.translate(0.0F, 0.142F, -0.0178F);
            }

            GlStateManager.rotate(10.8F + forwardSwing / 2.0F + verticalSwing, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(sidewaysSwing / 2.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(-sidewaysSwing / 2.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            // OBJ vertices are expressed in the same 1/16-block pixel units as ModelPlayer's cape.
            GlStateManager.scale(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.enableTexture2D();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableCull();
            // Keep the cape's individual faces depth-tested in the player render pass.
            GlStateManager.enableDepth();
            GlStateManager.depthMask(true);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (bindCosmeticTexture(cosmeticDefinition, minecraft, System.currentTimeMillis())) {
                CosmeticObjModelRenderer.render(model);
            }
        } finally {
            GlStateManager.depthMask(depthMask);
            if (depthEnabled) GlStateManager.enableDepth();
            else GlStateManager.disableDepth();
            GlStateManager.tryBlendFuncSeparate(blendSrcRgb, blendDstRgb, blendSrcAlpha, blendDstAlpha);
            restoreCapability(GL11.GL_BLEND, blendEnabled);
            restoreCapability(GL11.GL_CULL_FACE, cullEnabled);
            restoreCapability(GL11.GL_TEXTURE_2D, textureEnabled);
            GlStateManager.color(red, green, blue, alpha);
            GlStateManager.popMatrix();
        }
    }


    /**
     * Decodes one external animation frame at a time on a background worker, then
     * creates and registers its OpenGL texture on the Minecraft client thread.
     * PNG file decoding must not run inside ClientTickEvent: doing so stalls every
     * in-game screen, including the mod's level menu.
     */
    private void preloadNextActiveCapeAnimationFrame(final Minecraft minecraft) {
        if (minecraft == null || minecraft.theWorld == null) return;
        Set<String> activeCapeIds = new HashSet<String>();
        CosmeticPlayerData currentData = playerData;
        if (currentData != null) {
            String localCapeId = currentData.getEquippedId(CosmeticType.CAPE);
            if (localCapeId != null) activeCapeIds.add(localCapeId);
        }
        activeCapeIds.addAll(remoteEquippedCapes.values());
        for (final String cosmeticId : activeCapeIds) {
            CosmeticDefinition active = registry.get(cosmeticId);
            if (active == null || !active.hasAnimation()) continue;
            List<String> frames = active.getAnimation().getFrameTextureResources();
            String key = active.getId();
            int nextIndex = animationPreloadIndexes.containsKey(key)
                    ? animationPreloadIndexes.get(key)
                    : active.getAnimation().getFrameIndex(System.currentTimeMillis());
            if (nextIndex >= frames.size()) nextIndex = 0;
            final String frameResource = frames.get(nextIndex);
            if (externalTextureCache.containsKey(frameResource)) {
                animationPreloadIndexes.put(key, nextIndex + 1);
                continue;
            }
            if (animationPreloadPending.contains(frameResource)) return;
            final File externalTexture = CosmeticExternalAssets.getAssetFile(frameResource);
            if (externalTexture == null) {
                animationPreloadIndexes.put(key, nextIndex + 1);
                continue;
            }

            animationPreloadPending.add(frameResource);
            animationImageLoader.execute(new Runnable() {
                @Override
                public void run() {
                    final java.awt.image.BufferedImage image;
                    try {
                        image = ImageIO.read(externalTexture);
                        if (image == null) {
                            throw new IOException("Unsupported external cosmetic image: " + externalTexture);
                        }
                    } catch (final IOException exception) {
                        minecraft.addScheduledTask(new Runnable() {
                            @Override
                            public void run() {
                                animationPreloadPending.remove(frameResource);
                                advanceAnimationPreloadIndex(cosmeticId, frameResource);
                                System.err.println("[AlphaClient] Could not decode animation frame "
                                        + frameResource + ": " + exception.getMessage());
                            }
                        });
                        return;
                    }

                    minecraft.addScheduledTask(new Runnable() {
                        @Override
                        public void run() {
                            try {
                                if (!externalTextureCache.containsKey(frameResource)) {
                                    DynamicTexture dynamicTexture = new DynamicTexture(image);
                                    ResourceLocation location = minecraft.getTextureManager().getDynamicTextureLocation(
                                            "alphaclient_external_cosmetic_"
                                                    + frameResource.replaceAll("[^a-zA-Z0-9_]", "_"),
                                            dynamicTexture);
                                    externalTextureCache.put(frameResource, location);
                                }
                            } finally {
                                animationPreloadPending.remove(frameResource);
                                advanceAnimationPreloadIndex(cosmeticId, frameResource);
                            }
                        }
                    });
                }
            });
            // Keep only one frame decode/upload in flight at a time.
            return;
        }
    }

    private void advanceAnimationPreloadIndex(String cosmeticId, String frameResource) {
        CosmeticDefinition definition = registry.get(cosmeticId);
        if (definition == null || !definition.hasAnimation()) return;
        List<String> frames = definition.getAnimation().getFrameTextureResources();
        int nextIndex = animationPreloadIndexes.containsKey(cosmeticId)
                ? animationPreloadIndexes.get(cosmeticId) : 0;
        if (nextIndex < frames.size() && frameResource.equals(frames.get(nextIndex))) {
            animationPreloadIndexes.put(cosmeticId, nextIndex + 1);
        }
    }

    /**
     * Binds the static texture or the current PNG frame of an animated cosmetic.
     * Every cape uses the same external PNG texture path.
     */
    private boolean bindCosmeticTexture(CosmeticDefinition definition, Minecraft minecraft, long now) {
        String textureResource = definition.getTextureResource(now);
        if (textureResource == null) return false;
        File externalTexture = CosmeticExternalAssets.getAssetFile(textureResource);
        if (externalTexture == null) {
            try {
                ResourceLocation localResource = new ResourceLocation(textureResource);
                // Confirm the resource exists before binding it; otherwise Minecraft binds
                // its pink/black missing-texture image as if it were a valid cape texture.
                minecraft.getResourceManager().getResource(localResource);
                minecraft.getTextureManager().bindTexture(localResource);
                missingTextureWarnings.remove(textureResource);
                return true;
            } catch (IOException | RuntimeException exception) {
                if (missingTextureWarnings.add(textureResource)) {
                    System.err.println("[AlphaClient] Cosmetic texture is not available in the shared cache, "
                            + "account cache, or local resources: " + textureResource);
                }
                return false;
            }
        }
        ResourceLocation cachedTexture = externalTextureCache.get(textureResource);
        if (cachedTexture == null) {
            // Animated external frames are decoded by the background preload worker.
            // Never fall back to ImageIO.read() from a render call, because that would
            // block the game thread while an in-game menu is being displayed.
            if (definition.hasAnimation()) return false;
            try {
                java.awt.image.BufferedImage image = ImageIO.read(externalTexture);
                if (image == null) throw new IOException("Unsupported external cosmetic image: " + externalTexture);
                DynamicTexture dynamicTexture = new DynamicTexture(image);
                cachedTexture = minecraft.getTextureManager().getDynamicTextureLocation(
                        "alphaclient_external_cosmetic_" + textureResource.replaceAll("[^a-zA-Z0-9_]", "_"),
                        dynamicTexture);
                externalTextureCache.put(textureResource, cachedTexture);
                missingTextureWarnings.remove(textureResource);
            } catch (IOException exception) {
                System.err.println("[AlphaClient] Could not load external cosmetic texture "
                        + externalTexture + ": " + exception.getMessage());
                return false;
            }
        }
        minecraft.getTextureManager().bindTexture(cachedTexture);
        return true;
    }

    private static void restoreCapability(int capability, boolean enabled) {
        switch (capability) {
            case GL11.GL_BLEND:
                if (enabled) GlStateManager.enableBlend();
                else GlStateManager.disableBlend();
                break;
            case GL11.GL_CULL_FACE:
                if (enabled) GlStateManager.enableCull();
                else GlStateManager.disableCull();
                break;
            case GL11.GL_TEXTURE_2D:
                if (enabled) GlStateManager.enableTexture2D();
                else GlStateManager.disableTexture2D();
                break;
            default:
                throw new IllegalArgumentException("Unsupported OpenGL capability: " + capability);
        }
    }
}
