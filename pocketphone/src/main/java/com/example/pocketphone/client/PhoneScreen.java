package com.example.pocketphone.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Base screen: draws a phone body and screen, and offers a Home button. Uses only widgets for input. */
public abstract class PhoneScreen extends Screen {
    protected static final int PW = 150, PH = 230;
    protected int px, py;      // phone body top-left
    protected int sx, sy, sw, sh; // inner screen

    protected PhoneScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        px = (this.width - PW) / 2;
        py = (this.height - PH) / 2;
        sx = px + 8; sy = py + 22; sw = PW - 16; sh = PH - 52;
        buildApp();
        if (!(this instanceof HomeScreen)) {
            addRenderableWidget(Button.builder(Component.literal("\u2302 Home"),
                    b -> this.minecraft.setScreen(new HomeScreen()))
                    .bounds(px + PW / 2 - 30, py + PH - 24, 60, 18).build());
        }
    }

    protected abstract void buildApp();

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(px, py, px + PW, py + PH, 0xFF111111);
        g.fill(px + 1, py + 1, px + PW - 1, py + PH - 1, 0xFF2B2B2B);
        g.fill(sx, sy, sx + sw, sy + sh, 0xFF0F1B2D);
        g.fill(px + PW / 2 - 14, py + 8, px + PW / 2 + 14, py + 14, 0xFF111111); // notch
        super.render(g, mouseX, mouseY, delta);
        renderApp(g, mouseX, mouseY, delta);
    }

    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {}

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
