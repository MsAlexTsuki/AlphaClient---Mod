package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;

/** Versioned, atomic local wallet storage. The caller chooses the directory. */
public final class FileWalletRepository implements WalletRepository {
    private static final String VERSION = "1";
    private final Path directory;
    private final Map<String, Wallet> cache = new LinkedHashMap<String, Wallet>();

    public FileWalletRepository(Path directory) {
        if (directory == null) throw new IllegalArgumentException("directory");
        this.directory = directory;
    }

    @Override public synchronized Wallet getOrCreate(String accountId) {
        if (accountId == null || accountId.trim().isEmpty()) throw new IllegalArgumentException("accountId");
        Wallet cached = cache.get(accountId);
        if (cached != null) return cached;
        Path file = fileFor(accountId);
        Wallet loaded = Files.exists(file) ? read(file, accountId) : new Wallet(accountId);
        cache.put(accountId, loaded);
        return loaded;
    }

    @Override public synchronized void save(Wallet wallet) {
        if (wallet == null) throw new IllegalArgumentException("wallet");
        try {
            Files.createDirectories(directory);
            Properties data = new Properties();
            data.setProperty("version", VERSION);
            data.setProperty("account", wallet.accountId());
            data.setProperty("balance", Long.toString(wallet.balance().value()));
            data.setProperty("reserved", Long.toString(wallet.reserved().value()));
            Set<String> requests = wallet.processedRequests();
            data.setProperty("request.count", Integer.toString(requests.size()));
            int requestIndex = 0;
            for (String request : requests) data.setProperty("request." + requestIndex++, request);
            List<WalletTransaction> journal = wallet.journal();
            data.setProperty("transaction.count", Integer.toString(journal.size()));
            for (int i = 0; i < journal.size(); i++) {
                WalletTransaction tx = journal.get(i);
                String prefix = "transaction." + i + ".";
                data.setProperty(prefix + "id", tx.id());
                data.setProperty(prefix + "account", tx.accountId());
                data.setProperty(prefix + "kind", tx.kind().name());
                data.setProperty(prefix + "amount", Long.toString(tx.amount().value()));
                data.setProperty(prefix + "balance", Long.toString(tx.balanceAfter().value()));
                data.setProperty(prefix + "reference", tx.reference());
                data.setProperty(prefix + "description", tx.description());
                data.setProperty(prefix + "created", tx.createdAt().toString());
            }
            Path target = fileFor(wallet.accountId());
            Path temporary = Files.createTempFile(directory, "alphacoins-", ".tmp");
            try {
                try (Writer writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
                    data.store(writer, "AlphaCoins wallet; format " + VERSION);
                }
                try {
                    Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException ignored) {
                    Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temporary);
            }
            cache.put(wallet.accountId(), wallet);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not save AlphaCoins wallet " + wallet.accountId(), ex);
        }
    }

    @Override public synchronized Collection<Wallet> all() {
        List<Wallet> result = new ArrayList<Wallet>();
        if (!Files.isDirectory(directory)) return Collections.unmodifiableList(result);
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory, "*.wallet")) {
            for (Path file : stream) {
                Properties data = loadProperties(file);
                String account = required(data, "account");
                result.add(getOrCreate(account));
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Could not list AlphaCoins wallets", ex);
        }
        return Collections.unmodifiableList(result);
    }

    private Wallet read(Path file, String expectedAccount) {
        Properties data = loadProperties(file);
        if (!VERSION.equals(required(data, "version"))) throw new IllegalStateException("Unsupported AlphaCoins wallet format");
        String account = required(data, "account");
        if (!expectedAccount.equals(account)) throw new IllegalStateException("Wallet filename/account mismatch");
        CoinAmount balance = CoinAmount.of(Long.parseLong(required(data, "balance")));
        CoinAmount reserved = CoinAmount.of(Long.parseLong(required(data, "reserved")));
        int requestCount = Integer.parseInt(data.getProperty("request.count", "0"));
        Set<String> requests = new LinkedHashSet<String>();
        for (int i = 0; i < requestCount; i++) requests.add(required(data, "request." + i));
        int transactionCount = Integer.parseInt(data.getProperty("transaction.count", "0"));
        List<WalletTransaction> journal = new ArrayList<WalletTransaction>();
        for (int i = 0; i < transactionCount; i++) {
            String prefix = "transaction." + i + ".";
            journal.add(new WalletTransaction(required(data, prefix + "id"), required(data, prefix + "account"),
                    WalletTransaction.Kind.valueOf(required(data, prefix + "kind")),
                    CoinAmount.of(Long.parseLong(required(data, prefix + "amount"))),
                    CoinAmount.of(Long.parseLong(required(data, prefix + "balance"))),
                    data.getProperty(prefix + "reference", ""), data.getProperty(prefix + "description", ""),
                    Instant.parse(required(data, prefix + "created"))));
        }
        return new Wallet(account, balance, reserved, journal, requests);
    }

    private Properties loadProperties(Path file) {
        Properties data = new Properties();
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            data.load(reader);
            return data;
        } catch (IOException ex) {
            throw new IllegalStateException("Could not read AlphaCoins wallet file " + file, ex);
        }
    }

    private Path fileFor(String accountId) {
        String encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(accountId.getBytes(StandardCharsets.UTF_8));
        return directory.resolve(encoded + ".wallet");
    }

    private static String required(Properties data, String key) {
        String value = data.getProperty(key);
        if (value == null) throw new IllegalStateException("Missing wallet field: " + key);
        return value;
    }
}
