package com.scryhat.dungeons;

import net.fabricmc.api.ModInitializer;

public final class DungeonsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Dungeons.initialize();
    }
}
