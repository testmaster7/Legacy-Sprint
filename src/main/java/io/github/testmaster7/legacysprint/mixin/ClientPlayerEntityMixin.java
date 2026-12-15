package io.github.testmaster7.legacysprint.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
abstract class ClientPlayerEntityMixin {
    @ModifyExpressionValue(method = "aiStep", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Input;sprint()Z"))
    private boolean legacySprint$readSprintInput(boolean sprintPressed) {
        Minecraft client = Minecraft.getInstance();
        return sprintPressed || (LegacySprint.isEnabled() && client.gui.screen() == null);
    }
}
