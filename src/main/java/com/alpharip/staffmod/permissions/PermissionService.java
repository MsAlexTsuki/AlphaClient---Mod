// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.permissions;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Central client-side permission gate.
 *
 * Online community ranks must be supplied by the authenticated Alpha
 * community integration. Until that integration is configured, online
 * sessions intentionally receive only PUBLIC access.
 *
 * Offline test access is a local development convenience, not proof of
 * a production community rank and must never be accepted by a server.
 */
public final class PermissionService {
    public enum Rank {
        PUBLIC,
        ANY_NON_MEMBER,
        BETA,
        SCOUT,
        ROGUE,
        ELITE,
        ALPHA,
        ALPHA_PLUS,
        THE_NIBBLER,
        MEDIA,
        FAMOUS,
        PARTNER,
        DONATOR,
        T_MOD,
        MOD,
        SR_MOD,
        ADMIN,
        SR_ADMIN,
        PLAT_ADMIN,
        MANAGER,
        DEVELOPER,
        MANAGEMENT,
        OWNER,
        FOUNDER
    }

    public enum Mode {
        ONLINE_UNVERIFIED,
        OFFLINE_TEST
    }

    private static volatile Set<Rank> verifiedOnlineRanks = Collections.singleton(Rank.PUBLIC);
    private static volatile boolean onlineRankVerified = false;
    private static volatile Set<String> verifiedModEntitlements = Collections.emptySet();
    private static volatile java.util.Map<String, Boolean> verifiedModPermissions = Collections.emptyMap();
    private static volatile boolean modEntitlementsVerified = false;
    private static volatile java.util.Map<String, Boolean> verifiedCommandPermissions = Collections.emptyMap();
    private static volatile boolean commandPermissionsVerified = false;

    private PermissionService() {
    }

    public static Mode getMode() {
        return isOfflineTestSession() ? Mode.OFFLINE_TEST : Mode.ONLINE_UNVERIFIED;
    }

