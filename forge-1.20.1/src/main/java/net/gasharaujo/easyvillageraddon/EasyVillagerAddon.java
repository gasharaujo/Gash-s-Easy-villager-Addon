package net.gasharaujo.easyvillageraddon;

import net.minecraftforge.fml.common.Mod;

@Mod(EasyVillagerAddon.MOD_ID)
public final class EasyVillagerAddon {
    public static final String MOD_ID = "gashs_easy_villager_addon";
    public EasyVillagerAddon() { AddonRegistry.register(net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get().getModEventBus()); BlockInteraction.register();
        var builder = new net.minecraftforge.common.ForgeConfigSpec.Builder();
        var interest = builder.comment("Advanced Trader demand surcharge: ZERO, REDUCED (+1 emerald per traded offer per Minecraft day), VANILLA.")
                .defineEnum("advancedTraderInterest", TradeInterest.ZERO);
        TradeInterest.config = interest::get;
        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(net.minecraftforge.fml.config.ModConfig.Type.SERVER, builder.build());
    }
}
