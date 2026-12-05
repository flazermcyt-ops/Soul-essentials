package com.example.soulessentials;

import net.fabricmc.api.ModInitializer;

public class SoulEssentials implements ModInitializer {
    public static final String MOD_ID = "soulessentials";

    @Override
    public void onInitialize() {
        AntiCheatHandler.register();
        AdminProtection.register();
        System.out.println("SoulEssentials loaded for 1.21.11.");
    }
}
