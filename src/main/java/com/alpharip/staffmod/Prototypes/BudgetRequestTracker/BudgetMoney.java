package com.alpharip.staffmod.prototypes.budget;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/** Exact decimal amount paired with a normalized three-letter currency code. */
public final class BudgetMoney implements Comparable<BudgetMoney> {
    private final BigDecimal amount;
    private final String currency;

    public BudgetMoney(BigDecimal amount, String currency) {
        if (amount == null || currency == null || !currency.trim().matches("[A-Za-z]{3}")) {
            throw new IllegalArgumentException("A decimal amount and three-letter currency are required.");
        }
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
        this.currency = currency.trim().toUpperCase(Locale.ROOT);
    }

    public static BudgetMoney of(String amount, String currency) {
        return new BudgetMoney(new BigDecimal(amount), currency);
    }

    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }

    public BudgetMoney add(BudgetMoney other) {
        requireSameCurrency(other);
        return new BudgetMoney(amount.add(other.amount), currency);
    }

    public BudgetMoney subtract(BudgetMoney other) {
        requireSameCurrency(other);
        return new BudgetMoney(amount.subtract(other.amount), currency);
    }

    public boolean isNegative() { return amount.signum() < 0; }
    public boolean isZeroOrPositive() { return amount.signum() >= 0; }

    public boolean isGreaterThan(BudgetMoney other) {
        requireSameCurrency(other);
        return amount.compareTo(other.amount) > 0;
    }

    public int compareTo(BudgetMoney other) {
        requireSameCurrency(other);
        return amount.compareTo(other.amount);
    }

    private void requireSameCurrency(BudgetMoney other) {
        if (other == null || !currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch.");
        }
    }

    @Override
    public String toString() { return currency + " " + amount.toPlainString(); }
}
