package com.alpharip.staffmod.Prototypes.StaffQuietHours;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.EnumSet;
import java.util.Properties;
import java.util.Set;

/** Versioned local properties persistence. The caller supplies the file path. */
public final class QuietHoursStorage {
    private static final String VERSION = "1";

    public void save(Path file, QuietHoursConfig config) throws QuietHoursStorageException {
        if (file == null || config == null) throw new IllegalArgumentException("file and config required");
        Path absolute = file.toAbsolutePath();
        Path parent = absolute.getParent();
        Path temp = null;
        try {
            if (parent != null) Files.createDirectories(parent);
            Properties p = new Properties();
            p.setProperty("version", VERSION);
            p.setProperty("enabled", Boolean.toString(config.isEnabled()));
            p.setProperty("start", config.getStart().toString());
            p.setProperty("end", config.getEnd().toString());
            p.setProperty("zone", config.getZone().getId());
            p.setProperty("days", joinDays(config.getActiveDays()));
            p.setProperty("allowCritical", Boolean.toString(config.isAllowCriticalNotifications()));
            temp = Files.createTempFile(parent, absolute.getFileName().toString(), ".tmp");
            try (OutputStream out = Files.newOutputStream(temp)) { p.store(out, "Alpha Staff Quiet Hours"); }
            try {
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception ex) {
            if (temp != null) try { Files.deleteIfExists(temp); } catch (IOException ignored) { }
            throw new QuietHoursStorageException("Could not save quiet-hours settings", ex);
        }
    }

    public QuietHoursConfig load(Path file) throws QuietHoursStorageException {
        if (file == null) throw new IllegalArgumentException("file");
        if (!Files.exists(file)) return QuietHoursConfig.disabled();
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(file)) {
            p.load(in);
            if (!VERSION.equals(p.getProperty("version"))) throw new IOException("Unsupported settings version");
            Set<DayOfWeek> days = EnumSet.noneOf(DayOfWeek.class);
            String rawDays = p.getProperty("days", "");
            if (!rawDays.trim().isEmpty()) for (String value : rawDays.split(",")) days.add(DayOfWeek.valueOf(value));
            return new QuietHoursConfig(Boolean.parseBoolean(p.getProperty("enabled")),
                    LocalTime.parse(p.getProperty("start")), LocalTime.parse(p.getProperty("end")),
                    ZoneId.of(p.getProperty("zone")), days,
                    Boolean.parseBoolean(p.getProperty("allowCritical", "true")));
        } catch (Exception ex) {
            throw new QuietHoursStorageException("Could not load quiet-hours settings", ex);
        }
    }

    private String joinDays(Set<DayOfWeek> days) {
        StringBuilder out = new StringBuilder();
        for (DayOfWeek day : DayOfWeek.values()) {
            if (days.contains(day)) {
                if (out.length() > 0) out.append(',');
                out.append(day.name());
            }
        }
        return out.toString();
    }
}
