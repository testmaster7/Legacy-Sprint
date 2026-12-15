package io.github.testmaster7.legacysprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;

public final class LegacySprint implements ClientModInitializer {
    private static final String MOD_ID = "legacy_sprint";
    private static final Component HUD_LABEL = Component.literal("Sprint Toggled").withStyle(ChatFormatting.ITALIC);
    private static KeyMapping toggle;
    private static boolean enabled = true;
    private static LocalPlayer lastPlayer;

    public static boolean isEnabled() {
        return enabled;
    }

    public static void onKeyPressed(long window, InputConstants.Key key) {
        Minecraft client = Minecraft.getInstance();
        if (window == client.getWindow().handle() && toggle != null && !toggle.isUnbound()
                && client.gui.screen() == null && client.player != null
                && key.equals(KeyMappingHelper.getBoundKeyOf(toggle))) {
            enabled = !enabled;
        }
    }

    @Override
    public void onInitializeClient() {
        toggle = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.legacy_sprint.toggle",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_I,
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "controls"))
        ));

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (client.player != lastPlayer) {
                lastPlayer = client.player;
                enabled = true;
            }
        });

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(MOD_ID, "sprint_toggled"), (context, tickCounter) -> {
                    Minecraft client = Minecraft.getInstance();
                    if (enabled && client.player != null && !client.gui.hud.isHidden()) {
                        context.text(client.font, HUD_LABEL, 5, 7, 0xFFAAAAAA);
                    }
                });
    }
}
