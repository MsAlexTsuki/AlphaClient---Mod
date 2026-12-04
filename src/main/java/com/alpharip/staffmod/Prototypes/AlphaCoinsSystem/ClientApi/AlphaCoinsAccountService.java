package com.alpharip.staffmod.alphacoins.clientapi;

import com.alpharip.staffmod.permissions.SupabaseCommunityService;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Authenticated client adapter for the shared AlphaCoins wallet.
 *
 * All operations use the current Alpha Account's Supabase Auth UUID. That UUID
 * is also the accountId expected by AlphaLevelSystem.AccountLevelProfile.
 * The client never writes wallet balances or transaction rows directly:
 * purchases go through the database's atomic, idempotent spend RPC.
 */
public final class AlphaCoinsAccountService {
    private static final String SUPABASE_URL = "https://lescvpixttmmbnaluidd.supabase.co";
    private static final String PUBLISHABLE_KEY = "sb_publishable_DEeIl6IL4mPXiEx6SaJ3EQ_OvNhEPP8";

    private AlphaCoinsAccountService() {
    }

    /** Returns the stable Alpha Account UUID currently signed in to AlphaClient. */
    public static String getAccountId() {
        return requireSession().accountId;
    }

    /** Loads the signed-in Alpha Account's shared wallet balance. */
    public static AlphaCoinsWalletSnapshot getWallet() throws Exception {
        Session session = requireSession();
        JsonElement response = requestRpc("get_my_alpha_coins_wallet", new JsonObject(), session.accessToken);
        if (!response.isJsonArray()) {
            throw new IllegalStateException("AlphaCoins returned an unexpected wallet response.");
        }

        JsonArray rows = response.getAsJsonArray();
        if (rows.size() == 0) {
            throw new IllegalStateException("The AlphaCoins wallet has not been created for this Alpha Account.");
        }

        JsonObject row = rows.get(0).getAsJsonObject();
        String accountId = requiredString(row, "account_id");
        if (!session.accountId.equals(accountId)) {
            throw new IllegalStateException("The AlphaCoins wallet belongs to a different Alpha Account.");
        }

        return new AlphaCoinsWalletSnapshot(
                accountId,
                requiredLong(row, "balance"),
                optionalString(row, "updated_at")
        );
    }

    /** Loads the latest transaction entries for the signed-in Alpha Account. */
    public static List<AlphaCoinsTransaction> getTransactions(int limit) throws Exception {
        Session session = requireSession();
        int boundedLimit = Math.max(1, Math.min(100, limit));

        JsonObject payload = new JsonObject();
        payload.addProperty("p_limit", boundedLimit);

        JsonElement response = requestRpc(
                "get_my_alpha_coins_transactions",
                payload,
                session.accessToken
        );
        if (!response.isJsonArray()) {
            throw new IllegalStateException("AlphaCoins returned an unexpected transaction response.");
        }

        JsonArray rows = response.getAsJsonArray();
        List<AlphaCoinsTransaction> transactions = new ArrayList<AlphaCoinsTransaction>();
        for (JsonElement element : rows) {
            if (element == null || !element.isJsonObject()) continue;
            JsonObject row = element.getAsJsonObject();
            transactions.add(new AlphaCoinsTransaction(
                    requiredString(row, "id"),
                    requiredString(row, "transaction_type"),
                    requiredLong(row, "amount"),
                    requiredLong(row, "balance_after"),
                    optionalString(row, "reference_id"),
                    optionalString(row, "description"),
                    optionalString(row, "created_at")
            ));
        }
        return Collections.unmodifiableList(transactions);
    }

