package io.github.testmaster7.legacysprint.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.KeyMapping;
import io.github.testmaster7.legacysprint.LegacySprint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LocalPlayer.class)
abstract class ClientPlayerEntityMixin {
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/KeyMapping;isDown()Z"))
    private boolean legacySprint$readSprintInput(KeyMapping binding, Operation<Boolean> original) {
        Minecraft client = Minecraft.getInstance();
        return original.call(binding) || (binding == client.options.keySprint && LegacySprint.isEnabled() && client.screen == null);
    }
}
