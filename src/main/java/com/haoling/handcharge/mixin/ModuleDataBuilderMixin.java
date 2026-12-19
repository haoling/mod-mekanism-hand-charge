package com.haoling.handcharge.mixin;

import mekanism.api.gear.ModuleData;
import mekanism.api.gear.config.ModuleBooleanConfig;
import mekanism.common.content.gear.mekasuit.ModuleChargeDistributionUnit;
import com.haoling.handcharge.HandChargeMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 電力分配ユニットの「インベントリを充電」設定の直後に、手持ちのみスイッチを追加する。 */
@Mixin(value = ModuleData.ModuleDataBuilder.class, remap = false)
public abstract class ModuleDataBuilderMixin<MODULE extends mekanism.api.gear.ICustomModule<MODULE>> {
    @Inject(method = "addConfig(Lmekanism/api/gear/config/ModuleBooleanConfig;)Lmekanism/api/gear/ModuleData$ModuleDataBuilder;", at = @At("RETURN"))
    private void handcharge$addHandOnly(ModuleBooleanConfig config, CallbackInfoReturnable<ModuleData.ModuleDataBuilder<MODULE>> cir) {
        if (config.name().equals(ModuleChargeDistributionUnit.CHARGE_INVENTORY)) {
            cir.getReturnValue().addConfig(ModuleBooleanConfig.create(HandChargeMod.HAND_ONLY, false));
        }
    }
}
