package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.api.ClientModInitializer;

public class ModState implements ModInitializer, ClientModInitializer {
    
    public static boolean isPlacingBlock = false;
    
    @Override
    public void onInitialize() {
        // Main initialization code here
    }

    @Override
    public void onInitializeClient() {
        // Client-specific initialization code here
    }
}