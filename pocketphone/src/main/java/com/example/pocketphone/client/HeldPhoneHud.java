package com.example.pocketphone.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Draws a real 3D phone model (assets/pocketphone/models/item/phone_3d.json) in your hand.
 * It is NOT a mod item: a throwaway vanilla stack with an item_model override is used only to ask
 * Minecraft's model renderer to draw it. It never enters your inventory.
 */
public final class HeldPhoneHud {
    private static ItemStack model;

    private HeldPhoneHud() {}

    private static ItemStack model() {
        if (model == null) {
            model = new ItemStack(Items.STICK);
            model.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath(PocketPhoneClient.MOD_ID, "phone"));
        }
        return model;
    }

    public static void render(GuiGraphics g, float raise) {
        Minecraft mc = Minecraft.getInstance();
        if (raise <= 0.001f || mc.screen != null || mc.options.hideGui || mc.player == null) return;

        float scale = 6f; // 16px model -> ~96px on screen
        float size = 16f * scale;
        float x = g.guiWidth() - size - 10;
        float y = g.guiHeight() - size * raise + 8; // slides up from the bottom edge
        float sway = (float) Math.sin(mc.player.tickCount / 12.0) * 2f;
        float bob = (float) Math.sin(mc.player.tickCount / 9.0) * 1.5f;

        g.pose().pushMatrix();
        g.pose().translate(x + size / 2f, y + size / 2f + bob);
        g.pose().rotate((float) Math.toRadians(sway));
        g.pose().scale(scale, scale);
        g.renderItem(model(), -8, -8);
        g.pose().popMatrix();

        long t = mc.level == null ? 0 : mc.level.getDayTime() % 24000L;
        int hours = (int) ((t / 1000L + 6) % 24);
        int mins = (int) ((t % 1000L) * 60 / 1000L);
        g.drawString(mc.font, Component.literal(String.format("%02d:%02d  [V] open", hours, mins)),
                (int) x - 8, (int) (g.guiHeight() - 14), 0xFFFFFFFF, true);
    }
}
