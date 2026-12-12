package com.enderdevelopment.strengtharsenal;

import net.fabricmc.api.ModInitializer;

public class StrengthArsenalMod implements ModInitializer {
    public static final String MOD_ID = "strength_arsenal";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModEvents.init();
    }
}
