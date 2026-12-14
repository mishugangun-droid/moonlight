package dev.moonlight.client.module;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private final List<ClientModule> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new ClientModule("Watermark", ClientModule.Category.HUD, true));
        modules.add(new ClientModule("ArrayList", ClientModule.Category.HUD, true));
        modules.add(new ClientModule("FPS Counter", ClientModule.Category.HUD, true));
        modules.add(new ClientModule("Coordinates", ClientModule.Category.HUD, true));
        modules.add(new ClientModule("Keystrokes", ClientModule.Category.HUD, false));
        modules.add(new ClientModule("Status Panel", ClientModule.Category.HUD, false));
        modules.add(new ClientModule("Clean Screen", ClientModule.Category.VISUAL, false));
        modules.add(new ClientModule("No Weather Particles", ClientModule.Category.VISUAL, false));
        modules.add(new ClientModule("Menu Blur", ClientModule.Category.VISUAL, false));
        modules.add(new ClientModule("Session Info", ClientModule.Category.UTILITY, true));
    }

    public List<ClientModule> all() { return List.copyOf(modules); }
    public List<ClientModule> in(ClientModule.Category category) {
        return modules.stream().filter(m -> m.category() == category).toList();
    }
}
