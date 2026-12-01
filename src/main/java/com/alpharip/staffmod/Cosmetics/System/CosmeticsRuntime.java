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

/**
 * Loads the bundled cosmetic catalog, refreshes the signed-in account's equipped
 * cosmetics off the render thread, and attaches equipped 3D cosmetics to players.
 *
 * The current account API exposes only the signed-in account's inventory. Until
 * a public Minecraft-UUID-to-Alpha-account lookup exists, this renderer deliberately
 * renders only the local player's equipped cosmetics.
 */
public final class CosmeticsRuntime {
    private static final CosmeticsRuntime INSTANCE = new CosmeticsRuntime();
    private static final ResourceLocation CATALOG =
            new ResourceLocation("alphastaffmod", "cosmetics/catalog.json");
    private static final long ACCOUNT_REFRESH_INTERVAL_MS = 10000L;
    private static final FloatBuffer COLOR_BUFFER = org.lwjgl.BufferUtils.createFloatBuffer(16);

    private volatile CosmeticRegistry registry = new CosmeticRegistry();
    private volatile CosmeticPlayerData playerData;
    private volatile String loadedAccountId;
    private volatile boolean loadingAccount;
    private volatile long lastAccountRefresh;
    private volatile CosmeticDefinition guiPreviewDefinition;
    private volatile boolean guiPreviewRendering;
    private final Map<String, CosmeticObjModel> modelCache = new HashMap<String, CosmeticObjModel>();
    private final Set<String> failedModels = new HashSet<String>();
    private final Set<String> failedAnimationPacks = new HashSet<String>();
    private final Map<String, ResourceLocation> externalTextureCache = new HashMap<String, ResourceLocation>();
    private CosmeticPackedAnimationTexture activeAnimationPack;
    private String activeAnimationPackKey;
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

    /** Loads the bundled catalog immediately, then replaces it with the external catalog when its cache is ready. */
    public void initialize() {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.getResourceManager() == null) {
            System.err.println("[AlphaClient] Cosmetics could not access the Minecraft resource manager.");
            return;
        }

        try {
            registry = CosmeticCatalogLoader.load(CATALOG, minecraft.getResourceManager());
            registerBuiltInEmotes(registry);
            System.out.println("[AlphaClient] Loaded " + registry.size() + " bundled cosmetic definitions.");
        } catch (IOException exception) {
            registry = new CosmeticRegistry();
            registerBuiltInEmotes(registry);
            System.err.println("[AlphaClient] Could not load bundled cosmetics catalog: " + exception.getMessage());
        }