    /**
     * Atomically debits AlphaCoins for a purchase.
     *
     * requestId must be generated once per checkout and reused for retries. The
     * database rejects reuse of that ID for a different item or amount.
     */
    public static AlphaCoinsPaymentResult spend(String itemId, long amount,
                                                String requestId, String description) throws Exception {
        Session session = requireSession();

        if (itemId == null || !itemId.matches("[a-zA-Z0-9._:-]{1,120}")) {
            throw new IllegalArgumentException("Invalid Alpha Store item ID.");
        }
        if (amount <= 0L) {
            throw new IllegalArgumentException("AlphaCoins payment amount must be positive.");
        }
        if (requestId == null || requestId.trim().isEmpty()) {
            throw new IllegalArgumentException("A stable payment request ID is required.");
        }

        String canonicalRequestId;
        try {
            canonicalRequestId = UUID.fromString(requestId.trim()).toString();
        } catch (IllegalArgumentException invalidId) {
            throw new IllegalArgumentException("Payment request ID must be a UUID.", invalidId);
        }
        if (!canonicalRequestId.equalsIgnoreCase(requestId.trim())) {
            throw new IllegalArgumentException("Payment request ID must use the standard UUID format.");
        }

        String safeDescription = description == null ? "" : description.trim();
        if (safeDescription.length() > 200) {
            throw new IllegalArgumentException("Payment description is too long.");
        }

        JsonObject payload = new JsonObject();
        payload.addProperty("p_request_id", canonicalRequestId);
        payload.addProperty("p_item_id", itemId);
        payload.addProperty("p_amount", amount);
        payload.addProperty("p_description", safeDescription);

        JsonElement response = requestRpc("spend_alpha_coins", payload, session.accessToken);
        if (!response.isJsonObject()) {
            throw new IllegalStateException("AlphaCoins returned an unexpected payment response.");
        }

        JsonObject result = response.getAsJsonObject();
        String returnedAccountId = requiredString(result, "account_id");
        if (!session.accountId.equals(returnedAccountId)) {
            throw new IllegalStateException("The payment response belongs to a different Alpha Account.");
        }

        return new AlphaCoinsPaymentResult(
                requiredString(result, "status"),
                optionalString(result, "transaction_id"),
                returnedAccountId,
                optionalString(result, "item_id"),
                requiredLong(result, "amount"),
                requiredLong(result, "balance")
        );
    }

    private static Session requireSession() {
        String accountId = SupabaseCommunityService.getSignedInUserId();
        String accessToken = SupabaseCommunityService.getClanAccessToken();

        if (accountId == null || accountId.trim().isEmpty()
                || accessToken == null || accessToken.trim().isEmpty()) {
            throw new IllegalStateException("Sign in to your Alpha Account to use AlphaCoins.");
        }

        String canonicalAccountId;
        try {
            canonicalAccountId = UUID.fromString(accountId.trim()).toString();
        } catch (IllegalArgumentException invalidAccountId) {
            throw new IllegalStateException("The signed-in Alpha Account ID is invalid.", invalidAccountId);
        }

        return new Session(canonicalAccountId, accessToken);
    }

    private static JsonElement requestRpc(String functionName, JsonObject payload,
                                          String accessToken) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(
                SUPABASE_URL + "/rest/v1/rpc/" + functionName
        ).openConnection();

        try {
            connection.setRequestMethod("POST");
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(8000);
            connection.setDoOutput(true);
            connection.setRequestProperty("apikey", PUBLISHABLE_KEY);
            connection.setRequestProperty("Authorization", "Bearer " + accessToken);
            connection.setRequestProperty("Accept", "application/json");
            connection.setRequestProperty("Content-Type", "application/json");

            byte[] body = payload.toString().getBytes(StandardCharsets.UTF_8);
            connection.setRequestProperty("Content-Length", String.valueOf(body.length));

            OutputStream output = connection.getOutputStream();
            try {
                output.write(body);
            } finally {
                output.close();
            }

            int statusCode = connection.getResponseCode();
            InputStream stream = statusCode >= 200 && statusCode < 300
                    ? connection.getInputStream() : connection.getErrorStream();
            String responseBody = readBody(stream);

            if (statusCode < 200 || statusCode >= 300) {
                throw new IllegalStateException(
                        "AlphaCoins request failed with HTTP " + statusCode
                                + (responseBody.isEmpty() ? "." : ": " + responseBody)
                );
            }

            if (responseBody.trim().isEmpty()) {
                throw new IllegalStateException("AlphaCoins returned an empty response.");
            }
            return new JsonParser().parse(responseBody);
        } finally {
            connection.disconnect();
        }
    }

    private static String readBody(InputStream stream) throws Exception {
        if (stream == null) return "";
        StringBuilder body = new StringBuilder();
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        try {
            String line;
            while ((line = reader.readLine()) != null) body.append(line);
        } finally {
            reader.close();
        }
        return body.toString();
    }

    private static String requiredString(JsonObject object, String key) {
        String value = optionalString(object, key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("AlphaCoins response is missing " + key + ".");
        }
        return value;
    }

    private static String optionalString(JsonObject object, String key) {
        JsonElement value = object.get(key);
        return value == null || value.isJsonNull() ? null : value.getAsString();
    }

    private static long requiredLong(JsonObject object, String key) {
        JsonElement value = object.get(key);
        if (value == null || value.isJsonNull()) {
            throw new IllegalStateException("AlphaCoins response is missing " + key + ".");
        }
        return value.getAsLong();
    }

    private static final class Session {
        private final String accountId;
        private final String accessToken;

        private Session(String accountId, String accessToken) {
            this.accountId = accountId;
            this.accessToken = accessToken;
        }
    }
}