    public static boolean isOfflineTestSession() {
        try {
            Minecraft mc = Minecraft.getMinecraft();
            if (mc == null) {
                return false;
            }
            Session session = mc.getSession();
            if (session == null) {
                return false;
            }
            String token = session.getToken();
            return token == null || token.trim().isEmpty() || "0".equals(token);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * Called only by a future trusted community-rank adapter after it has
     * verified the signed-in user's rank with the existing Alpha community.
     */
    public static void setVerifiedOnlineRank(Rank rank) {
        if (rank == null) {
            clearVerifiedOnlineRank();
            return;
        }
        setVerifiedOnlineRanks(Collections.singleton(rank));
    }

    /** Sets the complete, authenticated set of ranks assigned to the signed-in account. */
    public static void setVerifiedOnlineRanks(Set<Rank> ranks) {
        if (ranks == null || ranks.isEmpty()) {
            verifiedOnlineRanks = Collections.singleton(Rank.PUBLIC);
            onlineRankVerified = false;
            return;
        }
        Set<Rank> safe = new HashSet<Rank>(ranks);
        safe.remove(null);
        if (safe.isEmpty()) {
            verifiedOnlineRanks = Collections.singleton(Rank.PUBLIC);
            onlineRankVerified = false;
            return;
        }
        verifiedOnlineRanks = Collections.unmodifiableSet(safe);
        onlineRankVerified = true;
    }

    public static Set<Rank> getVerifiedOnlineRanks() {
        return verifiedOnlineRanks;
    }

    /** True only after an authenticated community sync supplied the current rank set. */
    public static boolean isOnlineRankVerified() {
        return onlineRankVerified && !isOfflineTestSession();
    }

    public static void clearVerifiedOnlineRank() {
        verifiedOnlineRanks = Collections.singleton(Rank.PUBLIC);
        onlineRankVerified = false;
        clearVerifiedModEntitlements();
    }

    /**
     * Supplies the exact mod IDs returned by the authenticated Alpha permission API.
     * Call only after validating the response for the signed-in Alpha account.
     * Empty or missing responses fail closed for every non-public mod.
     */
    public static void setVerifiedModEntitlements(Set<String> modIds) {
        if (modIds == null) {
            clearVerifiedModEntitlements();
            return;
        }
        verifiedModEntitlements = Collections.unmodifiableSet(new HashSet<String>(modIds));
        java.util.Map<String, Boolean> permissions = new java.util.HashMap<String, Boolean>();
        for (String modId : modIds) {
            if (modId != null && !modId.trim().isEmpty()) permissions.put(modId, Boolean.TRUE);
        }
        verifiedModPermissions = Collections.unmodifiableMap(permissions);
        modEntitlementsVerified = true;
    }

    /** Installs the complete authenticated per-mod permission result, including explicit denials. */
    public static void setVerifiedModPermissions(java.util.Map<String, Boolean> permissions) {
        if (permissions == null) {
            clearVerifiedModEntitlements();
            return;
        }
        java.util.Map<String, Boolean> safe = new java.util.HashMap<String, Boolean>();
        Set<String> allowed = new HashSet<String>();
        for (java.util.Map.Entry<String, Boolean> entry : permissions.entrySet()) {
            String modId = entry.getKey();
            if (modId == null || modId.trim().isEmpty()) continue;
            boolean enabled = Boolean.TRUE.equals(entry.getValue());
            safe.put(modId, enabled);
            if (enabled) allowed.add(modId);
        }
        verifiedModPermissions = Collections.unmodifiableMap(safe);
        verifiedModEntitlements = Collections.unmodifiableSet(allowed);
        modEntitlementsVerified = true;
    }

    public static void clearVerifiedModEntitlements() {
        verifiedModEntitlements = Collections.emptySet();
        verifiedModPermissions = Collections.emptyMap();
        modEntitlementsVerified = false;
    }

    /** Checks one stable database mod_id, not a guessed rank hierarchy. */
    public static boolean hasModAccess(String modId) {
        if (modId == null || modId.trim().isEmpty()) return false;
        if (isOfflineTestSession()) return true;
        Boolean explicit = verifiedModPermissions.get(modId);
        if (explicit != null) return explicit.booleanValue();
        return modEntitlementsVerified && verifiedModEntitlements.contains(modId);
    }

    public static boolean hasExplicitModPermission(String modId) {
        return modId != null && verifiedModPermissions.containsKey(modId);
    }

    public static boolean areModEntitlementsVerified() {
        return modEntitlementsVerified;
    }

    /** Installs only explicitly configured command permissions returned by the authenticated API. */
    public static void setVerifiedCommandPermissions(java.util.Map<String, Boolean> permissions) {
        if (permissions == null) {
            clearVerifiedCommandPermissions();
            return;
        }
        java.util.Map<String, Boolean> safe = new java.util.HashMap<String, Boolean>();
        for (java.util.Map.Entry<String, Boolean> entry : permissions.entrySet()) {
            if (entry.getKey() != null && !entry.getKey().trim().isEmpty() && entry.getValue() != null) {
                safe.put(entry.getKey(), entry.getValue());
            }
        }
        // The Pixel Garden root permission grants every Pixel Garden sub-permission.
        // Explicit child permissions remain supported for accounts without the root grant.
        if (Boolean.TRUE.equals(safe.get("pixelgarden"))) {
            safe.put("menu.pixelgarden", Boolean.TRUE);
            safe.put("commands.pixelgarden", Boolean.TRUE);
            safe.put("pixelgarden.shop", Boolean.TRUE);
            safe.put("pixelgarden.upgrades", Boolean.TRUE);
            safe.put("pixelgarden.settings", Boolean.TRUE);
        }
        verifiedCommandPermissions = Collections.unmodifiableMap(safe);
        commandPermissionsVerified = true;
    }

    public static void clearVerifiedCommandPermissions() {
        verifiedCommandPermissions = Collections.emptyMap();
        commandPermissionsVerified = false;
    }

    /** Returns null when no server-side override/rank grant is configured for this permission. */
    public static Boolean getCommandPermissionOverride(String permissionKey) {
        if (!commandPermissionsVerified || permissionKey == null) return null;
        return verifiedCommandPermissions.get(permissionKey);
    }

    public static boolean hasCommandPermission(String permissionKey, boolean fallbackAllowed) {
        // Founder is the unrestricted top-level rank. Per-permission overrides must
        // never remove access from the Founder account.
        if (hasAccess(Rank.FOUNDER)) return true;
        Boolean explicit = getCommandPermissionOverride(permissionKey);
        return explicit == null ? fallbackAllowed : explicit.booleanValue();
    }

    public static boolean areCommandPermissionsVerified() {
        return commandPermissionsVerified;
    }

    public static Rank getEffectiveRank() {
        if (isOfflineTestSession()) {
            return Rank.FOUNDER;
        }
        if (!onlineRankVerified || verifiedOnlineRanks.isEmpty()) return Rank.PUBLIC;
        Rank strongest = Rank.PUBLIC;
        int strongestPriority = -1;
        for (Rank rank : verifiedOnlineRanks) {
            int priority = rankPriority(rank);
            if (priority > strongestPriority) {
                strongestPriority = priority;
                strongest = rank;
            }
        }
        return strongest;
    }

    /** StaffMods is available to staff ranks or accounts with an explicit staff-mod grant. */
    public static boolean hasStaffModsAccess() {
        Boolean commandOverride = getCommandPermissionOverride("staffmods.open");
        if (Boolean.TRUE.equals(commandOverride)) return true;
        if (commandPermissionsVerified) {
            for (java.util.Map.Entry<String, Boolean> entry : verifiedCommandPermissions.entrySet()) {
                if (entry.getKey().startsWith("staffmods.") && Boolean.TRUE.equals(entry.getValue())) return true;
            }
        }
        if (commandOverride != null) return false;
        if (hasAccess(Rank.T_MOD)) return true;
        if (!modEntitlementsVerified) return false;
        for (java.util.Map.Entry<String, Boolean> entry : verifiedModPermissions.entrySet()) {
            if (entry.getKey().startsWith("staff.") && Boolean.TRUE.equals(entry.getValue())) return true;
        }
        return false;
    }

    /** WorldEdit Survival access requires a verified Rogue-or-higher community rank. */
    public static boolean hasRogueOrHigherWorldEditAccess() {
        if (!isOnlineRankVerified() || verifiedOnlineRanks.isEmpty()) return false;
        int minimum = rankPriority(Rank.ROGUE);
        for (Rank rank : verifiedOnlineRanks) {
            if (rank != null && rankPriority(rank) >= minimum) return true;
        }
        return false;
    }

    public static boolean hasAccess(Rank required) {
        if (required == null) return false;
        Set<Rank> ranks = isOfflineTestSession()
                ? Collections.singleton(Rank.FOUNDER)
                : (onlineRankVerified ? verifiedOnlineRanks : Collections.singleton(Rank.PUBLIC));
        if (required == Rank.ANY_NON_MEMBER) {
            for (Rank actual : ranks) {
                if (actual != null && rankPriority(actual) > rankPriority(Rank.PUBLIC)) return true;
            }
            return false;
        }
        if (required == Rank.FOUNDER) return ranks.contains(Rank.FOUNDER);
        if (ranks.contains(Rank.FOUNDER) || ranks.contains(Rank.OWNER)) return true;
        if (required == Rank.PUBLIC) return true;
        if (required == Rank.DONATOR
                && (ranks.contains(Rank.ALPHA_PLUS)
                    || ranks.contains(Rank.ALPHA)
                    || ranks.contains(Rank.ELITE)
                    || ranks.contains(Rank.ROGUE)
                    || ranks.contains(Rank.SCOUT))) {
            return true;
        }
        // Partner may open the Donator category and all five Donator tier folders,
        // but does not inherit any staff permissions.
        if (ranks.contains(Rank.PARTNER)
                && (required == Rank.DONATOR || isDonatorRank(required))) {
            return true;
        }
        // Donator ranks inherit every lower Donator rank:
        // Scout < Rogue < Elite < Alpha < Alpha+.
        if (isDonatorRank(required)) {
            for (Rank actual : ranks) {
                if (isDonatorRank(actual) && donatorRankLevel(actual) >= donatorRankLevel(required)) {
                    return true;
                }
            }
        }
        for (Rank actual : ranks) {
            if (actual == required) return true;
            if (actual == Rank.BETA || actual == Rank.DONATOR) continue;
            int actualLevel = staffLevel(actual);
            int requiredLevel = staffLevel(required);
            if (actualLevel >= 0 && requiredLevel >= 0 && actualLevel >= requiredLevel) return true;
        }
        return false;
    }

    /** True when the verified account has a Donator rank above the requested tier. */
    public static boolean hasHigherDonatorRankThan(Rank required) {
        if (!isDonatorRank(required)) return false;
        Set<Rank> ranks = isOfflineTestSession()
                ? Collections.singleton(Rank.FOUNDER)
                : (onlineRankVerified ? verifiedOnlineRanks : Collections.singleton(Rank.PUBLIC));
        for (Rank actual : ranks) {
            if (isDonatorRank(actual) && donatorRankLevel(actual) > donatorRankLevel(required)) return true;
        }
        return false;
    }

    private static boolean isDonatorRank(Rank rank) {
        return rank == Rank.SCOUT || rank == Rank.ROGUE || rank == Rank.ELITE
                || rank == Rank.ALPHA || rank == Rank.ALPHA_PLUS;
    }

    private static int donatorRankLevel(Rank rank) {
        switch (rank) {
            case SCOUT: return 1;
            case ROGUE: return 2;
            case ELITE: return 3;
            case ALPHA: return 4;
            case ALPHA_PLUS: return 5;
            default: return -1;
        }
    }

    /** Staff-only inheritance order. Supporter ranks never inherit staff access. */
    private static int staffLevel(Rank rank) {
        switch (rank) {
            case T_MOD: return 1;
            case MOD: return 2;
            case SR_MOD: return 3;
            case ADMIN: return 4;
            case SR_ADMIN: return 5;
            case PLAT_ADMIN:
            case MANAGEMENT: return 6; // Legacy key maps to Platform Admin.
            case MANAGER: return 7;
            case DEVELOPER: return 8;
            case OWNER: return 9;
            case FOUNDER: return 10;
            default: return -1;
        }
    }

    /** Pixel Garden is available only to authenticated accounts at Scout rank or higher. */
    public static boolean hasPixelGardenRankAccess() {
        if (isOfflineTestSession()) return true;
        if (!onlineRankVerified || verifiedOnlineRanks.isEmpty()) return false;
        for (Rank rank : verifiedOnlineRanks) {
            if (rank != null && rankPriority(rank) >= rankPriority(Rank.SCOUT)) return true;
        }
        return false;
    }

    /** Canonical Alpha Community ordering: higher value means higher displayed rank. */
    private static int rankPriority(Rank rank) {
        switch (rank) {
            case FOUNDER: return 21;
            case OWNER: return 20;
            case DEVELOPER: return 19;
            case MANAGER: return 18;
            case PLAT_ADMIN:
            case MANAGEMENT: return 17;
            case SR_ADMIN: return 16;
            case ADMIN: return 15;
            case SR_MOD: return 14;
            case MOD: return 13;
            case T_MOD: return 12;
            case PARTNER: return 11;
            case FAMOUS: return 10;
            case MEDIA: return 9;
            case THE_NIBBLER: return 8;
            case BETA: return 7; // Beta Tester ranks immediately below The Nibbler.
            case ALPHA_PLUS: return 6;
            case ALPHA: return 5;
            case ELITE: return 4;
            case ROGUE: return 3;
            case SCOUT: return 2;
            case DONATOR: return 1; // Legacy compatibility only.
            case PUBLIC: return 0; // Member.
            default: return -1;
        }
    }

    public static String getStatusText() {
        if (isOfflineTestSession()) {
            return "FOUNDER OFFLINE TEST";
        }
        if (!modEntitlementsVerified) {
            return "MOD PERMISSIONS NOT VERIFIED";
        }
        if (!onlineRankVerified) {
            return "COMMUNITY RANK NOT VERIFIED";
        }
        return getEffectiveRank().name();
    }
}