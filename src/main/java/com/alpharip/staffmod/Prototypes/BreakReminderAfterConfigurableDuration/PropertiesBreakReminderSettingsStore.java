package com.alpharip.staffmod.prototypes.breakreminder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/** Local Properties persistence; the caller explicitly supplies the file location. */
public final class PropertiesBreakReminderSettingsStore implements BreakReminderSettingsStore {
    private final File file;

    public PropertiesBreakReminderSettingsStore(File file) {
        if (file == null) throw new IllegalArgumentException("file is required.");
        this.file = file;
    }

    @Override
    public synchronized BreakReminderSettings load() {
        if (!file.isFile()) return BreakReminderSettings.defaults();
        Properties values = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            values.load(input);
            BreakReminderSettings settings = new BreakReminderSettings(
                    Boolean.parseBoolean(values.getProperty("enabled", "true")),
                    Integer.parseInt(values.getProperty("intervalSeconds", "60")),
                    Integer.parseInt(values.getProperty("snoozeSeconds", "600")),
                    Integer.parseInt(values.getProperty("maximumSnoozes", "3")),
                    values.getProperty("schedule", ""),
                    values.getProperty("filePath", ""),
                    Boolean.parseBoolean(values.getProperty("resetTimerAfterReminder", "true")));
            BreakReminderSettingsValidation validation = new BreakReminderSettingsValidator().validate(settings);
            if (!validation.isValid()) throw new IllegalStateException(validation.getIssues().get(0).getMessage());
            return settings;
        } catch (IOException | NumberFormatException exception) {
            throw new IllegalStateException("Could not load break reminder settings.", exception);
        }
    }

    @Override
    public synchronized void save(BreakReminderSettings settings) {
        BreakReminderSettingsValidation validation = new BreakReminderSettingsValidator().validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getIssues().get(0).getMessage());
        File parent = file.getAbsoluteFile().getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IllegalStateException("Could not create settings directory.");
        }
        Properties values = new Properties();
        values.setProperty("enabled", Boolean.toString(settings.isEnabled()));
        values.setProperty("intervalSeconds", Integer.toString(settings.getIntervalSeconds()));
        values.setProperty("snoozeSeconds", Integer.toString(settings.getSnoozeSeconds()));
        values.setProperty("maximumSnoozes", Integer.toString(settings.getMaximumSnoozes()));
        values.setProperty("schedule", settings.getSchedule());
        values.setProperty("filePath", settings.getFilePath());
        values.setProperty("resetTimerAfterReminder", Boolean.toString(settings.isResetTimerAfterReminder()));
        File temporary = new File(file.getPath() + ".tmp");
        try (FileOutputStream output = new FileOutputStream(temporary)) {
            values.store(output, "AlphaClient break reminder settings");
        } catch (IOException exception) {
            throw new IllegalStateException("Could not write temporary settings file.", exception);
        }
        if (file.exists() && !file.delete()) {
            temporary.delete();
            throw new IllegalStateException("Could not replace existing settings file.");
        }
        if (!temporary.renameTo(file)) {
            temporary.delete();
            throw new IllegalStateException("Could not move settings file into place.");
        }
    }
}
