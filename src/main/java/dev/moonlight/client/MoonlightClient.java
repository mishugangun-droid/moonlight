package dev.moonlight.client;

import dev.moonlight.client.gui.MoonlightClickGui;
import dev.moonlight.client.module.ClientModule;
import dev.moonlight.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.DeltaTracker;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public final class MoonlightClient implements ClientModInitializer {
    public static final ModuleManager MODULES = new ModuleManager();
    private static KeyMapping openGui;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.moonlight.open_gui", InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) client.setScreen(new MoonlightClickGui());
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("moonlight", "main_hud"), MoonlightClient::renderHud);
    }

    private static void renderHud(GuiGraphics g, DeltaTracker tickCounter) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        int x = 8, y = 8;
        if (enabled("Watermark")) {
            g.fill(x, y, x + 116, y + 28, 0xCC100E17);
            g.fill(x, y, x + 2, y + 28, 0xFFB58CFF);
            g.drawString(mc.font, "MOONLIGHT", x + 9, y + 5, 0xFFF1E9FF, false);
            g.drawString(mc.font, "1.21.11  /  CLIENT", x + 9, y + 16, 0xFFAAA2B8, false);
            y += 34;
        }
        if (enabled("FPS Counter")) {
            g.drawString(mc.font, "FPS  " + mc.getFps(), x + 2, y, 0xFFE9DFFF, false);
            y += 12;
        }
        if (enabled("Coordinates") && mc.player != null) {
            String coords = String.format(java.util.Locale.ROOT, "XYZ  %.1f  %.1f  %.1f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ());
            g.drawString(mc.font, coords, x + 2, y, 0xFFE9DFFF, false);
        }
        if (enabled("ArrayList")) {
            int right = mc.getWindow().getGuiScaledWidth() - 8;
            int ay = 8;
            for (ClientModule module : MODULES.all()) {
                if (!module.enabled()) continue;
                String label = module.name();
                int w = mc.font.width(label);
                g.fill(right - w - 12, ay - 2, right, ay + 10, 0xAA100E17);
                g.fill(right - 2, ay - 2, right, ay + 10, 0xFFB58CFF);
                g.drawString(mc.font, label, right - w - 7, ay, 0xFFF1E9FF, false);
                ay += 14;
            }
        }
    }

    private static boolean enabled(String name) {
        return MODULES.all().stream().anyMatch(m -> m.name().equals(name) && m.enabled());
    }
}
