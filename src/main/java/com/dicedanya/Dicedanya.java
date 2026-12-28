package com.dicedanya;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(Dicedanya.MOD_ID)
public class Dicedanya {
    public static final String MOD_ID = "dicedanya";

    public Dicedanya() {
        if (FMLEnvironment.dist.isClient()) {
            DicedanyaConfig.load();
        }
    }
}
