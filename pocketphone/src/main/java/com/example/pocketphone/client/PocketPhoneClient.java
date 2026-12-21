package com.example.pocketphone.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * Not a registered item: the phone is client-side state. P pulls it out / puts it away,
 * V opens it while it is in your hand. It is drawn in the bottom-right of the first-person view.
 */
public class PocketPhoneClient implements ClientModInitializer {
    public static final String MOD_ID = "pocketphone";

    private static KeyMapping toggleKey;
    private static KeyMapping useKey;

    /** true while the phone is held. */
    public static boolean held = false;
    /** 0 = away, 1 = fully raised; animated. */
    private static float raise = 0f, prevRaise = 0f;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "phone"));
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.pocketphone.toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_P, category));
        useKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.pocketphone.use", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, category));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (toggleKey.consumeClick()) {
                if (mc.player != null && mc.screen == null) held = !held;
            }
            while (useKey.consumeClick()) {
                if (mc.player != null && mc.screen == null && held) mc.setScreen(new HomeScreen());
            }
            if (mc.player == null) held = false;

            prevRaise = raise;
            raise = Math.max(0f, Math.min(1f, raise + (held ? 0.2f : -0.2f)));
        });

        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath(MOD_ID, "held_phone"),
                (graphics, deltaTracker) -> HeldPhoneHud.render(graphics, lerpedRaise(deltaTracker.getGameTimeDeltaPartialTick(false))));
    }

    private static float lerpedRaise(float pt) {
        return prevRaise + (raise - prevRaise) * pt;
    }
}
