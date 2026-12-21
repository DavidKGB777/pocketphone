package com.example.pocketphone.client;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Single-line quick note, saved to config/pocketphone_note.txt when the screen closes. */
public class NotesScreen extends PhoneScreen {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("pocketphone_note.txt");
    private EditBox box;

    public NotesScreen() {
        super(Component.literal("Notes"));
    }

    @Override
    protected void buildApp() {
        box = new EditBox(this.font, sx + 4, sy + 30, sw - 8, 18, Component.literal("Note"));
        box.setMaxLength(256);
        try {
            if (Files.exists(FILE)) box.setValue(Files.readString(FILE, StandardCharsets.UTF_8));
        } catch (IOException ignored) {}
        addRenderableWidget(box);
        setInitialFocus(box);
    }

    private void save() {
        try {
            Files.writeString(FILE, box.getValue(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {}
    }

    @Override
    public void removed() {
        if (box != null) save();
    }

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.drawCenteredString(this.font, Component.literal("Notes"), sx + sw / 2, sy + 8, 0xFF8FB8FF);
        g.drawCenteredString(this.font, Component.literal("Saved automatically"), sx + sw / 2, sy + 60, 0xFF999999);
    }
}
