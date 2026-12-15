package io.github.testmaster7.legacysprint.mixin;

import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
abstract class KeyboardMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void legacySprint$handlePress(long window, int action, KeyEvent input, CallbackInfo ci) {
        if (action == InputConstants.PRESS) {
            LegacySprint.onKeyPressed(window, InputConstants.getKey(input));
        }
    }
}
