package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Named, reusable window configuration. */
public final class WindowProfile {
    private final String id;
    private final String name;
    private final WindowRequest request;

    public WindowProfile(String id, String name, WindowRequest request) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty() || request == null) {
            throw new IllegalArgumentException("Profile ID, name, and request are required");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.request = request;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public WindowRequest getRequest() { return request; }
}
