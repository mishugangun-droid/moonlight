package dev.moonlight.client.gui;

import dev.moonlight.client.MoonlightClient;
import dev.moonlight.client.module.ClientModule;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.input.MouseButtonEvent;

public final class MoonlightClickGui extends Screen {
    private static final int PANEL = 0xF20D0D12;
    private static final int PANEL_SOFT = 0xFF17171F;
    private static final int ACCENT = 0xFFB58CFF;
    private static final int MUTED = 0xFF92909D;
    private ClientModule.Category category = ClientModule.Category.HUD;
    private int panelX, panelY, panelW = 330, panelH = 250;

    public MoonlightClickGui() { super(Component.literal("Moonlight Client")); }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x9906040A);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        g.fill(panelX, panelY, panelX + 3, panelY + panelH, ACCENT);
        g.fill(panelX + 12, panelY + 12, panelX + panelW - 12, panelY + 45, PANEL_SOFT);
        g.drawString(font, "MOONLIGHT", panelX + 23, panelY + 18, 0xFFF4EEFF, false);
        g.drawString(font, "CLIENT  /  1.21.11", panelX + 23, panelY + 31, MUTED, false);

        int tabX = panelX + 14;
        int tabY = panelY + 55;
        for (ClientModule.Category c : ClientModule.Category.values()) {
            boolean active = c == category;
            int color = active ? ACCENT : MUTED;
            g.fill(tabX, tabY, tabX + 94, tabY + 22, active ? 0xFF292334 : PANEL_SOFT);
            g.drawCenteredString(font, c.name(), tabX + 47, tabY + 7, color);
            tabX += 100;
        }

        int y = panelY + 88;
        for (ClientModule module : MoonlightClient.MODULES.in(category)) {
            int rowColor = module.enabled() ? 0xFF292334 : PANEL_SOFT;
            g.fill(panelX + 14, y, panelX + panelW - 14, y + 25, rowColor);
            g.drawString(font, module.name(), panelX + 23, y + 8, 0xFFE9E5F0, false);
            int dot = module.enabled() ? 0xFFB58CFF : 0xFF55515F;
            g.fill(panelX + panelW - 34, y + 9, panelX + panelW - 23, y + 20, dot);
            y += 30;
        }
        g.drawString(font, "RIGHT SHIFT  ·  CLOSE", panelX + 15, panelY + panelH - 17, MUTED, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();
        if (button != 0) return super.mouseClicked(click, doubled);
        int tabY = panelY + 55;
        if (mouseY >= tabY && mouseY <= tabY + 22) {
            int index = (int) ((mouseX - (panelX + 14)) / 100);
            if (index >= 0 && index < ClientModule.Category.values().length) {
                category = ClientModule.Category.values()[index];
                return true;
            }
        }
        int y = panelY + 88;
        for (ClientModule module : MoonlightClient.MODULES.in(category)) {
            if (mouseX >= panelX + 14 && mouseX <= panelX + panelW - 14 && mouseY >= y && mouseY <= y + 25) {
                module.toggle();
                return true;
            }
            y += 30;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override public boolean isPauseScreen() { return false; }
}
