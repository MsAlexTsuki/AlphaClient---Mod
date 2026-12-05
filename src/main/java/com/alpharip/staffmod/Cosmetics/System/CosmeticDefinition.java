package com.alpharip.staffmod.Cosmetics.System;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable metadata describing one cosmetic registered by the client. */
public final class CosmeticDefinition {
    private final String id;
    private final String displayName;
    private final CosmeticType type;
    private final List<CosmeticType> additionalCategories;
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
        this(id, displayName, type, description, model, animation, Collections.<CosmeticType>emptyList());
    }

    public CosmeticDefinition(String id, String displayName, CosmeticType type, String description,
                              CosmeticModelDefinition model, CosmeticAnimationDefinition animation,
                              List<CosmeticType> additionalCategories) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Cosmetic id cannot be empty.");
        if (displayName == null || displayName.trim().isEmpty()) throw new IllegalArgumentException("Display name cannot be empty.");
        if (type == null) throw new IllegalArgumentException("Cosmetic type cannot be null.");
        if (animation != null && model == null) {
            throw new IllegalArgumentException("Animated cosmetics must have a 3D model.");
        }
        List<CosmeticType> categories = new ArrayList<CosmeticType>();
        if (additionalCategories != null) {
            for (CosmeticType category : additionalCategories) {
                if (category == null) throw new IllegalArgumentException("Additional cosmetic categories cannot contain null.");
                if (category == type) {
                    throw new IllegalArgumentException("An additional cosmetic category cannot repeat the primary type.");
                }
                if (categories.contains(category)) {
                    throw new IllegalArgumentException("Additional cosmetic categories cannot contain duplicates.");
                }
                categories.add(category);
            }
        }
        this.id = id.trim().toLowerCase(java.util.Locale.ROOT);
        this.displayName = displayName.trim();
        this.type = type;
        this.additionalCategories = Collections.unmodifiableList(categories);
        this.description = description == null ? "" : description.trim();
        this.model = model;
        this.animation = animation;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public CosmeticType getType() { return type; }
    public List<CosmeticType> getAdditionalCategories() { return additionalCategories; }
    public boolean hasCategory(CosmeticType category) {
        return type == category || additionalCategories.contains(category);
    }

    /** Returns an equivalent definition with the supplied additional categories merged in. */
    public CosmeticDefinition withAdditionalCategories(List<CosmeticType> categories) {
        List<CosmeticType> merged = new ArrayList<CosmeticType>(additionalCategories);
        if (categories != null) {
            for (CosmeticType category : categories) {
                if (category != null && category != type && !merged.contains(category)) {
                    merged.add(category);
                }
            }
        }
        return new CosmeticDefinition(id, displayName, type, description, model, animation, merged);
    }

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
