package com.crimsonflow.riptide.mixin;

import com.crimsonflow.riptide.KeyManager;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "isInWater", at = @At("HEAD"), cancellable = true)
    private void forceRiptide(CallbackInfoReturnable<Boolean> cir) {
        if (!KeyManager.isAuthorized()) return;

        Player self = (Player)(Object)this;
        var stack = self.getMainHandItem();
        if (!stack.is(Items.TRIDENT)) return;

        var holder = self.level().registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.RIPTIDE);

        int level = EnchantmentHelper.getItemEnchantmentLevel(holder, stack);
        if (level <= 0) return;

        if (!self.onGround() && self.getDeltaMovement().y > -0.5) {
            cir.setReturnValue(true);
        }
    }
}
