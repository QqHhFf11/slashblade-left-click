package com.qhf.leftsb;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SlashBladeLeftClick.MODID)
//@EventBusSubscriber(Dist.CLIENT)
public class SlashBladeLeftClick {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "leftsb";
    // Directly reference a slf4j logger


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public SlashBladeLeftClick(IEventBus modEventBus, ModContainer modContainer) {

    }

}
