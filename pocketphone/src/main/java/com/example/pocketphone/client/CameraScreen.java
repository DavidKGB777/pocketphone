package com.example.pocketphone.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class CameraScreen extends PhoneScreen {
    private String status = "Takes a normal screenshot";

    public CameraScreen() {
        super(Component.literal("Camera"));
    }

    @Override
    protected void buildApp() {
        addRenderableWidget(Button.builder(Component.literal("Take photo"), b -> {
            Minecraft mc = this.minecraft;
            // Close the phone first so the photo shows the world, then shoot on the next frame.
            mc.setScreen(null);
            mc.execute(() -> Screenshot.grab(mc.gameDirectory, mc.getMainRenderTarget(),
                    msg -> mc.execute(() -> mc.gui.getChat().addMessage(msg))));
        }).bounds(sx + 20, sy + 50, sw - 40, 20).build());
    }

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        int cx = sx + sw / 2;
        g.drawCenteredString(this.font, Component.literal("Camera"), cx, sy + 8, 0xFF8FB8FF);
        g.drawCenteredString(this.font, Component.literal(status), cx, sy + 90, 0xFF999999);
    }
}
