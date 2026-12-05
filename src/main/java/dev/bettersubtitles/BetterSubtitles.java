package dev.bettersubtitles;

import net.fabricmc.api.ClientModInitializer;

public class BetterSubtitles implements ClientModInitializer {
    @Override
    public void onInitializeClient() { SubtitleConfig.load(); }
}
