package com.alpharip.staffmod.alphalevelsystem;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** Small atomic JSON-file helper shared by the local prototype stores. */
final class LocalJsonFile {
    private LocalJsonFile() { }

    static JsonObject read(Path file) {
        if (!Files.exists(file)) return new JsonObject();
        try {
            String content = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
            JsonElement parsed = new JsonParser().parse(content);
            if (!parsed.isJsonObject()) throw new IllegalStateException("Expected a JSON object in " + file);
            return parsed.getAsJsonObject();
        } catch (IOException | RuntimeException exception) {
            throw new IllegalStateException("Could not read Alpha Level data file: " + file, exception);
        }
    }

    static void write(Path file, JsonObject data) {
        Path parent = file.toAbsolutePath().getParent();
        Path temporary = file.resolveSibling(file.getFileName().toString() + ".tmp");
        try {
            if (parent != null) Files.createDirectories(parent);
            Files.write(temporary, data.toString().getBytes(StandardCharsets.UTF_8));
            try {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicMoveUnavailable) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            try { Files.deleteIfExists(temporary); } catch (IOException ignored) { }
            throw new IllegalStateException("Could not save Alpha Level data file: " + file, exception);
        }
    }
}
