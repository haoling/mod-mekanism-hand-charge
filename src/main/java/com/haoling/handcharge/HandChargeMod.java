package com.haoling.handcharge;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.Mod;

/** 電力分配ユニットに「手に持った物だけ充電」スイッチを足す mod（サーバー/クライアント両方に必要）。 */
@Mod(HandChargeMod.MOD_ID)
public class HandChargeMod {
    public static final String MOD_ID = "handcharge";
    /** モジュール設定のキー。翻訳キーは module.handcharge.hand_only に対応。 */
    public static final ResourceLocation HAND_ONLY = ResourceLocation.fromNamespaceAndPath(MOD_ID, "hand_only");
}