        final Minecraft client = minecraft;
        Thread externalLoader = new Thread(new Runnable() {
            @Override
            public void run() {
                if (!CosmeticExternalAssets.downloadCatalogAndAssets(client)) return;
                try {
                    CosmeticRegistry externalRegistry =
                            CosmeticCatalogLoader.load(CosmeticExternalAssets.getCatalogFile());
                    registerBuiltInEmotes(externalRegistry);
                    registry = externalRegistry;
                    loadedAccountId = null;
                    playerData = null;
                    lastAccountRefresh = 0L;
                    System.out.println("[AlphaClient] Activated " + registry.size()
                            + " externally loaded cosmetic definitions.");
                } catch (IOException exception) {
                    System.err.println("[AlphaClient] External cosmetic catalog was rejected; bundled cosmetics remain active: "
                            + exception.getMessage());
                }
            }
        }, "AlphaClient-ExternalCosmetics");
        externalLoader.setDaemon(true);
        externalLoader.start();

        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(this);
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
            loadedAccountId = null;
            playerData = null;
            lastAccountRefresh = 0L;
            return;
        }

        if (!currentAccountId.equals(loadedAccountId)) {
            loadedAccountId = currentAccountId;
            playerData = null;
            lastAccountRefresh = 0L;
        }

        long now = System.currentTimeMillis();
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
                        CosmeticExternalAssets.downloadOwnedAssets(
                                Minecraft.getMinecraft(), requestedAccountId, loaded.getOwnedCosmeticIds());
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
     * Install the custom cape as a normal player render layer. This makes the
     * same attachment path run for both the live player and the isolated GUI clone.
     */
    @SubscribeEvent
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
        if (event == null || event.renderer == null) return;
        RenderPlayer renderer = event.renderer;

        // LayerCape is a normal player render layer; Specials.Pre does not disable it.
        // Wrap it in place so only the local player's vanilla cape is skipped while
        // an Alpha cape is active. Other players keep their normal Minecraft capes.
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
            boolean isLocalPlayer = minecraft != null && minecraft.thePlayer != null
                    && player != null
                    && minecraft.thePlayer.getUniqueID().equals(player.getUniqueID());
            CosmeticDefinition activeCape = isLocalPlayer ? getActiveCape(minecraft) : null;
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
        if (!minecraft.thePlayer.getUniqueID().equals(player.getUniqueID()) || player.isInvisible()) return;

        CosmeticDefinition definition = getActiveCape(minecraft);
        if (definition != null && definition.has3DModel()) event.renderCape = false;
    }

    private CosmeticDefinition getActiveCape(Minecraft minecraft) {
        if (guiPreviewRendering) return guiPreviewDefinition;
        if (minecraft == null || minecraft.theWorld == null
                || minecraft.gameSettings.thirdPersonView == 0) return null;
        CosmeticPlayerData currentData = playerData;
        if (currentData == null) return null;
        return registry.get(currentData.getEquippedId(CosmeticType.CAPE));
    }

    private void renderCapeLayer(EntityPlayer player, RenderPlayer renderer, float partialTicks) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft == null || minecraft.thePlayer == null || player == null
                || player.isInvisible()
                || !minecraft.thePlayer.getUniqueID().equals(player.getUniqueID())) return;

        CosmeticDefinition definition = getActiveCape(minecraft);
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

            try {
                File externalModel = CosmeticExternalAssets.getAssetFile(resource);
                CosmeticObjModel loaded;
                if (externalModel != null) {
                    try {
                        loaded = CosmeticObjModelLoader.load(externalModel);
                    } catch (IOException externalException) {
                        System.err.println("[AlphaClient] External cosmetic model failed; using bundled model: "
                                + externalException.getMessage());
                        loaded = CosmeticObjModelLoader.load(resource, minecraft.getResourceManager());
                    }
                } else {
                    loaded = CosmeticObjModelLoader.load(resource, minecraft.getResourceManager());
                }
                modelCache.put(resource, loaded);
                return loaded;
            } catch (IOException exception) {
                failedModels.add(resource);
                System.err.println("[AlphaClient] Could not load cosmetic model " + resource
                        + ": " + exception.getMessage());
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
     * Binds a static/legacy frame texture or decodes the requested frame from a packed animation.
     * Only the currently rendered packed cape is retained in memory.
     */
    private boolean bindCosmeticTexture(CosmeticDefinition definition, Minecraft minecraft, long now) {
        CosmeticAnimationDefinition animation = definition.getAnimation();
        if (animation != null && animation.isPackedAnimation()) {
            String packResource = animation.getPackedResource();
            if (!packResource.equals(activeAnimationPackKey)) {
                clearActiveAnimationPack(minecraft);
                activeAnimationPackKey = packResource;
                if (!failedAnimationPacks.contains(packResource)) {
                    try {
                        File externalPack = CosmeticExternalAssets.getAssetFile(packResource);
                        activeAnimationPack = externalPack != null
                                ? new CosmeticPackedAnimationTexture(externalPack, animation.getFrameCount(),
                                        minecraft.getTextureManager())
                                : new CosmeticPackedAnimationTexture(packResource, animation.getFrameCount(),
                                        minecraft.getResourceManager(), minecraft.getTextureManager());
                    } catch (IOException exception) {
                        File externalPackFallback = CosmeticExternalAssets.getAssetFile(packResource);
                        if (externalPackFallback != null) {
                            try {
                                activeAnimationPack = new CosmeticPackedAnimationTexture(
                                        packResource, animation.getFrameCount(), minecraft.getResourceManager(),
                                        minecraft.getTextureManager());
                            } catch (IOException bundledException) {
                                failedAnimationPacks.add(packResource);
                                System.err.println("[AlphaClient] Could not load external or bundled cape animation pack "
                                        + packResource + ": " + bundledException.getMessage());
                            }
                        } else {
                            failedAnimationPacks.add(packResource);
                            System.err.println("[AlphaClient] Could not load cape animation pack "
                                    + packResource + ": " + exception.getMessage());
                        }
                    }
                }
            }
            if (activeAnimationPack == null) return false;
            return activeAnimationPack.bindFrame(
                    animation.getFrameIndex(now), minecraft.getTextureManager());
        }

        clearActiveAnimationPack(minecraft);
        String textureResource = definition.getTextureResource(now);
        if (textureResource == null) return false;
        File externalTexture = CosmeticExternalAssets.getAssetFile(textureResource);
        if (externalTexture != null) {
            ResourceLocation cachedTexture = externalTextureCache.get(textureResource);
            if (cachedTexture == null) {
                try {
                    java.awt.image.BufferedImage image = ImageIO.read(externalTexture);
                    if (image == null) throw new IOException("Unsupported external cosmetic image: " + externalTexture);
                    DynamicTexture dynamicTexture = new DynamicTexture(image);
                    cachedTexture = minecraft.getTextureManager().getDynamicTextureLocation(
                            "alphaclient_external_cosmetic_" + textureResource.replaceAll("[^a-zA-Z0-9_]", "_"),
                            dynamicTexture);
                    externalTextureCache.put(textureResource, cachedTexture);
                } catch (IOException exception) {
                    System.err.println("[AlphaClient] Could not load external cosmetic texture "
                            + externalTexture + ": " + exception.getMessage());
                    minecraft.getTextureManager().bindTexture(new ResourceLocation(textureResource));
                    return true;
                }
            }
            minecraft.getTextureManager().bindTexture(cachedTexture);
            return true;
        }
        minecraft.getTextureManager().bindTexture(new ResourceLocation(textureResource));
        return true;
    }

    private void clearActiveAnimationPack(Minecraft minecraft) {
        if (activeAnimationPack != null) {
            activeAnimationPack.dispose(minecraft == null ? null : minecraft.getTextureManager());
        }
        activeAnimationPack = null;
        activeAnimationPackKey = null;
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
