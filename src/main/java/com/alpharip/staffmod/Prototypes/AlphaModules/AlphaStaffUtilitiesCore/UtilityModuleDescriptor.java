package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

/** Immutable catalogue metadata; it contains no rank or permission grants. */
public final class UtilityModuleDescriptor {
    private final String id, name, description, version;
    private final UtilityCategory category;
    public UtilityModuleDescriptor(String id, String name, String description, String version, UtilityCategory category) {
        this.id = UtilityText.require(id, "id");
        this.name = UtilityText.require(name, "name");
        this.description = description == null ? "" : description.trim();
        this.version = version == null ? "" : version.trim();
        if (category == null) throw new IllegalArgumentException("category is required");
        this.category = category;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getVersion() { return version; }
    public UtilityCategory getCategory() { return category; }
}
