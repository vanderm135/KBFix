package com.example.kbfix;

import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;

/** Backports the immediate player-velocity send used by Minecraft 1.8. */
@Mod(modid = KBFix.MOD_ID, name = "KB Fix",
        version = KBFix.VERSION, acceptableRemoteVersions = "*")
public final class KBFix {
    public static final String MOD_ID = "kbfix";
    public static final String VERSION = "1.0.3";

    @Mod.EventHandler
    public void onInitialize(FMLInitializationEvent event) {
        FMLLog.info("[KB Fix] Loaded.");
    }
}
