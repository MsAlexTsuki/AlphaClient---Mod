package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * Durable local path store using a versioned Java Properties document.
 * The caller supplies the file location; no Minecraft directory is assumed.
 */
public final class FileBreadcrumbPathStore implements BreadcrumbPathStore {
    private static final String VERSION = "1";
    private final File file;
    private final Map<String, BreadcrumbPath> paths = new LinkedHashMap<String, BreadcrumbPath>();
    private boolean loaded;

    public FileBreadcrumbPathStore(File file) {
        if (file == null) {
            throw new IllegalArgumentException("A storage file is required.");
        }
        this.file = file;
    }

    public synchronized void save(BreadcrumbPath path) {
        if (path == null) {
            throw new IllegalArgumentException("path is required.");
        }
        loadIfNeeded();
        BreadcrumbPath previous = paths.put(path.getId(), path);
        try {
            persist();
        } catch (RuntimeException exception) {
            if (previous == null) {
                paths.remove(path.getId());
            } else {
                paths.put(path.getId(), previous);
            }
            throw exception;
        }
    }

    public synchronized BreadcrumbPath find(String id) {
        loadIfNeeded();
        return paths.get(id);
    }

    public synchronized List<BreadcrumbPath> getAll() {
        loadIfNeeded();
        return Collections.unmodifiableList(new ArrayList<BreadcrumbPath>(paths.values()));
    }

    public synchronized boolean delete(String id) {
        loadIfNeeded();
        BreadcrumbPath removed = paths.remove(id);
        if (removed == null) {
            return false;
        }
        try {
            persist();
            return true;
        } catch (RuntimeException exception) {
            paths.put(id, removed);
            throw exception;
        }
    }

    public synchronized void clear() {
        loadIfNeeded();
        Map<String, BreadcrumbPath> previous = new LinkedHashMap<String, BreadcrumbPath>(paths);
        paths.clear();
        try {
            persist();
        } catch (RuntimeException exception) {
            paths.putAll(previous);
            throw exception;
        }
    }

    private void loadIfNeeded() {
        if (loaded) {
            return;
        }
        loaded = true;
        if (!file.isFile()) {
            return;
        }

        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream(file)) {
            properties.load(input);
            String version = properties.getProperty("format.version");
            if (!VERSION.equals(version)) {
                throw new IOException("Unsupported breadcrumb file version: " + version);
            }
            int pathCount = integer(properties, "path.count");
            if (pathCount < 0) {
                throw new IOException("Negative path count in breadcrumb file.");
            }
            Map<String, BreadcrumbPath> restored = new LinkedHashMap<String, BreadcrumbPath>();
            for (int pathIndex = 0; pathIndex < pathCount; pathIndex++) {
                BreadcrumbPath path = readPath(properties, pathIndex);
                if (restored.put(path.getId(), path) != null) {
                    throw new IOException("Duplicate path id: " + path.getId());
                }
            }
            paths.putAll(restored);
        } catch (Exception exception) {
            loaded = false;
            throw new IllegalStateException("Could not load breadcrumb paths; the existing file was left untouched.", exception);
        }
    }

    private BreadcrumbPath readPath(Properties properties, int index) throws IOException {
        String prefix = "path." + index + ".";
        String id = required(properties, prefix + "id");
        String name = required(properties, prefix + "name");
        String server = required(properties, prefix + "server");
        String worldName = properties.getProperty(prefix + "world", "");
        int dimension = integer(properties, prefix + "dimension");
        long started = longValue(properties, prefix + "started");
        long ended = longValue(properties, prefix + "ended");
        int pointCount = integer(properties, prefix + "point.count");
        if (pointCount < 0) {
            throw new IOException("Negative point count for path " + id);
        }

        List<BreadcrumbPoint> points = new ArrayList<BreadcrumbPoint>();
        for (int pointIndex = 0; pointIndex < pointCount; pointIndex++) {
            String pointPrefix = prefix + "point." + pointIndex + ".";
            int sequence = integer(properties, pointPrefix + "sequence");
            double x = decimal(properties, pointPrefix + "x");
            double y = decimal(properties, pointPrefix + "y");
            double z = decimal(properties, pointPrefix + "z");
            long timestamp = longValue(properties, pointPrefix + "time");
            points.add(new BreadcrumbPoint(sequence, new BreadcrumbPosition(x, y, z), timestamp));
        }

        return new BreadcrumbPath(id, name,
                new BreadcrumbWorldContext(server, dimension, worldName),
                started, ended, points);
    }

    private void persist() {
        Properties properties = new Properties();
        properties.setProperty("format.version", VERSION);
        properties.setProperty("path.count", String.valueOf(paths.size()));
        int pathIndex = 0;
        for (BreadcrumbPath path : paths.values()) {
            String prefix = "path." + pathIndex++ + ".";
            properties.setProperty(prefix + "id", path.getId());
            properties.setProperty(prefix + "name", path.getName());
            properties.setProperty(prefix + "server", path.getWorld().getServerKey());
            properties.setProperty(prefix + "world", path.getWorld().getWorldName());
            properties.setProperty(prefix + "dimension", String.valueOf(path.getWorld().getDimensionId()));
            properties.setProperty(prefix + "started", String.valueOf(path.getStartedAtMillis()));
            properties.setProperty(prefix + "ended", String.valueOf(path.getEndedAtMillis()));
            properties.setProperty(prefix + "point.count", String.valueOf(path.getPoints().size()));

            int pointIndex = 0;
            for (BreadcrumbPoint point : path.getPoints()) {
                String pointPrefix = prefix + "point." + pointIndex++ + ".";
                BreadcrumbPosition position = point.getPosition();
                properties.setProperty(pointPrefix + "sequence", String.valueOf(point.getSequence()));
                properties.setProperty(pointPrefix + "x", String.valueOf(position.getX()));
                properties.setProperty(pointPrefix + "y", String.valueOf(position.getY()));
                properties.setProperty(pointPrefix + "z", String.valueOf(position.getZ()));
                properties.setProperty(pointPrefix + "time", String.valueOf(point.getCapturedAtMillis()));
            }
        }

        File parent = file.getAbsoluteFile().getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs() && !parent.isDirectory()) {
            throw new IllegalStateException("Could not create breadcrumb storage directory: " + parent);
        }
        File temporary = new File(file.getAbsolutePath() + ".tmp");
        try {
            try (FileOutputStream output = new FileOutputStream(temporary)) {
                properties.store(output, "AlphaClient Breadcrumb Path Recorder");
            }
            try {
                Files.move(temporary.toPath(), file.toPath(),
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save breadcrumb paths.", exception);
        } finally {
            if (temporary.exists()) {
                temporary.delete();
            }
        }
    }

    private static String required(Properties properties, String key) throws IOException {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IOException("Missing required property: " + key);
        }
        return value;
    }

    private static int integer(Properties properties, String key) throws IOException {
        try {
            return Integer.parseInt(required(properties, key));
        } catch (NumberFormatException exception) {
            throw new IOException("Invalid integer property: " + key, exception);
        }
    }

    private static long longValue(Properties properties, String key) throws IOException {
        try {
            return Long.parseLong(required(properties, key));
        } catch (NumberFormatException exception) {
            throw new IOException("Invalid long property: " + key, exception);
        }
    }

    private static double decimal(Properties properties, String key) throws IOException {
        try {
            double value = Double.parseDouble(required(properties, key));
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new NumberFormatException("Non-finite value.");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IOException("Invalid coordinate property: " + key, exception);
        }
    }
}
