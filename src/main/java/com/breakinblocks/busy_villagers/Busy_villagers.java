package com.breakinblocks.busy_villagers;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(Busy_villagers.MODID)
public class Busy_villagers {
    public static final String MODID = "busy_villagers";

    public Busy_villagers() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
