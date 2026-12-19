package com.haoling.handcharge.mixin;

import com.haoling.handcharge.HandChargeMod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mekanism.api.energy.IEnergyContainer;
import mekanism.api.gear.IModule;
import mekanism.common.content.gear.mekasuit.ModuleChargeDistributionUnit;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/** 「手持ちのみ」がオンのとき、インベントリ全体ではなくメインハンドとオフハンドだけ充電する。 */
@Mixin(value = ModuleChargeDistributionUnit.class, remap = false)
public abstract class ChargeDistributionUnitMixin {
    @Shadow
    private native long charge(IEnergyContainer energyContainer, net.minecraft.world.item.ItemStack stack, long amount);

    @WrapOperation(method = "tickServer", at = @At(value = "INVOKE",
          target = "Lmekanism/common/content/gear/mekasuit/ModuleChargeDistributionUnit;chargeInventory(Lmekanism/api/energy/IEnergyContainer;Lnet/minecraft/world/entity/player/Player;)V"))
    private void handcharge$handOnly(ModuleChargeDistributionUnit self, IEnergyContainer energyContainer, Player player,
          Operation<Void> original, @Local(argsOnly = true) IModule<ModuleChargeDistributionUnit> module) {
        if (!module.getBooleanConfigOrFalse(HandChargeMod.HAND_ONLY)) {
            original.call(self, energyContainer, player);
            return;
        }
        long toCharge = Math.min(mekanism.common.config.MekanismConfig.gear.mekaSuitInventoryChargeRate.get(), energyContainer.getEnergy());
        if (toCharge == 0L) {
            return;
        }
        toCharge = charge(energyContainer, player.getMainHandItem(), toCharge);
        charge(energyContainer, player.getOffhandItem(), toCharge);
    }
}
