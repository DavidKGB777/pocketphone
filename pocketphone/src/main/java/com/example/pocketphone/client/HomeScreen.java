package com.example.pocketphone.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public class HomeScreen extends PhoneScreen {
    public HomeScreen() {
        super(Component.translatable("screen.pocketphone.home"));
    }

    private void app(int col, int row, String label, Supplier<PhoneScreen> s) {
        int bw = 56, bh = 36;
        int x = sx + 6 + col * (bw + 8);
        int y = sy + 22 + row * (bh + 10);
        addRenderableWidget(Button.builder(Component.literal(label), b -> this.minecraft.setScreen(s.get()))
                .bounds(x, y, bw, bh).build());
    }

    @Override
    protected void buildApp() {
        app(0, 0, "Notes", NotesScreen::new);
        app(1, 0, "Calc", CalculatorScreen::new);
        app(0, 1, "Clock", ClockScreen::new);
        app(1, 1, "GPS", GpsScreen::new);
        app(0, 2, "Camera", CameraScreen::new);
    }

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        long t = this.minecraft.level == null ? 0 : this.minecraft.level.getDayTime() % 24000L;
        int hours = (int) ((t / 1000L + 6) % 24);
        int mins = (int) ((t % 1000L) * 60 / 1000L);
        g.drawCenteredString(this.font, Component.literal(String.format("%02d:%02d", hours, mins)),
                sx + sw / 2, sy + 6, 0xFFFFFFFF);
    }
}
