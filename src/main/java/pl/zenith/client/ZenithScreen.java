package pl.zenith.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

public final class ZenithScreen extends Screen {
    private Module.Category selected = Module.Category.COMBAT;
    private int panelX, panelY;
    private static final int PANEL_W = 430, PANEL_H = 270;

    public ZenithScreen() { super(Text.literal("Zenith Client")); }

    @Override
    protected void init() {
        panelX = (width - PANEL_W) / 2;
        panelY = (height - PANEL_H) / 2;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        ctx.fill(panelX, panelY, panelX + PANEL_W, panelY + PANEL_H, 0xF012101B);
        ctx.fill(panelX, panelY, panelX + PANEL_W, panelY + 3, 0xFF9B5CFF);
        ctx.drawText(textRenderer, "ZENITH", panelX + 16, panelY + 13, 0xFFD8B8FF, false);
        ctx.drawText(textRenderer, "CLIENT  /  1.21.11", panelX + 92, panelY + 15, 0xFF938BA3, false);

        Module.Category[] cats = Module.Category.values();
        int tabY = panelY + 42;
        for (int i = 0; i < cats.length; i++) {
            int x = panelX + 12 + i * 82;
            boolean active = selected == cats[i];
            ctx.fill(x, tabY, x + 78, tabY + 22, active ? 0xFF493064 : 0xFF211D2B);
            ctx.drawCenteredTextWithShadow(textRenderer, cats[i].name(), x + 39, tabY + 7,
                active ? 0xFFE7D3FF : 0xFFAAA2B5);
        }

        int y = panelY + 78;
        for (Module module : ZenithClient.MODULES.in(selected)) {
            int rowBottom = y + 29;
            ctx.fill(panelX + 13, y, panelX + PANEL_W - 13, rowBottom,
                module.enabled() ? 0xFF352445 : 0xFF211E29);
            ctx.drawText(textRenderer, module.name(), panelX + 23, y + 6, 0xFFF2ECFA, false);
            ctx.drawText(textRenderer, module.description(), panelX + 23, y + 17, 0xFF9D95A7, false);
            ctx.fill(panelX + PANEL_W - 43, y + 9, panelX + PANEL_W - 24, y + 20,
                module.enabled() ? 0xFFB77AFF : 0xFF514B5A);
            y += 34;
            if (y > panelY + PANEL_H - 20) break;
        }
        ctx.drawText(textRenderer, "RIGHT SHIFT  •  kliknij zakładkę lub moduł", panelX + 14,
            panelY + PANEL_H - 14, 0xFF777080, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int tabY = panelY + 42;
        Module.Category[] cats = Module.Category.values();
        for (int i = 0; i < cats.length; i++) {
            int x = panelX + 12 + i * 82;
            if (mouseX >= x && mouseX <= x + 78 && mouseY >= tabY && mouseY <= tabY + 22) {
                selected = cats[i]; return true;
            }
        }
        int y = panelY + 78;
        for (Module module : ZenithClient.MODULES.in(selected)) {
            if (mouseX >= panelX + 13 && mouseX <= panelX + PANEL_W - 13
                && mouseY >= y && mouseY <= y + 29) {
                module.toggle(); return true;
            }
            y += 34;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override public boolean shouldPause() { return false; }
}
