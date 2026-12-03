package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core;

public final class WalletOperationResult {
    public enum Status { SUCCESS, REJECTED, DUPLICATE, NOT_FOUND }
    private final Status status; private final String message; private final WalletTransaction transaction;
    private WalletOperationResult(Status status, String message, WalletTransaction transaction) { this.status=status; this.message=message; this.transaction=transaction; }
    public static WalletOperationResult of(Status status, String message, WalletTransaction transaction) { return new WalletOperationResult(status,message,transaction); }
    public Status status() { return status; } public String message() { return message; } public WalletTransaction transaction() { return transaction; }
    public boolean successful() { return status == Status.SUCCESS; }
}
