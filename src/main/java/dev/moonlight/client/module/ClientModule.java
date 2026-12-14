package dev.moonlight.client.module;

public final class ClientModule {
    public enum Category { HUD, VISUAL, UTILITY }

    private final String name;
    private final Category category;
    private boolean enabled;

    public ClientModule(String name, Category category, boolean enabled) {
        this.name = name;
        this.category = category;
        this.enabled = enabled;
    }

    public String name() { return name; }
    public Category category() { return category; }
    public boolean enabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
