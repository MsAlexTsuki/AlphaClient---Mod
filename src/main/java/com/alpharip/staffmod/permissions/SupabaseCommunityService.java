// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.permissions;

import com.alpharip.staffmod.AlphaClans.AlphaClanService;
import com.alpharip.staffmod.gui.AccountSwitchClient;
import com.alpharip.staffmod.hud.AfkTimerHud;
import com.alpharip.staffmod.alphalevelsystem.AlphaLevelMiningTracker;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import net.minecraft.client.Minecraft;
import java.util.UUID;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/**
 * Authenticates against Alpha's Supabase community and keeps the verified
 * rank and module permissions synchronized while Minecraft is running.
 *
 * The password is never saved. A Supabase refresh token is stored in the
 * local AlphaClient config so the player does not need to sign in every launch.
 */
public final class SupabaseCommunityService {
    private static final String SUPABASE_URL = "https://lescvpixttmmbnaluidd.supabase.co";
    private static final String PUBLISHABLE_KEY = "sb_publishable_DEeIl6IL4mPXiEx6SaJ3EQ_OvNhEPP8";
    private static final long SYNC_INTERVAL_SECONDS = 15L;
    private static final long REFRESH_EARLY_SECONDS = 90L;

    private static volatile String accessToken;
    private static volatile String refreshToken;
    private static volatile boolean launcherSessionActive;
    private static volatile String signedInUserId;
    // A unique runtime session lets one Alpha account publish several Minecraft UUIDs
    // without treating any UUID as the permanent owner of the Alpha rank.
    private static volatile String publicBadgeSessionId;
    private static volatile long accessTokenExpiresAt;
    private static volatile String signedInEmail;
    private static volatile String signedInAlphaName;
    private static volatile String signedInRankLabel;
    private static volatile String signedInRankKey;
    private static volatile boolean signedInFounder;
    private static volatile boolean restoringSession;
    private static volatile String sessionStatus = "Alpha Account has not been signed in on this installation.";
    private static ScheduledExecutorService syncExecutor;
    private static volatile boolean prestigeShutdownHookRegistered;
    private static volatile String lastAlphaLevelRewardClaimAccountId;
    private static volatile long lastAlphaLevelRewardClaimAt;

    private SupabaseCommunityService() {
    }

