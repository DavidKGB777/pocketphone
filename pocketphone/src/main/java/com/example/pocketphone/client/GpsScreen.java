package com.example.pocketphone.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class GpsScreen extends PhoneScreen {
    public GpsScreen() {
        super(Component.literal("GPS"));
    }

    @Override
    protected void buildApp() {}

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        Player p = this.minecraft.player;
        if (p == null) return;
        BlockPos pos = p.blockPosition();
        int cx = sx + sw / 2;
        g.drawCenteredString(this.font, Component.literal("GPS"), cx, sy + 8, 0xFF8FB8FF);
        g.drawCenteredString(this.font, Component.literal("X: " + pos.getX()), cx, sy + 36, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.literal("Y: " + pos.getY()), cx, sy + 50, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.literal("Z: " + pos.getZ()), cx, sy + 64, 0xFFFFFFFF);
        g.drawCenteredString(this.font, Component.literal("Facing: " + p.getDirection().getName()), cx, sy + 84, 0xFFCCCCCC);
    }
}
