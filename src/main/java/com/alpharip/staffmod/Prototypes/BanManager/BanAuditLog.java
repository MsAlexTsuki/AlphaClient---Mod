package com.alpharip.staffmod.Prototypes.BanManager;

import java.util.List;
/** Audit storage boundary. */
public interface BanAuditLog { void append(BanAuditEntry entry); List<BanAuditEntry> snapshot(); }
