package net.gasharaujo.easyvillageraddon;

import net.neoforged.fml.common.Mod;

@Mod(EasyVillagerAddon.MOD_ID)
public final class EasyVillagerAddon {
    public static final String MOD_ID = "gashs_easy_villager_addon";
    public EasyVillagerAddon(net.neoforged.bus.api.IEventBus bus, net.neoforged.fml.ModContainer container) { AddonRegistry.register(bus); BlockInteraction.register();
        var builder = new net.neoforged.neoforge.common.ModConfigSpec.Builder();
        var interest = builder.comment("Advanced Trader demand surcharge: ZERO, REDUCED (+1 emerald per traded offer per Minecraft day), VANILLA.")
                .defineEnum("advancedTraderInterest", TradeInterest.ZERO);
        TradeInterest.config = interest::get;
        container.registerConfig(net.neoforged.fml.config.ModConfig.Type.SYNCED, builder.build());
    }
}
