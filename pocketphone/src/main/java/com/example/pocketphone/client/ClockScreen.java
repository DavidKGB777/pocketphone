package com.example.pocketphone.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class ClockScreen extends PhoneScreen {
    public ClockScreen() {
        super(Component.literal("Clock"));
    }

    @Override
    protected void buildApp() {}

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        if (this.minecraft.level == null) return;
        long dayTime = this.minecraft.level.getDayTime();
        long t = dayTime % 24000L;
        long day = dayTime / 24000L + 1;
        int hours = (int) ((t / 1000L + 6) % 24);
        int mins = (int) ((t % 1000L) * 60 / 1000L);
        int cx = sx + sw / 2;
        g.drawCenteredString(this.font, Component.literal("Clock"), cx, sy + 8, 0xFF8FB8FF);
        g.drawCenteredString(this.font, Component.literal(String.format("%02d:%02d", hours, mins)), cx, sy + 40, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.literal("Day " + day), cx, sy + 60, 0xFFCCCCCC);
        g.drawCenteredString(this.font, Component.literal(t >= 13000 && t < 23000 ? "Night" : "Daytime"), cx, sy + 76, 0xFFCCCCCC);
        g.drawCenteredString(this.font, Component.literal(this.minecraft.level.isRaining() ? "Raining" : "Clear"), cx, sy + 92, 0xFFCCCCCC);
    }
}
