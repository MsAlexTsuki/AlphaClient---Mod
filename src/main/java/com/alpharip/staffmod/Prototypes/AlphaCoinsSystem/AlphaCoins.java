package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.WalletService;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.InMemoryWalletRepository;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.FileWalletRepository;
import java.nio.file.Path;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.WalletRepository;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations.VaultService;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations.HoldService;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.operations.TransferService;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.commerce.CheckoutService;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.rules.WalletPolicyEngine;

/** Composition root for the standalone AlphaCoins prototype. */
public final class AlphaCoins {
    private final WalletRepository wallets;
    private final WalletService walletService;
    private final VaultService vaultService;
    private final HoldService holdService;
    private final TransferService transferService;
    private final CheckoutService checkoutService;
    private final WalletPolicyEngine policyEngine;

    public AlphaCoins() { this(new InMemoryWalletRepository()); }

    /** Creates a persistent local instance using a caller-selected data directory. */
    public AlphaCoins(Path walletDirectory) { this(new FileWalletRepository(walletDirectory)); }

    public AlphaCoins(WalletRepository wallets) {
        if (wallets == null) throw new IllegalArgumentException("wallets");
        this.wallets = wallets;
        this.policyEngine = new WalletPolicyEngine();
        this.walletService = new WalletService(wallets, policyEngine);
        this.vaultService = new VaultService(wallets, policyEngine);
        this.holdService = new HoldService(wallets, policyEngine);
        this.transferService = new TransferService(wallets, policyEngine);
        this.checkoutService = new CheckoutService(wallets, policyEngine);
    }

    public WalletRepository wallets() { return wallets; }
    public WalletService wallet() { return walletService; }
    public VaultService vaults() { return vaultService; }
    public HoldService holds() { return holdService; }
    public TransferService transfers() { return transferService; }
    public CheckoutService checkout() { return checkoutService; }
    public WalletPolicyEngine policies() { return policyEngine; }
}
