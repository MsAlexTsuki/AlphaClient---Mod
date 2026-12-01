package com.alpharip.staffmod.Cosmetics.System;

/** Immutable metadata describing one cosmetic registered by the client. */
public final class CosmeticDefinition {
    private final String id;
    private final String displayName;
    private final CosmeticType type;
    private final String description;
    private final CosmeticModelDefinition model;
    private final CosmeticAnimationDefinition animation;

    /**
     * Backwards-compatible constructor for definitions that do not yet have
     * their 3D assets assigned.
     */
    public CosmeticDefinition(String id, String displayName, CosmeticType type, String description) {
        this(id, displayName, type, description, null);
    }

    public CosmeticDefinition(String id, String displayName, CosmeticType type, String description,
                              CosmeticModelDefinition model) {
        this(id, displayName, type, description, model, null);
    }

    public CosmeticDefinition(String id, String displayName, CosmeticType type, String description,
                              CosmeticModelDefinition model, CosmeticAnimationDefinition animation) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Cosmetic id cannot be empty.");
        if (displayName == null || displayName.trim().isEmpty()) throw new IllegalArgumentException("Display name cannot be empty.");
        if (type == null) throw new IllegalArgumentException("Cosmetic type cannot be null.");
        if (animation != null && model == null) {
            throw new IllegalArgumentException("Animated cosmetics must have a 3D model.");
        }
        this.id = id.trim().toLowerCase(java.util.Locale.ROOT);
        this.displayName = displayName.trim();
        this.type = type;
        this.description = description == null ? "" : description.trim();
        this.model = model;
        this.animation = animation;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public CosmeticType getType() { return type; }
    public String getDescription() { return description; }

    /** Returns the model and texture references, or null until 3D assets are assigned. */
    public CosmeticModelDefinition getModel() { return model; }

    public boolean has3DModel() { return model != null; }

    public boolean hasAnimation() { return animation != null; }

    public CosmeticAnimationDefinition getAnimation() { return animation; }

    /** Returns the current animation frame, or the static model texture when not animated. */
    public String getTextureResource(long currentTimeMillis) {
        if (animation != null) return animation.getFrameTextureResource(currentTimeMillis);
        return model == null ? null : model.getTextureResource();
    }
}