    /** Starts restore and live rank/permission synchronization once per client process. */
    public static synchronized void start() {
        if (syncExecutor != null && !syncExecutor.isShutdown()) return;
        if (!prestigeShutdownHookRegistered) {
            Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
                @Override public void run() {
                    try { if (accessToken != null) pixelGardenPrestigeHeartbeat(); }
                    catch (Exception exception) { System.err.println("[AlphaClient] Final Prestige heartbeat failed: " + exception.getMessage()); }
                }
            }, "AlphaClient-PrestigeShutdownHeartbeat"));
            prestigeShutdownHookRegistered = true;
        }
        syncExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "AlphaClient-CommunitySync");
                thread.setDaemon(true);
                return thread;
            }
        });
        syncExecutor.execute(new Runnable() {
            @Override public void run() {
                restoringSession = true;
                try {
                    AccountSwitchClient.AlphaAccountSession launcherSession = null;
                    try {
                        launcherSession = AccountSwitchClient.getLauncherAlphaSession();
                    } catch (Exception bridgeError) {
                        if (!AccountSwitchClient.isLauncherBridgeConfigured()) throw bridgeError;
                        launcherSessionActive = true;
                        sessionStatus = "Waiting for Alpha Launcher authentication bridge...";
                        System.err.println("[AlphaClient] Alpha Launcher authentication bridge is not ready yet: "
                                + bridgeError.getMessage());
                    }
                    if (launcherSession != null) {
                        refreshToken = null;
                        launcherSessionActive = true;
                        accessToken = launcherSession.getAccessToken();
                        accessTokenExpiresAt = launcherSession.getExpiresAt();
                        signedInUserId = launcherSession.getUserId();
                        publicBadgeSessionId = UUID.randomUUID().toString();
                        signedInEmail = launcherSession.getEmail();
                        signedInAlphaName = launcherSession.getAlphaName();
                        sessionStatus = "Restoring Alpha Account session from Alpha Launcher...";
                    } else if (!launcherSessionActive) {
                        loadSavedRefreshToken();
                    }
                    try {
                        synchronizeGlobalEasterEggSettings();
                    } catch (Exception settingsError) {
                        System.err.println("[AlphaClient] Global Easter Egg settings could not be loaded: " + settingsError.getMessage());
                    }
                    if (launcherSessionActive && accessToken != null) {
                        synchronizeVerifiedAccount();
                        pixelGardenPrestigeBeginSession();
                        pollRemoteEasterEggActivation();
                        sessionStatus = "Alpha Account session restored from Alpha Launcher.";
                    } else if (refreshToken != null) {
                        sessionStatus = "Restoring saved Alpha Account session...";
                        refreshSessionToken();
                        synchronizeVerifiedAccount();
                        pixelGardenPrestigeBeginSession();
                        pollRemoteEasterEggActivation();
                        sessionStatus = "Alpha Account session restored.";
                    } else {
                        sessionStatus = "No saved Alpha Account session. Sign in once to save this account.";
                    }
                } catch (Exception exception) {
                    sessionStatus = "Session restore failed: " + (exception.getMessage() == null ? "unknown error" : exception.getMessage());
                    System.err.println("[AlphaClient] Could not restore Alpha Account session: "
                            + exception.getMessage());
                    // Keep the refresh token for a later retry if this was a network failure.
                    if (accessToken == null) PermissionService.clearVerifiedOnlineRank();
                } finally {
                    restoringSession = false;
                }
            }
        });
        syncExecutor.scheduleWithFixedDelay(new Runnable() {
            @Override public void run() {
                if (launcherSessionActive) {
                    try {
                        synchronized (SupabaseCommunityService.class) {
                            AccountSwitchClient.AlphaAccountSession latest =
                                    AccountSwitchClient.getLauncherAlphaSession();
                            if (latest == null) {
                                clearInMemorySession();
                                launcherSessionActive = false;
                                PermissionService.clearVerifiedOnlineRank();
                                sessionStatus = "Alpha Launcher Alpha Account session ended.";
                                return;
                            }
                            if (signedInUserId == null || !signedInUserId.equals(latest.getUserId())) {
                                publicBadgeSessionId = UUID.randomUUID().toString();
                            }
                            accessToken = latest.getAccessToken();
                            accessTokenExpiresAt = latest.getExpiresAt();
                            signedInUserId = latest.getUserId();
                            signedInEmail = latest.getEmail();
                            signedInAlphaName = latest.getAlphaName();
                            synchronizeVerifiedAccount();
                            synchronizeGlobalEasterEggSettings();
                            pixelGardenPrestigeHeartbeat();
                            pollRemoteEasterEggActivation();
                        }
                    } catch (Exception exception) {
                        System.err.println("[AlphaClient] Launcher Alpha Account sync failed; will retry: " + exception.getMessage());
                    }
                    return;
                }
                if (refreshToken == null) {
                    try {
                        synchronizeGlobalEasterEggSettings();
                    } catch (Exception settingsError) {
                        System.err.println("[AlphaClient] Global Easter Egg settings sync failed; will retry: " + settingsError.getMessage());
                    }
                    return;
                }
                try {
                    synchronized (SupabaseCommunityService.class) {
                        if (accessToken == null || accessTokenExpiresAt <=
                                (System.currentTimeMillis() / 1000L) + REFRESH_EARLY_SECONDS) {
                            refreshSessionToken();
                        }
                        synchronizeVerifiedAccount();
                        synchronizeGlobalEasterEggSettings();
                        pixelGardenPrestigeHeartbeat();
                        pollRemoteEasterEggActivation();
                    }
                } catch (Exception exception) {
                    System.err.println("[AlphaClient] Community sync failed; will retry: "
                            + exception.getMessage());
                    if (accessToken == null) PermissionService.clearVerifiedOnlineRank();
                }
            }
        }, SYNC_INTERVAL_SECONDS, SYNC_INTERVAL_SECONDS, TimeUnit.SECONDS);
    }

    public static boolean isRestoringSession() {
        return restoringSession;
    }

    public static String getSessionStatus() {
        return sessionStatus;
    }

    /** Returns the authenticated Supabase user ID used as the stable Alpha Account identity. */
    public static String getSignedInUserId() {
        return signedInUserId;
    }

    /** Returns the in-memory access token to authenticated AlphaClient service adapters. */
    public static String getAccessToken() {
        return accessToken;
    }

    /** Reads the signed-in Alpha Account's XP and the public level/reward catalogue. */
    public static synchronized JsonObject getMyAlphaLevelOverview(String expectedUserId) throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || token.trim().isEmpty() || userId == null || userId.trim().isEmpty())
            throw new IllegalStateException("Sign in to your Alpha Account to view Alpha Level.");
        if (expectedUserId == null || !expectedUserId.equals(userId))
            throw new IllegalStateException("The active Alpha Account changed. Refresh the Alpha Level view.");
        String encodedUserId = java.net.URLEncoder.encode(userId, "UTF-8");
        JsonArray profiles = requestArray("GET", "/rest/v1/alpha_level_profiles?select=total_xp&user_id=eq." + encodedUserId + "&limit=1", token);
        JsonArray levels = requestArray("GET", "/rest/v1/alpha_level_levels?select=level,level_id&order=level.asc", token);
        JsonArray curve = requestArray("GET", "/rest/v1/alpha_level_curve?select=level,xp_required&order=level.asc", token);
        JsonArray rewards = requestArray("GET", "/rest/v1/alpha_level_rewards?select=level,reward_id&order=level.asc,reward_id.asc", token);
        long totalXp = 0L;
        if (profiles.size() > 0 && profiles.get(0).isJsonObject()) {
            JsonElement value = profiles.get(0).getAsJsonObject().get("total_xp");
            if (value != null && !value.isJsonNull()) totalXp = value.getAsLong();
        }
        JsonObject result = new JsonObject();
        result.addProperty("total_xp", totalXp);
        result.add("levels", levels);
        result.add("curve", curve);
        result.add("rewards", rewards);
        return result;
    }

    /** Executes Founder-protected Alpha Level account/XP administration through Supabase RPC. */
    public static synchronized JsonObject executeAlphaLevelAdmin(String action, String account,
            Integer level, Long amount, String rewardId, String levelId) throws Exception {
        String token = requireAlphaLevelFounderSession();
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        if (account != null) payload.addProperty("p_account", account);
        if (level != null) payload.addProperty("p_level", level.intValue());
        if (amount != null) payload.addProperty("p_amount", amount.longValue());
        if (rewardId != null) payload.addProperty("p_reward_id", rewardId);
        if (levelId != null) payload.addProperty("p_level_id", levelId);
        return requestJson("POST", "/rest/v1/rpc/alpha_level_admin", token, payload.toString());
    }

    /** Executes Founder-protected AlphaCoins wallet administration through Supabase RPC. */
    public static synchronized JsonObject executeAlphaCoinsAdmin(String action, String account,
            Long amount, String reason, String requestId) throws Exception {
        String token = requireAlphaLevelFounderSession();
        if (!PermissionService.hasCommandPermission("command.alphacoins", false)) {
            throw new SecurityException("The AlphaCoins terminal permission is not enabled for this account.");
        }
        if (action == null || !action.matches("givecoins|takecoins|giveaway")) {
            throw new IllegalArgumentException("Unsupported AlphaCoins administration action.");
        }
        if (account == null || account.trim().isEmpty()) {
            throw new IllegalArgumentException("Alpha Account is required.");
        }
        if (amount == null || amount.longValue() <= 0L) {
            throw new IllegalArgumentException("AlphaCoins amount must be positive.");
        }
        if (requestId == null || !requestId.matches("[0-9a-fA-F-]{36}")) {
            throw new IllegalArgumentException("Invalid AlphaCoins request ID.");
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        payload.addProperty("p_account", account.trim());
        payload.addProperty("p_amount", amount.longValue());
        payload.addProperty("p_request_id", requestId);
        if (reason != null) payload.addProperty("p_reason", reason.trim());
        else payload.add("p_reason", com.google.gson.JsonNull.INSTANCE);
        return requestJson("POST", "/rest/v1/rpc/alpha_coins_admin", token, payload.toString());
    }

    /** Loads the enabled, non-Founder AlphaPerms module IDs available as level rewards. */
    public static synchronized JsonObject getAlphaLevelRewardableModules() throws Exception {
        String token = requireAlphaLevelFounderSession();
        return requestJson("POST", "/rest/v1/rpc/alpha_level_rewardable_modules", token, "{}");
    }

    /** Executes Founder-protected Alpha Level catalogue administration through Supabase RPC. */
    public static synchronized JsonObject executeAlphaLevelCatalog(String action, int level,
            String rewardId, String levelId) throws Exception {
        String token = requireAlphaLevelFounderSession();
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        payload.addProperty("p_level", level);
        if (rewardId != null) payload.addProperty("p_reward_id", rewardId);
        if (levelId != null) payload.addProperty("p_level_id", levelId);
        return requestJson("POST", "/rest/v1/rpc/alpha_level_admin_catalog", token, payload.toString());
    }

    /** Saves the XP requirement for advancing from one level to the next. */
    public static synchronized JsonObject executeAlphaLevelSetXpRequirement(int level, long xpRequired) throws Exception {
        String token = requireAlphaLevelFounderSession();
        if (level < 1) throw new IllegalArgumentException("Level must be at least 1.");
        if (xpRequired <= 0L) throw new IllegalArgumentException("XP requirement must be positive.");
        JsonObject payload = new JsonObject();
        payload.addProperty("p_level", level);
        payload.addProperty("p_xp_required", xpRequired);
        return requestJson("POST", "/rest/v1/rpc/alpha_level_set_xp_requirement", token, payload.toString());
    }

    private static String requireAlphaLevelFounderSession() {
        if (accessToken == null || accessToken.trim().isEmpty()
                || signedInUserId == null || signedInUserId.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Founder Alpha Account to use the Alpha Level terminal.");
        }
        if (!isSignedInFounder()) {
            throw new IllegalStateException("Founder authorization required.");
        }
        return accessToken;
    }

    /** True only when the authenticated Alpha Account has a verified Founder assignment. */
    public static boolean isSignedInFounder() {
        if (accessToken == null || accessToken.trim().isEmpty()
                || !PermissionService.isOnlineRankVerified()) return false;
        Set<PermissionService.Rank> verifiedRanks = PermissionService.getVerifiedOnlineRanks();
        return verifiedRanks != null && verifiedRanks.contains(PermissionService.Rank.FOUNDER);
    }

    /** Loads the signed-in Alpha Account's cosmetic ownership. Ownership grants are server-managed. */
    public static synchronized JsonArray getMyCosmeticOwnership(String expectedUserId) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        String userId = signedInUserId;
        String path = "/rest/v1/cosmetic_ownership?select=cosmetic_id,acquired_at&user_id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8") + "&order=acquired_at.asc";
        return requestArray("GET", path, token);
    }

    /** Loads only Cape Vault entries currently published as Live in the Store. */
    public static synchronized JsonArray getLiveCapeCatalog(String expectedUserId) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        return requestArray("GET",
                "/rest/v1/capes?select=id,name,asset_path,frames,frame_ms,store_item_id&status=eq.Live&order=added.desc",
                token);
    }

    /** Downloads one private Cape Vault PNG using the active Alpha Account session. */
    public static synchronized byte[] downloadLiveCapeAsset(String expectedUserId, String objectPath) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        if (objectPath == null || objectPath.trim().isEmpty()
                || objectPath.startsWith("/") || objectPath.indexOf('\\') >= 0) {
            throw new IllegalArgumentException("Invalid Cape Vault asset path.");
        }

        String[] parts = objectPath.split("/", -1);
        StringBuilder encodedPath = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty() || ".".equals(part) || "..".equals(part)
                    || !part.matches("[A-Za-z0-9._-]+")) {
                throw new IllegalArgumentException("Invalid Cape Vault asset path.");
            }
            if (encodedPath.length() > 0) encodedPath.append('/');
            encodedPath.append(java.net.URLEncoder.encode(part, "UTF-8").replace("+", "%20"));
        }

        HttpURLConnection connection = open("GET",
                "/storage/v1/object/authenticated/capes/" + encodedPath, token);
        connection.setRequestProperty("Accept", "image/png");
        try {
            int code = connection.getResponseCode();
            if (code != HttpURLConnection.HTTP_OK) {
                String detail = readResponse(connection);
                throw new IllegalStateException("Cape Vault asset download failed (HTTP " + code + "): " + detail);
            }
            long declaredLength = connection.getContentLengthLong();
            if (declaredLength > 50L * 1024L * 1024L) {
                throw new IllegalStateException("Cape Vault asset exceeds the 50 MB limit.");
            }
            try (InputStream input = connection.getInputStream();
                 ByteArrayOutputStream output = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[16384];
                int read;
                long total = 0L;
                while ((read = input.read(buffer)) != -1) {
                    total += read;
                    if (total > 50L * 1024L * 1024L) {
                        throw new IllegalStateException("Cape Vault asset exceeds the 50 MB limit.");
                    }
                    output.write(buffer, 0, read);
                }
                return output.toByteArray();
            }
        } finally {
            connection.disconnect();
        }
    }

    /** Loads the equipped cosmetic slots for the signed-in Alpha Account. */
    public static synchronized JsonArray getMyEquippedCosmetics(String expectedUserId) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        String userId = signedInUserId;
        String path = "/rest/v1/cosmetic_equipped?select=cosmetic_type,cosmetic_id,updated_at&user_id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8");
        return requestArray("GET", path, token);
    }

    /**
     * Reads the currently equipped public cape for the supplied Minecraft players.
     * The database RPC only returns active AlphaClient sessions and never exposes ownership data.
     */
    public static JsonArray getActivePlayerCapes(Set<String> minecraftUuids) throws Exception {
        // Cape selections are public display data. An AlphaClient viewer does not
        // need to sign in merely to see another active AlphaClient player's cape.
        String token = signedInUserId == null ? null : accessToken;
        JsonArray targetUuids = new JsonArray();
        if (minecraftUuids == null || minecraftUuids.isEmpty()) return new JsonArray();
        if (minecraftUuids.size() > 128) {
            throw new IllegalArgumentException("Too many Minecraft player UUIDs were requested.");
        }
        for (String value : minecraftUuids) {
            if (value == null || value.trim().isEmpty()) continue;
            try {
                targetUuids.add(new JsonPrimitive(UUID.fromString(value.trim()).toString()));
            } catch (IllegalArgumentException invalidUuid) {
                throw new IllegalArgumentException("Invalid Minecraft player UUID: " + value, invalidUuid);
            }
        }
        if (targetUuids.size() == 0) return new JsonArray();

        JsonObject payload = new JsonObject();
        payload.add("target_uuids", targetUuids);
        return requestArray("POST", "/rest/v1/rpc/get_active_player_capes", token, payload.toString());
    }

    /** Equips an owned cosmetic or a cosmetic granted by the verified Founder entitlement. Database RLS enforces this rule. */
    public static synchronized void equipMyCosmetic(String expectedUserId, String cosmeticType, String cosmeticId) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        String userId = signedInUserId;
        if (!isValidCosmeticType(cosmeticType)) throw new IllegalArgumentException("Invalid cosmetic type.");
        if (cosmeticId == null || !cosmeticId.trim().matches("[a-zA-Z0-9._-]{1,100}")) {
            throw new IllegalArgumentException("Invalid cosmetic ID.");
        }

        JsonObject body = new JsonObject();
        body.addProperty("user_id", userId);
        body.addProperty("cosmetic_type", cosmeticType);
        body.addProperty("cosmetic_id", cosmeticId.trim().toLowerCase(java.util.Locale.ROOT));
        body.addProperty("updated_at", java.time.Instant.now().toString());

        HttpURLConnection connection = open("POST",
                "/rest/v1/cosmetic_equipped?on_conflict=user_id,cosmetic_type&select=user_id,cosmetic_type,cosmetic_id",
                token);
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Prefer", "resolution=merge-duplicates,return=representation");
        byte[] bytes = body.toString().getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        String response = readResponse(connection);
        JsonElement parsed = new JsonParser().parse(response);
        if (!parsed.isJsonArray() || parsed.getAsJsonArray().size() == 0) {
            throw new IllegalStateException("Cosmetic was not equipped. Verify that this Alpha Account owns it.");
        }
    }

    /** Unequips one cosmetic slot for the signed-in Alpha Account. */
    public static synchronized void unequipMyCosmetic(String expectedUserId, String cosmeticType) throws Exception {
        String token = requireCosmeticSession(expectedUserId);
        String userId = signedInUserId;
        if (!isValidCosmeticType(cosmeticType)) throw new IllegalArgumentException("Invalid cosmetic type.");
        String path = "/rest/v1/cosmetic_equipped?user_id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8")
                + "&cosmetic_type=eq." + java.net.URLEncoder.encode(cosmeticType, "UTF-8")
                + "&select=user_id";
        HttpURLConnection connection = open("DELETE", path, token);
        connection.setRequestProperty("Prefer", "return=representation");
        readResponse(connection);
    }

    private static String requireCosmeticSession(String expectedUserId) {
        if (accessToken == null || accessToken.trim().isEmpty()
                || signedInUserId == null || signedInUserId.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account to use Cosmetics.");
        }
        if (expectedUserId == null || !expectedUserId.equals(signedInUserId)) {
            throw new IllegalStateException("The active Alpha Account changed. Reload the Cosmetics profile.");
        }
        return accessToken;
    }

    private static boolean isValidCosmeticType(String cosmeticType) {
        if (cosmeticType == null) return false;
        return "CAPE".equals(cosmeticType) || "WINGS".equals(cosmeticType)
                || "HAT".equals(cosmeticType) || "PARTICLE".equals(cosmeticType)
                || "AURA".equals(cosmeticType) || "TRAIL".equals(cosmeticType)
                || "EMOTE".equals(cosmeticType);
    }

    public static synchronized void signIn(String email, String password) throws Exception {
        if (restoringSession) {
            throw new IllegalStateException("Restoring your saved Alpha Account session. Please wait a moment.");
        }
        if (accessToken != null) {
            throw new IllegalStateException("Already signed in to an Alpha community account. Sign out before switching accounts.");
        }
        clearInMemorySession();
        PermissionService.clearVerifiedOnlineRank();
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Enter your Alpha community email and password.");
        }

        JsonObject payload = new JsonObject();
        payload.addProperty("email", email.trim());
        payload.addProperty("password", password);
        JsonObject auth = requestJson("POST", "/auth/v1/token?grant_type=password", null, payload.toString());

        String token = getString(auth, "access_token");
        String nextRefreshToken = getString(auth, "refresh_token");
        JsonObject user = auth.has("user") && auth.get("user").isJsonObject()
                ? auth.getAsJsonObject("user") : null;
        String userId = user == null ? null : getString(user, "id");
        if (token == null || nextRefreshToken == null || userId == null) {
            throw new IllegalStateException("Supabase did not return a complete authenticated session.");
        }

        accessToken = token;
        refreshToken = nextRefreshToken;
        signedInUserId = userId;
        publicBadgeSessionId = UUID.randomUUID().toString();
        accessTokenExpiresAt = (System.currentTimeMillis() / 1000L) + Math.max(60L, getLong(auth, "expires_in", 3600L));
        signedInEmail = email.trim();
        signedInAlphaName = resolveAlphaName(user, signedInEmail);
        sessionStatus = "Signed in. Saving Alpha Account session...";
        persistRefreshToken();
        synchronizeVerifiedAccount();
        pixelGardenPrestigeBeginSession();
        try {
            JsonObject event = new JsonObject();
            event.addProperty("event", "login");
            event.addProperty("details", "AlphaClient community session started");
            recordStaffModuleActivity("staff_presence", "action_performed", "session_login", getSignedInAlphaName(), event);
        } catch (Exception activityException) {
            System.err.println("[AlphaClient] Login activity was not recorded: " + activityException.getMessage());
        }
        sessionStatus = "Signed in as " + getSignedInAlphaName() + ".";
    }

    /**
     * Restores a session by exchanging the saved refresh token for a fresh access token.
     * Refresh-token rotation is persisted immediately after each successful exchange.
     */
    private static synchronized void refreshSessionToken() throws Exception {
        if (refreshToken == null || refreshToken.trim().isEmpty()) return;
        JsonObject payload = new JsonObject();
        payload.addProperty("refresh_token", refreshToken);
        JsonObject auth = requestJson("POST", "/auth/v1/token?grant_type=refresh_token", null, payload.toString());

        String nextAccessToken = getString(auth, "access_token");
        String nextRefreshToken = getString(auth, "refresh_token");
        JsonObject user = auth.has("user") && auth.get("user").isJsonObject()
                ? auth.getAsJsonObject("user") : null;
        String userId = user == null ? signedInUserId : getString(user, "id");
        String email = user == null ? signedInEmail : getString(user, "email");
        if (nextAccessToken == null || nextRefreshToken == null || userId == null) {
            throw new IllegalStateException("Supabase did not return a refreshed Alpha Account session.");
        }

        accessToken = nextAccessToken;
        refreshToken = nextRefreshToken;
        signedInUserId = userId;
        if (publicBadgeSessionId == null) publicBadgeSessionId = UUID.randomUUID().toString();
        if (email != null) signedInEmail = email;
        if (user != null) signedInAlphaName = resolveAlphaName(user, signedInEmail);
        accessTokenExpiresAt = (System.currentTimeMillis() / 1000L) + Math.max(60L, getLong(auth, "expires_in", 3600L));
        persistRefreshToken();
    }

    /** Fetches the current rank and effective per-module access from authenticated RPCs. */
    private static synchronized void synchronizeVerifiedAccount() throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || userId == null) return;

        String query = "/rest/v1/profiles?select=username,display_name,rank_key,is_founder&id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8") + "&limit=1";
        JsonArray profiles = requestArray("GET", query, token);
        if (profiles.size() == 0 || !profiles.get(0).isJsonObject()) {
            PermissionService.clearVerifiedOnlineRank();
            throw new IllegalStateException("No Alpha community profile is linked to this account.");
        }

        JsonObject profile = profiles.get(0).getAsJsonObject();

        // The community profile is the source of truth for the registered Alpha username.
        // Auth metadata and the locally saved session may contain an older/test name.
        String profileUsername = getString(profile, "username");
        String profileDisplayName = getString(profile, "display_name");
        if (profileUsername != null && !profileUsername.trim().isEmpty()) {
            signedInAlphaName = profileUsername.trim();
        } else if (profileDisplayName != null && !profileDisplayName.trim().isEmpty()) {
            signedInAlphaName = profileDisplayName.trim();
        } else {
            signedInAlphaName = resolveAlphaName(null, signedInEmail);
        }
        persistRefreshToken();

        String rankKey = getString(profile, "rank_key");
        boolean founder = getBoolean(profile, "is_founder");

        // Merge the legacy profile rank with every assigned rank from the rank-management system.
        Set<PermissionService.Rank> assignedRanks = new HashSet<PermissionService.Rank>();
        PermissionService.Rank legacyRank = mapRank(rankKey, false);
        if (legacyRank != PermissionService.Rank.PUBLIC) assignedRanks.add(legacyRank);
        String assignedQuery = "/rest/v1/profile_ranks?select=rank_key&profile_id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8");
        JsonArray rankRows = requestArray("GET", assignedQuery, token);
        for (JsonElement element : rankRows) {
            if (!element.isJsonObject()) continue;
            String assignedKey = getString(element.getAsJsonObject(), "rank_key");
            PermissionService.Rank assignedRank = mapRank(assignedKey, false);
            if (assignedRank != PermissionService.Rank.PUBLIC) assignedRanks.add(assignedRank);
        }
        if (founder) assignedRanks.add(PermissionService.Rank.FOUNDER);
        if (assignedRanks.isEmpty()) assignedRanks.add(PermissionService.Rank.PUBLIC);

        signedInRankKey = rankKey;
        signedInFounder = founder || assignedRanks.contains(PermissionService.Rank.FOUNDER);
        PermissionService.setVerifiedOnlineRanks(assignedRanks);
        // Display only the highest assigned rank; assignedRanks still retains every
        // rank so their permissions can be combined independently.
        signedInRankLabel = formatEffectiveRankLabel(PermissionService.getEffectiveRank(), signedInFounder);

        JsonArray permissionRows = requestArray("POST", "/rest/v1/rpc/get_my_client_mod_permissions", token, "{}");
        Map<String, Boolean> modulePermissions = new HashMap<String, Boolean>();
        for (JsonElement element : permissionRows) {
            if (!element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            String modId = getString(row, "mod_id");
            if (modId != null) modulePermissions.put(modId, getBoolean(row, "allowed"));
        }
        PermissionService.setVerifiedModPermissions(modulePermissions);

        // Command-level permissions are synchronized from the same Alpha Account backend.
        // Unconfigured permissions are omitted so existing rank/module checks remain the fallback.
        try {
            JsonObject commandPayload = new JsonObject();
            commandPayload.addProperty("action", "my_permissions");
            JsonObject commandResponse = requestJson("POST", "/functions/v1/manage-client-permissions",
                    token, commandPayload.toString());
            JsonArray commandRows = commandResponse.has("permissions") && commandResponse.get("permissions").isJsonArray()
                    ? commandResponse.getAsJsonArray("permissions") : new JsonArray();
            Map<String, Boolean> commandPermissions = new HashMap<String, Boolean>();
            for (JsonElement element : commandRows) {
                if (!element.isJsonObject()) continue;
                JsonObject row = element.getAsJsonObject();
                String permissionKey = getString(row, "permission_key");
                boolean configured = getBoolean(row, "configured");
                if (permissionKey != null && configured) {
                    commandPermissions.put(permissionKey, Boolean.valueOf(getBoolean(row, "allowed")));
                }
            }
            PermissionService.setVerifiedCommandPermissions(commandPermissions);
        } catch (Exception permissionException) {
            PermissionService.clearVerifiedCommandPermissions();
            System.err.println("[AlphaClient] Command permissions could not be synchronized: "
                    + permissionException.getMessage());
        }

        // Refresh the active public badge presence on every authenticated account sync.
        // The session expires automatically if this client stops heartbeating or crashes.
        heartbeatCurrentMinecraftUuid(token);
        heartbeatAlphaLevelPlaytime(token);
        // Keep AlphaClans presence alive independently of whether its GUI is open.
        AlphaClanService.INSTANCE.refreshIfStale();
        claimPendingAlphaLevelRewards(token, userId);
    }

    /**
     * Claims all configured rewards for levels this account has already reached.
     * Supabase performs the grants atomically and records each reward to prevent duplicates.
     */
    private static void claimPendingAlphaLevelRewards(String token, String userId) {
        if (token == null || token.trim().isEmpty() || userId == null || userId.trim().isEmpty()) return;
        long now = System.currentTimeMillis();
        if (userId.equals(lastAlphaLevelRewardClaimAccountId)
                && now - lastAlphaLevelRewardClaimAt < 60000L) return;
        lastAlphaLevelRewardClaimAccountId = userId;
        lastAlphaLevelRewardClaimAt = now;
        try {
            JsonObject response = requestJson("POST",
                    "/rest/v1/rpc/alpha_level_claim_pending_rewards", token, "{}");
            JsonElement pending = response.get("pending_count");
            if (pending != null && !pending.isJsonNull() && pending.getAsInt() > 0) {
                System.err.println("[AlphaClient] Some Alpha Level rewards remain pending for this account.");
            }
        } catch (Exception exception) {
            lastAlphaLevelRewardClaimAt = 0L;
            System.err.println("[AlphaClient] Alpha Level reward synchronization failed; it will retry: "
                    + exception.getMessage());
        }
    }

    /**
     * Publishes the currently active server UUID as a temporary badge presence.
     * A heartbeat is renewed while this Alpha account remains signed in and expires
     * automatically after 90 seconds without a successful sync.
     */
    private static void heartbeatCurrentMinecraftUuid(String token) {
        if (PermissionService.isOfflineTestSession()) return;
        try {
            Minecraft minecraft = Minecraft.getMinecraft();
            if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null) return;
            UUID uuid = minecraft.thePlayer.getUniqueID();
            String sessionId = publicBadgeSessionId;
            if (uuid == null || sessionId == null) return;
            JsonObject payload = new JsonObject();
            payload.addProperty("target_uuid", uuid.toString());
            payload.addProperty("client_session_id", sessionId);
            requestJson("POST", "/rest/v1/rpc/heartbeat_public_badge_session", token, payload.toString());
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not refresh active public badge presence: "
                    + exception.getMessage());
        }
    }

    /** Reports authenticated playtime and the existing position-based AFK state to Alpha Level. */
    private static void heartbeatAlphaLevelPlaytime(String token) {
        if (PermissionService.isOfflineTestSession()) return;
        try {
            Minecraft minecraft = Minecraft.getMinecraft();
            String sessionId = publicBadgeSessionId;
            if (minecraft == null || minecraft.thePlayer == null || minecraft.theWorld == null
                    || sessionId == null || token == null || token.trim().isEmpty()) return;

            JsonObject payload = new JsonObject();
            payload.addProperty("p_session_id", sessionId);
            payload.addProperty("p_is_afk", AfkTimerHud.isAfkForAlphaLevelXp());
            requestJson("POST", "/rest/v1/rpc/alpha_level_playtime_heartbeat", token, payload.toString());

            int minedBlocks = AlphaLevelMiningTracker.consumePendingBlocks();
            if (minedBlocks > 0) {
                try {
                    JsonObject miningPayload = new JsonObject();
                    miningPayload.addProperty("p_session_id", sessionId);
                    miningPayload.addProperty("p_blocks_broken", minedBlocks);
                    requestJson("POST", "/rest/v1/rpc/alpha_level_mining_heartbeat", token, miningPayload.toString());
                } catch (Exception miningException) {
                    AlphaLevelMiningTracker.restorePendingBlocks(minedBlocks);
                    System.err.println("[AlphaClient] Alpha Level mining XP heartbeat failed; mined blocks will be retried: "
                            + miningException.getMessage());
                }
            }
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Alpha Level playtime heartbeat failed: "
                    + exception.getMessage());
        }
    }

    public static synchronized void signOut() {
        com.alpharip.staffmod.AlphaClans.AlphaClanService.INSTANCE.onSignedOut();
        String token = accessToken;
        String badgeSessionId = publicBadgeSessionId;
        try {
            JsonObject event = new JsonObject();
            event.addProperty("event", "logout");
            event.addProperty("details", "AlphaClient community session ended");
            recordStaffModuleActivity("staff_presence", "action_performed", "session_logout",
                    getSignedInAlphaName(), event);
        } catch (Exception activityException) {
            System.err.println("[AlphaClient] Logout activity was not recorded: " + activityException.getMessage());
        }
        if (token != null && badgeSessionId != null) {
            try {
                JsonObject payload = new JsonObject();
                payload.addProperty("client_session_id", badgeSessionId);
                requestJson("POST", "/rest/v1/rpc/end_public_badge_session", token, payload.toString());
            } catch (Exception exception) {
                System.err.println("[AlphaClient] Could not end public badge presence immediately; it will expire automatically: "
                        + exception.getMessage());
            }
        }
        clearInMemorySession();
        sessionStatus = "Signed out. This Alpha Account session was removed from this installation.";
        deleteSavedSession();
        PermissionService.clearVerifiedOnlineRank();
        if (token != null) {
            try {
                requestJson("POST", "/auth/v1/logout", token, "{}");
            } catch (Exception ignored) {
                // Local sign-out remains effective if the network is unavailable.
            }
        }
    }

    private static void clearInMemorySession() {
        accessToken = null;
        refreshToken = null;
        signedInUserId = null;
        publicBadgeSessionId = null;
        accessTokenExpiresAt = 0L;
        signedInEmail = null;
        signedInAlphaName = null;
        signedInRankLabel = null;
        signedInRankKey = null;
        signedInFounder = false;
    }

    private static File getSessionFile() {
        File base;
        try {
            Minecraft minecraft = Minecraft.getMinecraft();
            base = minecraft != null && minecraft.mcDataDir != null
                    ? minecraft.mcDataDir : new File(System.getProperty("user.dir", "."));
        } catch (Throwable ignored) {
            base = new File(System.getProperty("user.dir", "."));
        }
        return new File(new File(new File(base, "config"), "alphastaffmod"), "community_session.json");
    }

    private static void loadSavedRefreshToken() throws Exception {
        File file = getSessionFile();
        if (!file.isFile()) return;
        FileReader reader = new FileReader(file);
        try {
            JsonElement parsed = new JsonParser().parse(reader);
            if (!parsed.isJsonObject()) return;
            JsonObject saved = parsed.getAsJsonObject();
            refreshToken = getString(saved, "refresh_token");
            signedInUserId = getString(saved, "user_id");
            signedInEmail = getString(saved, "email");
            signedInAlphaName = getString(saved, "alpha_name");
            if (signedInAlphaName == null || signedInAlphaName.trim().isEmpty()) {
                signedInAlphaName = resolveAlphaName(null, signedInEmail);
            }
        } finally {
            reader.close();
        }
    }

    private static synchronized void persistRefreshToken() {
        if (refreshToken == null || signedInUserId == null) return;
        File file = getSessionFile();
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            System.err.println("[AlphaClient] Could not create Alpha Account session directory.");
            return;
        }
        JsonObject saved = new JsonObject();
        saved.addProperty("refresh_token", refreshToken);
        saved.addProperty("user_id", signedInUserId);
        if (signedInEmail != null) saved.addProperty("email", signedInEmail);
        if (signedInAlphaName != null) saved.addProperty("alpha_name", signedInAlphaName);
        FileWriter writer = null;
        try {
            writer = new FileWriter(file);
            writer.write(saved.toString());
            writer.flush();
        } catch (Exception exception) {
            System.err.println("[AlphaClient] Could not save Alpha Account session: " + exception.getMessage());
        } finally {
            if (writer != null) {
                try { writer.close(); } catch (Exception ignored) { }
            }
        }
    }

    private static void deleteSavedSession() {
        File file = getSessionFile();
        if (file.isFile() && !file.delete()) {
            System.err.println("[AlphaClient] Could not delete saved Alpha Account session file.");
        }
    }

    public static boolean isSignedIn() { return accessToken != null; }
    public static String getClanAccessToken() { return accessToken; }

    public static JsonArray clanRequestArray(String method, String path) throws Exception {
        String token = accessToken;
        if (token == null) throw new SecurityException("Sign in to your Alpha Account first.");
        return requestArray(method, path, token);
    }
    public static JsonArray clanRequestArray(String method, String path, String body) throws Exception {
        String token = accessToken;
        if (token == null) throw new SecurityException("Sign in to your Alpha Account first.");
        return requestArray(method, path, token, body);
    }
    public static JsonElement clanRequestElement(String method, String path, String body) throws Exception {
        String token = accessToken;
        if (token == null) throw new SecurityException("Sign in to your Alpha Account first.");
        HttpURLConnection connection = open(method, path, token);
        connection.setDoOutput(true);
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        if ("POST".equals(method) || "PATCH".equals(method)) connection.setRequestProperty("Prefer", "return=representation");
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        return new JsonParser().parse(readResponse(connection));
    }

    /** Loads the public server-owned Easter Egg configuration and applies it to the local runtime cache. */
    public static synchronized JsonObject synchronizeGlobalEasterEggSettings() throws Exception {
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "config_get");
        JsonObject response = requestJson("POST", "/functions/v1/easter-egg-settings", null, payload.toString());
        applyGlobalEasterEggSettings(response);
        return response.has("settings") && response.get("settings").isJsonObject()
                ? response.getAsJsonObject("settings") : new JsonObject();
    }

    /** Changes the global Easter Egg master switch. The Edge Function independently enforces Founder access. */
    public static synchronized void setGlobalEasterEggEnabled(boolean enabled) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can change global Easter Egg settings.");
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "config_set_global");
        payload.addProperty("enabled", enabled);
        JsonObject response = requestJson("POST", "/functions/v1/easter-egg-settings", accessToken, payload.toString());
        applyGlobalEasterEggSettings(response);
    }

    /** Changes one global Easter Egg ID permission. Personal per-user settings are not modified. */
    public static synchronized void setGlobalEasterEggIdEnabled(int eggId, boolean enabled) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can change global Easter Egg settings.");
        if (eggId < 1 || eggId > 25) throw new IllegalArgumentException("Easter Egg ID must be between 1 and 25.");
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "config_set_id");
        payload.addProperty("egg_id", eggId);
        payload.addProperty("enabled", enabled);
        JsonObject response = requestJson("POST", "/functions/v1/easter-egg-settings", accessToken, payload.toString());
        applyGlobalEasterEggSettings(response);
    }

    private static void applyGlobalEasterEggSettings(JsonObject response) {
        if (response == null || !response.has("settings") || !response.get("settings").isJsonObject()) {
            throw new IllegalStateException("The server returned an invalid global Easter Egg configuration.");
        }
        JsonObject settings = response.getAsJsonObject("settings");
        boolean globalEnabled = getBoolean(settings, "globally_enabled");
        JsonObject master = settings.has("master_enabled") && settings.get("master_enabled").isJsonObject()
                ? settings.getAsJsonObject("master_enabled") : new JsonObject();
        com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager
                .applyGlobalSettings(globalEnabled, master);
    }

    /** Queues an Easter Egg for another Alpha Account; the server independently verifies Founder access. */
    public static synchronized JsonObject activateEasterEggForUser(String username, int eggId) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only the authenticated Founder can activate an Easter Egg for another account.");
        if (username == null || !username.trim().matches("(?i)[a-z0-9_]{3,20}")) {
            throw new IllegalArgumentException("Provide a valid Alpha account username.");
        }
        if (eggId < 1 || eggId > 25) throw new IllegalArgumentException("Easter Egg ID must be between 1 and 25.");
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "enqueue");
        payload.addProperty("username", username.trim().toLowerCase(java.util.Locale.ROOT));
        payload.addProperty("egg_id", eggId);
        return requestJson("POST", "/functions/v1/easter-egg-activation", accessToken, payload.toString());
    }

    /** Polls the authenticated account's own activation queue. */
    private static synchronized void pollRemoteEasterEggActivation() throws Exception {
        if (accessToken == null) return;
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "poll");
        JsonObject result = requestJson("POST", "/functions/v1/easter-egg-activation", accessToken, payload.toString());
        JsonElement activationElement = result.get("activation");
        if (result.has("ok") && result.get("ok").getAsBoolean()
                && activationElement != null && activationElement.isJsonObject()) {
            JsonObject activation = activationElement.getAsJsonObject();
            String activationId = getString(activation, "id");
            int eggId = (int) getLong(activation, "egg_id", 0L);
            if (activationId != null && eggId >= 1 && eggId <= 25) {
                if (com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager
                        .wasRemoteActivationDisplayed(activationId)) {
                    // Retry acknowledgement without replaying an Easter Egg already shown.
                    acknowledgeEasterEggActivation(activationId);
                } else {
                    com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager
                            .queueRemoteActivation(activationId, eggId);
                }
            }
        }
    }

    /** Acknowledges an activation only after its death-screen Easter Egg was shown. */
    public static synchronized void acknowledgeEasterEggActivation(String activationId) throws Exception {
        if (accessToken == null) return;
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "ack");
        payload.addProperty("activation_id", activationId);
        JsonObject result = requestJson("POST", "/functions/v1/easter-egg-activation", accessToken, payload.toString());
        if (result.has("ok") && result.get("ok").getAsBoolean()) {
            com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager.clearRemoteActivation(activationId);
        } else {
            com.alpharip.staffmod.founderfun.eastereggs.EasterEggManager.markRemoteActivationAckFailed(activationId);
            throw new IllegalStateException("The server did not confirm the Easter Egg activation acknowledgement.");
        }
    }

    /** Loads the signed-in account's Pixel Garden save, or returns null when no save exists. */
    public static synchronized JsonObject loadPixelGardenSave() throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || userId == null) {
            throw new IllegalStateException("Sign in to your Alpha Account to load Pixel Garden.");
        }
        String query = "/rest/v1/pixel_garden_saves?select=save_data,saved_at&user_id=eq."
                + java.net.URLEncoder.encode(userId, "UTF-8") + "&limit=1";
        JsonArray rows = requestArray("GET", query, token);
        if (rows.size() == 0 || !rows.get(0).isJsonObject()) return null;
        JsonObject row = rows.get(0).getAsJsonObject();
        return row.has("save_data") && row.get("save_data").isJsonObject()
                ? row.getAsJsonObject("save_data") : null;
    }

    /** Upserts only the currently authenticated account's Pixel Garden save under RLS. */
    public static synchronized void savePixelGardenSave(JsonObject saveData) throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || userId == null) {
            throw new IllegalStateException("Sign in to your Alpha Account to save Pixel Garden.");
        }
        if (saveData == null || !saveData.isJsonObject()) {
            throw new IllegalArgumentException("Pixel Garden save data must be a JSON object.");
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("user_id", userId);
        payload.add("save_data", saveData);
        payload.addProperty("saved_at", new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
                .format(new java.util.Date()));
        HttpURLConnection connection = open("POST", "/rest/v1/pixel_garden_saves?on_conflict=user_id", token);
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Prefer", "resolution=merge-duplicates,return=minimal");
        byte[] bytes = payload.toString().getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        readResponse(connection);
    }

    /** Calls the server-side command permission API using the current authenticated Alpha Account session. */
    public static synchronized JsonObject manageCommandPermissions(JsonObject payload) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account before managing permissions.");
        }
        if (payload == null) throw new IllegalArgumentException("Missing permission request.");
        return requestJson("POST", "/functions/v1/manage-client-permissions", token, payload.toString());
    }

    /** Founder-only Pixel Garden coin grant; database RPC independently verifies Founder status. */
    public static synchronized JsonObject grantPixelGardenCoins(String targetAlphaName, int amount) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Founder Alpha Account first.");
        }
        if (!isSignedInFounder()) {
            throw new SecurityException("Only Founder can grant Pixel Garden coins.");
        }
        if (targetAlphaName == null || !targetAlphaName.trim().matches("[A-Za-z0-9_]{1,16}")) {
            throw new IllegalArgumentException("Enter a valid Alpha Account name (1-16 letters, numbers or underscores).");
        }
        if (amount < 1 || amount > 1000000) {
            throw new IllegalArgumentException("Amount must be between 1 and 1,000,000 coins.");
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("target_alpha_name", targetAlphaName.trim());
        payload.addProperty("coin_amount", amount);
        JsonObject result = requestJson("POST", "/rest/v1/rpc/founder_grant_pixel_garden_coins", token, payload.toString());
        return result;
    }

    /** Calls the server-authorized Pixel Garden account management RPC. */
    public static synchronized JsonObject managePixelGarden(String action, String targetAlphaName, int amount) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can manage another account's Pixel Garden.");
        if (targetAlphaName == null || !targetAlphaName.trim().matches("[A-Za-z0-9_]{3,20}"))
            throw new IllegalArgumentException("Enter a valid Alpha Account name.");
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        payload.addProperty("p_target_alpha_name", targetAlphaName.trim());
        payload.addProperty("p_amount", amount);
        return requestJson("POST", "/rest/v1/rpc/founder_pixel_garden_manage", accessToken, payload.toString());
    }

    /** Founder-only crafting administration for another Alpha Account's saved Pixel Garden data. */
    public static synchronized JsonObject managePixelGardenCrafting(String action, String targetAlphaName,
            String productId, int amount) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can manage another account's Pixel Garden crafting.");
        if (action == null || !action.matches("give|finish|clear|setcapacity|setqueue|reset"))
            throw new IllegalArgumentException("Unsupported crafting administration action.");
        if (targetAlphaName == null || !targetAlphaName.trim().matches("[A-Za-z0-9_]{3,20}"))
            throw new IllegalArgumentException("Enter a valid Alpha Account name.");
        if ("give".equals(action)) {
            if (productId == null || !productId.matches("bread|chips|potato_mush|carrot_juice|pumpkin_head|melon_slices|cactus_juice|sugar|basket_of_berries|camberry_bread|sugar_bread"))
                throw new IllegalArgumentException("Choose a valid crafted product ID.");
            if (amount < 1 || amount > 1000000) throw new IllegalArgumentException("Product amount must be between 1 and 1,000,000 batches.");
        } else if ("finish".equals(action)) {
            if (amount < 0) throw new IllegalArgumentException("Order number cannot be negative.");
        } else if ("setcapacity".equals(action) || "setqueue".equals(action)) {
            if (amount < 0 || amount > 4) throw new IllegalArgumentException("Crafting upgrade level must be between 0 and 4.");
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        payload.addProperty("p_target_alpha_name", targetAlphaName.trim());
        if (productId == null) payload.add("p_product", com.google.gson.JsonNull.INSTANCE);
        else payload.addProperty("p_product", productId);
        payload.addProperty("p_amount", amount);
        return requestJson("POST", "/rest/v1/rpc/founder_pixel_garden_craft_manage", accessToken, payload.toString());
    }

    /** Founder-only inventory grants for another Alpha Account's saved Pixel Garden data. */
    public static synchronized JsonObject givePixelGardenInventoryItem(String targetAlphaName,
            String itemType, String itemId, int amount) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can grant Pixel Garden inventory items.");
        if (targetAlphaName == null || !targetAlphaName.trim().matches("[A-Za-z0-9_]{3,20}"))
            throw new IllegalArgumentException("Enter a valid Alpha Account name.");
        if (itemType == null || !itemType.matches("seeds|crops|product"))
            throw new IllegalArgumentException("Choose seeds, crops or product.");
        if (amount < 1 || amount > 1000000)
            throw new IllegalArgumentException("Amount must be between 1 and 1,000,000.");
        String validCrops = "wheat|potato|carrot|pumpkin|melon|cactus|sugarcane|berries";
        String validProducts = "bread|chips|potato_mush|carrot_juice|pumpkin_head|melon_slices|cactus_juice|sugar|basket_of_berries|camberry_bread|sugar_bread";
        if ("seeds".equals(itemType)) {
            if (itemId != null && itemId.startsWith("seeds_")) itemId = itemId.substring(6);
            if (itemId == null || !itemId.matches(validCrops))
                throw new IllegalArgumentException("Choose a valid seed ID.");
        } else if ("crops".equals(itemType)) {
            if (itemId == null || !itemId.matches(validCrops))
                throw new IllegalArgumentException("Choose a valid crop ID.");
        } else if (itemId == null || !itemId.matches(validProducts)) {
            throw new IllegalArgumentException("Choose a valid crafted product ID.");
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("p_target_alpha_name", targetAlphaName.trim());
        payload.addProperty("p_item_type", itemType);
        payload.addProperty("p_item_id", itemId);
        payload.addProperty("p_amount", amount);
        return requestJson("POST", "/rest/v1/rpc/founder_pixel_garden_give_inventory_item",
                accessToken, payload.toString());
    }

    /** Reads or manages saved Pixel Garden level data through a server-authorized RPC. */
    public static synchronized JsonObject managePixelGardenLevels(String action, String targetAlphaName,
            int levelValue, long xpValue, String textValue) throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        JsonObject payload = new JsonObject();
        payload.addProperty("p_action", action);
        if (targetAlphaName == null || targetAlphaName.trim().isEmpty()) payload.add("p_target_alpha_name", com.google.gson.JsonNull.INSTANCE);
        else payload.addProperty("p_target_alpha_name", targetAlphaName.trim());
        payload.addProperty("p_level_value", levelValue);
        payload.addProperty("p_xp_value", xpValue);
        if (textValue == null) payload.add("p_text_value", com.google.gson.JsonNull.INSTANCE);
        else payload.addProperty("p_text_value", textValue);
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_level_command", accessToken, payload.toString());
    }

    /** Reads the current or named account's Pixel Garden coin balance. */
    public static synchronized JsonObject getPixelGardenCoins(String targetAlphaName) throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        JsonObject payload = new JsonObject();
        if (targetAlphaName != null && !targetAlphaName.trim().isEmpty()) payload.addProperty("p_alpha_name", targetAlphaName.trim());
        else payload.add("p_alpha_name", com.google.gson.JsonNull.INSTANCE);
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_get_account_coins", accessToken, payload.toString());
    }

    public static synchronized int getPixelGardenResetTokens() throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        JsonObject result = requestJson("POST", "/rest/v1/rpc/pixel_garden_get_reset_tokens", accessToken, "{}");
        return result.has("reset_tokens") ? result.get("reset_tokens").getAsInt() : 0;
    }

    /** Consumes one reset token and applies the selected reset atomically on the server. */
    public static synchronized JsonObject resetPixelGarden(String resetType) throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        if (!("full".equals(resetType) || "progress".equals(resetType) || "coins".equals(resetType)))
            throw new IllegalArgumentException("Invalid reset type.");
        JsonObject payload = new JsonObject();
        payload.addProperty("p_reset_type", resetType);
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_reset_self", accessToken, payload.toString());
    }

    /** Purchases Prestige and atomically performs the full reset on the server. */
    public static synchronized JsonObject prestigePixelGarden() throws Exception {
        if (accessToken == null || accessToken.trim().isEmpty())
            throw new IllegalStateException("Sign in to your Alpha Account first.");
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_prestige", accessToken, "{}");
    }

    public static synchronized JsonObject getPixelGardenPrestigeState() throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_prestige_state", accessToken, "{}");
    }
    public static synchronized JsonObject pixelGardenPrestigeBeginSession() throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_prestige_begin_session", accessToken, "{}");
    }
    public static synchronized JsonObject pixelGardenPrestigeHeartbeat() throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_prestige_heartbeat", accessToken, "{}");
    }
    public static synchronized JsonObject purchasePixelGardenUpgrade(String upgrade) throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        if (upgrade == null || !upgrade.matches("auto_harvest|auto_plant|auto_sell|auto_quest|auto_craft|growth_boost|more_coins|more_crops|crafting_capacity|crafting_queue|expansion")) throw new IllegalArgumentException("Unknown Pixel Garden upgrade.");
        JsonObject payload = new JsonObject(); payload.addProperty("p_upgrade", upgrade);
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_purchase_upgrade", accessToken, payload.toString());
    }
    public static synchronized JsonObject purchasePixelGardenPrestigeUpgrade(String upgrade) throws Exception {
        if (accessToken == null) throw new IllegalStateException("Sign in to your Alpha Account first.");
        if (upgrade == null || !upgrade.matches("prestige_yield|prestige_bonus|coin_cache")) throw new IllegalArgumentException("Unknown Prestige upgrade.");
        JsonObject payload = new JsonObject(); payload.addProperty("p_upgrade", upgrade);
        return requestJson("POST", "/rest/v1/rpc/pixel_garden_buy_prestige_upgrade", accessToken, payload.toString());
    }
    public static synchronized JsonObject managePixelGardenPrestige(String action, String targetAlphaName, int amount, double multiplier) throws Exception {
        if (!isSignedInFounder()) throw new SecurityException("Only Founder can manage Prestige data.");
        if (targetAlphaName == null || !targetAlphaName.trim().matches("[A-Za-z0-9_]{1,16}")) throw new IllegalArgumentException("Enter a valid Alpha Account name (1-16 letters, numbers or underscores).");
        JsonObject payload = new JsonObject(); payload.addProperty("p_action", action); payload.addProperty("p_target_alpha_name", targetAlphaName.trim()); payload.addProperty("p_amount", amount);
        if ("set_multiplier".equals(action)) payload.addProperty("p_multiplier", multiplier); else payload.add("p_multiplier", com.google.gson.JsonNull.INSTANCE);
        return requestJson("POST", "/rest/v1/rpc/founder_pixel_garden_prestige_manage", accessToken, payload.toString());
    }
    /** Calls the authenticated Pixel Garden quest backend. The Edge Function enforces Founder rights server-side. */
    public static synchronized JsonObject managePixelGardenQuests(JsonObject payload) throws Exception {
        if (accessToken == null || accessToken.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account first.");
        }
        if (payload == null) throw new IllegalArgumentException("Missing quest request.");
        return requestJson("POST", "/functions/v1/pixel-garden-quests", accessToken, payload.toString());
    }

    /** Loads the shared NPC ID registry through the authenticated backend. */
    public static synchronized JsonArray getSharedPixelGardenNPCs() throws Exception {
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "npc_list");
        JsonObject result = managePixelGardenQuests(payload);
        JsonElement npcs = result.get("npcs");
        return npcs != null && npcs.isJsonArray() ? npcs.getAsJsonArray() : new JsonArray();
    }

    /** Loads the shared quest definitions through the authenticated backend. */
    public static synchronized JsonArray getSharedPixelGardenQuests() throws Exception {
        JsonObject payload = new JsonObject();
        payload.addProperty("action", "list");
        JsonObject result = managePixelGardenQuests(payload);
        JsonElement definitions = result.get("definitions");
        return definitions != null && definitions.isJsonArray() ? definitions.getAsJsonArray() : new JsonArray();
    }

    /** Staff Operations is available to authenticated Manager, Owner, and Founder accounts. */
    public static boolean hasStaffOperationsAccess() {
        if (accessToken == null || !PermissionService.isOnlineRankVerified()) return false;
        java.util.Set<PermissionService.Rank> ranks = PermissionService.getVerifiedOnlineRanks();
        return ranks != null && (ranks.contains(PermissionService.Rank.MANAGER)
                || ranks.contains(PermissionService.Rank.OWNER)
                || ranks.contains(PermissionService.Rank.FOUNDER));
    }

    public static String getSignedInEmail() { return signedInEmail; }
    public static String getSignedInAlphaName() {
        String name = signedInAlphaName;
        if (name != null && !name.trim().isEmpty()) return name.trim();
        return resolveAlphaName(null, signedInEmail);
    }
    public static String getSignedInRankLabel() { return signedInRankLabel == null ? "No Rank" : signedInRankLabel; }

    /** Returns the badge for the highest verified assigned rank, not only profiles.rank_key. */
    public static com.alpharip.staffmod.rankviewer.AlphaRank getSignedInDisplayRank() {
        if (accessToken == null) return null;
        PermissionService.Rank rank = PermissionService.getEffectiveRank();
        if (signedInFounder || rank == PermissionService.Rank.FOUNDER) {
            return com.alpharip.staffmod.rankviewer.AlphaRank.FOUNDER;
        }
        switch (rank) {
            case OWNER: return com.alpharip.staffmod.rankviewer.AlphaRank.OWNER;
            case DEVELOPER: return com.alpharip.staffmod.rankviewer.AlphaRank.DEVELOPER;
            case PARTNER: return com.alpharip.staffmod.rankviewer.AlphaRank.PARTNER;
            case FAMOUS: return com.alpharip.staffmod.rankviewer.AlphaRank.FAMOUS;
            case MEDIA: return com.alpharip.staffmod.rankviewer.AlphaRank.MEDIA;
            case MANAGER: return com.alpharip.staffmod.rankviewer.AlphaRank.MANAGER;
            case PLAT_ADMIN:
            case MANAGEMENT: return com.alpharip.staffmod.rankviewer.AlphaRank.PLATFORM_ADMIN;
            case SR_ADMIN: return com.alpharip.staffmod.rankviewer.AlphaRank.SENIOR_ADMIN;
            case ADMIN: return com.alpharip.staffmod.rankviewer.AlphaRank.ADMIN;
            case SR_MOD: return com.alpharip.staffmod.rankviewer.AlphaRank.SENIOR_MODERATOR;
            case MOD: return com.alpharip.staffmod.rankviewer.AlphaRank.MODERATOR;
            case T_MOD: return com.alpharip.staffmod.rankviewer.AlphaRank.TRIAL_MODERATOR;
            case THE_NIBBLER: return com.alpharip.staffmod.rankviewer.AlphaRank.THE_NIBBLER;
            case BETA: return com.alpharip.staffmod.rankviewer.AlphaRank.BETA;
            case ALPHA_PLUS: return com.alpharip.staffmod.rankviewer.AlphaRank.ALPHA_PLUS;
            case ALPHA: return com.alpharip.staffmod.rankviewer.AlphaRank.ALPHA;
            case ELITE: return com.alpharip.staffmod.rankviewer.AlphaRank.ELITE;
            case ROGUE: return com.alpharip.staffmod.rankviewer.AlphaRank.ROGUE;
            case SCOUT: return com.alpharip.staffmod.rankviewer.AlphaRank.SCOUT;
            case DONATOR:
                return "alpha_plus".equalsIgnoreCase(signedInRankKey)
                        ? com.alpharip.staffmod.rankviewer.AlphaRank.ALPHA_PLUS
                        : com.alpharip.staffmod.rankviewer.AlphaRank.ALPHA;
            case PUBLIC:
            default: return com.alpharip.staffmod.rankviewer.AlphaRank.MEMBER;
        }
    }

    private static String formatEffectiveRankLabel(PermissionService.Rank rank, boolean founder) {
        if (founder || rank == PermissionService.Rank.FOUNDER) return "Founder";
        switch (rank) {
            case OWNER: return "Owner";
            case DEVELOPER: return "Developer";
            case PARTNER: return "Partner";
            case FAMOUS: return "Famous";
            case MEDIA: return "Media";
            case MANAGER: return "Manager";
            case PLAT_ADMIN:
            case MANAGEMENT: return "Platform Admin";
            case SR_ADMIN: return "Sr Admin";
            case ADMIN: return "Admin";
            case SR_MOD: return "Sr Mod";
            case MOD: return "Mod";
            case T_MOD: return "T-Mod";
            case THE_NIBBLER: return "The Nibbler";
            case BETA: return "Beta";
            case ALPHA_PLUS: return "Alpha+";
            case ALPHA: return "Alpha";
            case ELITE: return "Elite";
            case ROGUE: return "Rogue";
            case SCOUT: return "Scout";
            case DONATOR:
                return "alpha_plus".equalsIgnoreCase(signedInRankKey) ? "Alpha+" : "Alpha";
            case PUBLIC:
            default: return "Member";
        }
    }

    /** Resolves the player's Alpha display name from Supabase auth metadata. */
    private static String resolveAlphaName(JsonObject user, String email) {
        if (user != null && user.has("user_metadata") && user.get("user_metadata").isJsonObject()) {
            JsonObject metadata = user.getAsJsonObject("user_metadata");
            String[] keys = { "alpha_name", "alphaName", "username", "display_name", "full_name", "name" };
            for (String key : keys) {
                String value = getString(metadata, key);
                if (value != null && !value.trim().isEmpty()) return value.trim();
            }
        }
        if (email != null && !email.trim().isEmpty()) {
            int at = email.indexOf('@');
            String localPart = at > 0 ? email.substring(0, at) : email;
            if (!localPart.trim().isEmpty()) return localPart.trim();
        }
        return "Unknown";
    }

    private static String formatRankLabel(String rankKey, boolean founder) {
        if (founder || "founder".equalsIgnoreCase(rankKey)) return "Founder";
        if (rankKey == null || rankKey.trim().isEmpty() || "public".equalsIgnoreCase(rankKey)) return "Member";
        String[] parts = rankKey.trim().toLowerCase(java.util.Locale.ROOT).split("[-_ ]+");
        StringBuilder label = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) continue;
            if (label.length() > 0) label.append(' ');
            label.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return label.toString();
    }

    private static PermissionService.Rank mapRank(String rankKey, boolean founder) {
        if (founder) return PermissionService.Rank.FOUNDER;
        if (rankKey == null) return PermissionService.Rank.PUBLIC;

        // Accept both stored rank keys and the human-readable labels shown in Alpha.
        // Normalize punctuation consistently so labels such as "Alpha+" and
        // "Sr. Moderator" resolve to the same canonical rank as their database keys.
        String normalized = rankKey.trim().toLowerCase(java.util.Locale.ROOT)
                .replace("+", "_plus")
                .replaceAll("[^a-z0-9_]", "_")
                .replaceAll("_+", "_");
        if (normalized.startsWith("_")) normalized = normalized.substring(1);
        if (normalized.endsWith("_")) normalized = normalized.substring(0, normalized.length() - 1);

        switch (normalized) {
            case "founder": return PermissionService.Rank.FOUNDER;
            case "owner": return PermissionService.Rank.OWNER;
            case "developer": return PermissionService.Rank.DEVELOPER;
            case "manager": return PermissionService.Rank.MANAGER;
            case "plat_admin":
            case "platadmin":
            case "platform_admin":
            case "platformadmin":
            case "management": return PermissionService.Rank.PLAT_ADMIN;
            case "sr_admin":
            case "senior_admin":
            case "senioradmin":
            case "sadmin": return PermissionService.Rank.SR_ADMIN;
            case "admin": return PermissionService.Rank.ADMIN;
            case "sr_mod":
            case "sr_moderator":
            case "senior_mod":
            case "senior_moderator":
            case "seniormod":
            case "seniormoderator":
            case "smod": return PermissionService.Rank.SR_MOD;
            case "mod":
            case "moderator": return PermissionService.Rank.MOD;
            case "t_mod":
            case "tmod":
            case "trial_mod":
            case "trialmod":
            case "trial_moderator":
            case "trialmoderator": return PermissionService.Rank.T_MOD;
            case "partner": return PermissionService.Rank.PARTNER;
            case "famous": return PermissionService.Rank.FAMOUS;
            case "media": return PermissionService.Rank.MEDIA;
            case "the_nibbler":
            case "thenibbler":
            case "nibbler": return PermissionService.Rank.THE_NIBBLER;
            case "beta":
            case "beta_tester":
            case "betatester": return PermissionService.Rank.BETA;
            case "alpha_plus":
            case "alphaplus": return PermissionService.Rank.ALPHA_PLUS;
            case "alpha": return PermissionService.Rank.ALPHA;
            case "elite": return PermissionService.Rank.ELITE;
            case "rogue": return PermissionService.Rank.ROGUE;
            case "scout": return PermissionService.Rank.SCOUT;
            case "donator": return PermissionService.Rank.DONATOR;
            case "member":
            case "public": return PermissionService.Rank.PUBLIC;
            default:
                System.err.println("[AlphaClient] Unrecognized community rank key: " + rankKey);
                return PermissionService.Rank.PUBLIC;
        }
    }

    private static JsonObject requestJson(String method, String path, String bearer, String body) throws Exception {
        HttpURLConnection connection = open(method, path, bearer);
        connection.setDoOutput(true);
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        String response = readResponse(connection);
        JsonElement parsed = new JsonParser().parse(response);
        if (!parsed.isJsonObject()) throw new IllegalStateException("Unexpected response from Alpha community service.");
        return parsed.getAsJsonObject();
    }

    private static JsonArray requestArray(String method, String path, String bearer) throws Exception {
        HttpURLConnection connection = open(method, path, bearer);
        String response = readResponse(connection);
        JsonElement parsed = new JsonParser().parse(response);
        if (!parsed.isJsonArray()) throw new IllegalStateException("Unexpected array response from Alpha community service.");
        return parsed.getAsJsonArray();
    }

    private static JsonArray requestArray(String method, String path, String bearer, String body) throws Exception {
        HttpURLConnection connection = open(method, path, bearer);
        connection.setDoOutput(true);
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        if ("POST".equals(method) || "PATCH".equals(method)) {
            connection.setRequestProperty("Prefer", "return=representation");
        }
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        String response = readResponse(connection);
        JsonElement parsed = new JsonParser().parse(response);
        if (!parsed.isJsonArray()) throw new IllegalStateException("Unexpected array response from Alpha community service.");
        return parsed.getAsJsonArray();
    }

    private static HttpURLConnection open(String method, String path, String bearer) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(SUPABASE_URL + path).openConnection();
        connection.setRequestMethod(method);
        connection.setConnectTimeout(8000);
        connection.setReadTimeout(8000);
        connection.setRequestProperty("apikey", PUBLISHABLE_KEY);
        connection.setRequestProperty("Accept", "application/json");
        if (bearer != null && !bearer.trim().isEmpty()) {
            connection.setRequestProperty("Authorization", "Bearer " + bearer);
        }
        return connection;
    }

    private static String readResponse(HttpURLConnection connection) throws Exception {
        int code = connection.getResponseCode();
        InputStream stream = code >= 200 && code < 300 ? connection.getInputStream() : connection.getErrorStream();
        StringBuilder text = new StringBuilder();
        if (stream != null) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
            try {
                String line;
                while ((line = reader.readLine()) != null) text.append(line);
            } finally {
                reader.close();
            }
        }
        connection.disconnect();
        if (code < 200 || code >= 300) {
            String message = "Alpha community request failed (HTTP " + code + ").";
            try {
                JsonElement parsed = new JsonParser().parse(text.toString());
                if (parsed.isJsonObject()) {
                    String detail = getString(parsed.getAsJsonObject(), "msg");
                    if (detail == null) detail = getString(parsed.getAsJsonObject(), "message");
                    if (detail == null) detail = getString(parsed.getAsJsonObject(), "error");
                    if (detail != null && !detail.trim().isEmpty()) message = detail;
                }
            } catch (Exception ignored) { }
            throw new IllegalStateException(message);
        }
        return text.toString();
    }

    private static String getString(JsonObject object, String key) {
        try {
            JsonElement value = object.get(key);
            return value == null || value.isJsonNull() ? null : value.getAsString();
        } catch (Exception ignored) { return null; }
    }

    private static boolean getBoolean(JsonObject object, String key) {
        try {
            JsonElement value = object.get(key);
            return value != null && !value.isJsonNull() && value.getAsBoolean();
        } catch (Exception ignored) { return false; }
    }

    private static long getLong(JsonObject object, String key, long fallback) {
        try {
            JsonElement value = object.get(key);
            return value == null || value.isJsonNull() ? fallback : value.getAsLong();
        } catch (Exception ignored) { return fallback; }
    }

    /** Reads the authenticated staff team's shared operations records from Supabase. */
    public static synchronized JsonArray getStaffOperationsRecords() throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account to load Staff Operations.");
        }
        return requestArray("GET", "/rest/v1/staff_operations_records?select=id,record_type,title,status,payload,created_by,assigned_to,created_at,updated_at&order=updated_at.desc&limit=100", token);
    }

    /** Reads centrally recorded AlphaClient and staff actions for the activity/audit viewer. */
    public static synchronized JsonArray getStaffModuleActivity() throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to load staff activity.");
        return requestArray("GET", "/rest/v1/staff_module_activity?select=id,actor_id,actor_label,module_key,event_type,action_key,target_label,details,occurred_at&order=occurred_at.desc&limit=200", token);
    }

    /** Finds shared staff notes by Minecraft/player name (case-insensitive exact match). */
    public static synchronized JsonArray getStaffPlayerNotes(String playerName) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to search staff notes.");
        if (playerName == null || !playerName.trim().matches("[A-Za-z0-9_]{1,16}")) throw new IllegalArgumentException("Enter a valid player name (1-16 letters, numbers or underscores).");
        String encoded = java.net.URLEncoder.encode(playerName.trim(), "UTF-8");
        return requestArray("GET", "/rest/v1/staff_player_notes?select=id,player_name,note,created_by,created_by_label,created_at&player_name=ilike." + encoded + "&order=created_at.desc&limit=20", token);
    }

    /** Adds a shared staff note. Database RLS verifies that the caller is staff. */
    public static synchronized JsonObject createStaffPlayerNote(String playerName, String note) throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || token.trim().isEmpty() || userId == null || userId.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to add staff notes.");
        if (playerName == null || !playerName.trim().matches("[A-Za-z0-9_]{1,16}")) throw new IllegalArgumentException("Enter a valid player name (1-16 letters, numbers or underscores).");
        if (note == null || note.trim().isEmpty() || note.trim().length() > 2000) throw new IllegalArgumentException("Note must contain 1-2000 characters.");
        JsonObject body = new JsonObject();
        body.addProperty("player_name", playerName.trim());
        body.addProperty("note", note.trim());
        body.addProperty("created_by", userId);
        body.addProperty("created_by_label", signedInAlphaName == null ? "" : signedInAlphaName);
        JsonArray result = requestArray("POST", "/rest/v1/staff_player_notes?select=id,player_name,note,created_by,created_by_label,created_at", token, body.toString());
        if (result.size() == 0 || !result.get(0).isJsonObject()) throw new IllegalStateException("Supabase did not return the created staff note.");
        return result.get(0).getAsJsonObject();
    }

    public static synchronized void recordStaffModuleActivity(String moduleKey, String eventType, String actionKey, String targetLabel, JsonObject details) throws Exception {
        String token = accessToken;
        String userId = signedInUserId;
        if (token == null || token.trim().isEmpty() || userId == null || userId.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to record staff activity.");
        if (moduleKey == null || !moduleKey.matches("[a-zA-Z0-9_.-]{1,64}")) throw new IllegalArgumentException("Invalid module key.");
        if (!("module_opened".equals(eventType) || "module_toggled".equals(eventType) || "action_performed".equals(eventType))) throw new IllegalArgumentException("Invalid activity event type.");
        if (actionKey == null || actionKey.trim().isEmpty() || actionKey.length() > 100) throw new IllegalArgumentException("Invalid activity action.");
        JsonObject body = new JsonObject();
        body.addProperty("actor_id", userId);
        body.addProperty("actor_label", signedInAlphaName == null ? "" : signedInAlphaName);
        body.addProperty("module_key", moduleKey);
        body.addProperty("event_type", eventType);
        body.addProperty("action_key", actionKey);
        body.addProperty("target_label", targetLabel == null ? "" : targetLabel.substring(0, Math.min(120, targetLabel.length())));
        body.add("details", details == null ? new JsonObject() : details);
        requestArray("POST", "/rest/v1/staff_module_activity?select=id", token, body.toString());
    }

    public static synchronized JsonArray getStaffAuditLogs() throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account to load staff activity.");
        }
        return requestArray("GET", "/rest/v1/audit_logs?select=id,occurred_at,actor_id,actor_label,product,category,action,target_user_id,target_label,outcome,details&product=in.(client,system)&order=occurred_at.desc&limit=100", token);
    }

    /** Updates a shared staff record. Supabase RLS remains the authority for who may edit it. */
    public static synchronized JsonObject updateStaffOperationsRecord(String id, String title, String status, JsonObject payload) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to edit staff records.");
        if (id == null || !id.matches("[0-9a-fA-F-]{36}")) throw new IllegalArgumentException("Invalid staff record ID.");
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Record title cannot be empty.");
        if (status == null || !("open".equals(status) || "in_progress".equals(status) || "resolved".equals(status) || "closed".equals(status) || "active".equals(status) || "away".equals(status) || "busy".equals(status))) throw new IllegalArgumentException("Unsupported record status.");
        JsonObject body = new JsonObject();
        body.addProperty("title", title.trim());
        body.addProperty("status", status);
        body.add("payload", payload == null ? new JsonObject() : payload);
        String path = "/rest/v1/staff_operations_records?id=eq." + java.net.URLEncoder.encode(id, "UTF-8")
                + "&select=id,record_type,title,status,payload,created_by,assigned_to,created_at,updated_at";
        JsonArray result = requestArray("PATCH", path, token, body.toString());
        if (result.size() == 0 || !result.get(0).isJsonObject()) throw new IllegalStateException("Record was not updated. The database may deny this action through its access policies.");
        return result.get(0).getAsJsonObject();
    }

    /** Deletes a shared staff record only when the database policy permits it. */
    public static synchronized void deleteStaffOperationsRecord(String id) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to your Alpha Account to delete staff records.");
        if (id == null || !id.matches("[0-9a-fA-F-]{36}")) throw new IllegalArgumentException("Invalid staff record ID.");
        String path = "/rest/v1/staff_operations_records?id=eq." + java.net.URLEncoder.encode(id, "UTF-8");
        HttpURLConnection connection = open("DELETE", path, token);
        readResponse(connection);
        int code = connection.getResponseCode();
        if (code < 200 || code >= 300) throw new IllegalStateException("Delete failed with HTTP " + code + ".");
    }

    /** Creates a shared Staff Operations record. Audit records are server-generated and cannot be submitted here. */
    public static synchronized JsonObject createStaffOperationsRecord(String type, String title, String status, JsonObject payload) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account to use Staff Operations.");
        }
        if (type == null || !("case".equals(type) || "shift".equals(type) || "presence".equals(type))) {
            throw new IllegalArgumentException("Unsupported Staff Operations record type.");
        }
        JsonObject body = new JsonObject();
        body.addProperty("record_type", type);
        body.addProperty("title", title == null ? "" : title);
        body.addProperty("status", status == null ? "open" : status);
        body.addProperty("created_by", signedInUserId);
        body.add("payload", payload == null ? new JsonObject() : payload);
        JsonArray result = requestArray("POST", "/rest/v1/staff_operations_records?select=id,record_type,title,status,payload,created_by,assigned_to,created_at,updated_at", token, body.toString());
        if (result.size() == 0 || !result.get(0).isJsonObject()) throw new IllegalStateException("Supabase did not return the created record.");
        return result.get(0).getAsJsonObject();
    }


    /** Upserts the current staff member's live presence through a server-side RPC. */
    public static synchronized void sendStaffPresenceHeartbeat(boolean afk) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty() || signedInUserId == null || signedInUserId.trim().isEmpty())
            throw new IllegalStateException("Sign in to your Alpha Account to update staff presence.");
        JsonObject body = new JsonObject();
        body.addProperty("p_alpha_name", signedInAlphaName == null ? "" : signedInAlphaName);
        body.addProperty("p_afk", afk);
        HttpURLConnection connection = open("POST", "/rest/v1/rpc/staff_presence_heartbeat", token);
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "application/json");
        byte[] bytes = body.toString().getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        readResponse(connection);
    }

    /** Marks the current account offline on a normal client disconnect/logout. */
    public static synchronized void markStaffPresenceOffline() throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) return;
        HttpURLConnection connection = open("POST", "/rest/v1/rpc/staff_presence_mark_offline", token);
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "application/json");
        byte[] bytes = "{}".getBytes(StandardCharsets.UTF_8);
        connection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
        OutputStream output = connection.getOutputStream();
        try { output.write(bytes); } finally { output.close(); }
        readResponse(connection);
    }

    /** Reads shared live presence; Supabase RLS decides which staff can see it. */
    public static synchronized JsonArray getStaffPresence() throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to view staff presence.");
        return requestArray("GET", "/rest/v1/staff_presence?select=user_id,alpha_name,online,afk,last_seen_at,last_heartbeat_at,session_started_at,updated_at&order=online.desc,last_seen_at.desc&limit=100", token);
    }

    /** Reads private notes; RLS limits Managers to their own notes and Owner/Founder to all notes. */
    public static synchronized JsonArray getPrivateStaffNotes(String subjectName) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty()) throw new IllegalStateException("Sign in to view private staff notes.");
        String path = "/rest/v1/staff_private_notes?select=id,subject_name,note,created_by,created_by_label,created_at,updated_at&order=created_at.desc&limit=100";
        if (subjectName != null && !subjectName.trim().isEmpty()) {
            if (!subjectName.trim().matches("[A-Za-z0-9_]{1,16}")) throw new IllegalArgumentException("Enter a valid player name.");
            path += "&subject_name=ilike." + java.net.URLEncoder.encode(subjectName.trim(), "UTF-8");
        }
        return requestArray("GET", path, token);
    }

    /** Creates a private staff note. Supabase RLS is the final authorization check. */
    public static synchronized JsonObject createPrivateStaffNote(String subjectName, String note) throws Exception {
        String token = accessToken;
        if (token == null || token.trim().isEmpty() || signedInUserId == null || signedInUserId.trim().isEmpty())
            throw new IllegalStateException("Sign in to add a private staff note.");
        if (subjectName == null || !subjectName.trim().matches("[A-Za-z0-9_]{1,16}"))
            throw new IllegalArgumentException("Enter a valid player name (1-16 letters, numbers or underscores).");
        if (note == null || note.trim().isEmpty() || note.trim().length() > 2000)
            throw new IllegalArgumentException("Note must contain 1-2000 characters.");
        JsonObject body = new JsonObject();
        body.addProperty("subject_name", subjectName.trim());
        body.addProperty("note", note.trim());
        body.addProperty("created_by", signedInUserId);
        body.addProperty("created_by_label", signedInAlphaName == null ? "" : signedInAlphaName);
        JsonArray result = requestArray("POST", "/rest/v1/staff_private_notes?select=id,subject_name,note,created_by,created_by_label,created_at,updated_at", token, body.toString());
        if (result.size() == 0 || !result.get(0).isJsonObject()) throw new IllegalStateException("Supabase did not return the created private note.");
        return result.get(0).getAsJsonObject();
    }

    /** Updates a private note; database policy limits editing to its author. */
    public static synchronized void updatePrivateStaffNote(String noteId,String note)throws Exception{
        String token=accessToken;if(token==null||token.trim().isEmpty())throw new IllegalStateException("Sign in to edit a private staff note.");
        if(noteId==null||!noteId.matches("[0-9a-fA-F-]{36}"))throw new IllegalArgumentException("Invalid note ID.");
        if(note==null||note.trim().isEmpty()||note.trim().length()>2000)throw new IllegalArgumentException("Note must contain 1-2000 characters.");
        JsonObject body=new JsonObject();body.addProperty("note",note.trim());body.addProperty("updated_at",java.time.Instant.now().toString());
        JsonArray result=requestArray("PATCH","/rest/v1/staff_private_notes?id=eq."+noteId+"&select=id",token,body.toString());
        if(result.size()==0)throw new SecurityException("Note was not updated; it may be hidden or you may not be its author.");
    }
    /** Database RLS enforces the author/rank deletion hierarchy. */
    public static synchronized void deletePrivateStaffNote(String noteId)throws Exception{
        String token=accessToken;if(token==null||token.trim().isEmpty())throw new IllegalStateException("Sign in to delete a private staff note.");
        if(noteId==null||!noteId.matches("[0-9a-fA-F-]{36}"))throw new IllegalArgumentException("Invalid note ID.");
        HttpURLConnection connection=open("DELETE","/rest/v1/staff_private_notes?id=eq."+noteId+"&select=id",token);
        connection.setRequestProperty("Prefer","return=representation");
        String response=readResponse(connection);
        JsonElement parsed=new JsonParser().parse(response);
        if(!parsed.isJsonArray()||parsed.getAsJsonArray().size()==0)throw new SecurityException("Note was not deleted; author/rank rules denied this action or the note was not found.");
    }

    /** Client-side guard for the Owner/Founder-only /alphanote command. */
    public static boolean canUseAlphaNoteCommand() {
        if (accessToken == null || !PermissionService.isOnlineRankVerified()) return false;
        java.util.Set<PermissionService.Rank> ranks = PermissionService.getVerifiedOnlineRanks();
        return signedInFounder || (ranks != null
                && (ranks.contains(PermissionService.Rank.OWNER) || ranks.contains(PermissionService.Rank.FOUNDER)));
    }

    /** Owner/Founder-only command data; Supabase RLS independently enforces visibility. */
    public static synchronized JsonArray getAllManagerPrivateNotesForOwnerCommand() throws Exception {
        if (!canUseAlphaNoteCommand()) throw new SecurityException("The /alphanote command is restricted to Owner and Founder.");
        return getPrivateStaffNotes(null);
    }

}
