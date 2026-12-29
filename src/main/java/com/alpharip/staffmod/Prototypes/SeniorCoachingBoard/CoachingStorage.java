package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Versioned JSON storage. A failed read never replaces or truncates the source file. */
final class CoachingStorage {
    private static final int VERSION = 1;
    private final Path file;

    CoachingStorage(File file) {
        if (file == null) throw new IllegalArgumentException("Storage file is required");
        this.file = file.toPath().toAbsolutePath();
    }

    List<CoachingRecord> load() throws IOException {
        List<CoachingRecord> records = new ArrayList<CoachingRecord>();
        if (Files.notExists(file)) return records;
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            JsonObject root = new JsonParser().parse(reader).getAsJsonObject();
            if (root.get("version").getAsInt() != VERSION)
                throw new IOException("Unsupported coaching data version");
            JsonArray array = root.getAsJsonArray("records");
            if (array == null) throw new IOException("Missing records array");
            Set<String> ids = new HashSet<String>();
            for (JsonElement element : array) {
                CoachingRecord record = read(element.getAsJsonObject());
                if (!ids.add(record.getId())) throw new IOException("Duplicate record ID");
                records.add(record);
                if (records.size() > 500) throw new IOException("Record limit exceeded");
            }
        } catch (RuntimeException ex) {
            throw new IOException("Coaching data is invalid; source file was not changed", ex);
        }
        return records;
    }

    void save(List<CoachingRecord> records) throws IOException {
        if (records == null || records.size() > 500) throw new IOException("Invalid record collection");
        JsonArray array = new JsonArray();
        for (CoachingRecord record : records) array.add(write(record));
        JsonObject root = new JsonObject();
        root.addProperty("version", VERSION);
        root.add("records", array);

        Path parent = file.getParent();
        if (parent != null) Files.createDirectories(parent);
        Path temp = file.resolveSibling(file.getFileName().toString() + ".tmp");
        try (Writer writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            writer.write(new GsonBuilder().setPrettyPrinting().create().toJson(root));
        }
        try {
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static CoachingRecord read(JsonObject o) {
        return new CoachingRecord(text(o, "id"), text(o, "staffMember"), text(o, "coach"),
                CoachingRecord.Topic.valueOf(text(o, "topic")), text(o, "observation"),
                text(o, "actionPlan"), text(o, "followUpDate"), text(o, "outcome"),
                CoachingRecord.Status.valueOf(text(o, "status")),
                o.get("createdAt").getAsLong(), o.get("updatedAt").getAsLong());
    }

    private static String text(JsonObject o, String key) {
        if (o.get(key) == null || o.get(key).isJsonNull()) throw new IllegalArgumentException("Missing " + key);
        return o.get(key).getAsString();
    }

    private static JsonObject write(CoachingRecord r) {
        JsonObject o = new JsonObject();
        o.addProperty("id", r.getId()); o.addProperty("staffMember", r.getStaffMember());
        o.addProperty("coach", r.getCoach()); o.addProperty("topic", r.getTopic().name());
        o.addProperty("observation", r.getObservation()); o.addProperty("actionPlan", r.getActionPlan());
        o.addProperty("followUpDate", r.getFollowUpDate()); o.addProperty("outcome", r.getOutcome());
        o.addProperty("status", r.getStatus().name()); o.addProperty("createdAt", r.getCreatedAt());
        o.addProperty("updatedAt", r.getUpdatedAt());
        return o;
    }
}
