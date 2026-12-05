package dev.bettersubtitles;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class SubtitleConfig {
    /** 0 = no background at all, 100 = vanilla darkness. */
    public int backgroundOpacity = 0;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("bettersubtitles.json");
    public static SubtitleConfig INSTANCE = new SubtitleConfig();

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                SubtitleConfig c = GSON.fromJson(Files.readString(FILE), SubtitleConfig.class);
                if (c != null) INSTANCE = c;
            } else save();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void save() {
        try { Files.writeString(FILE, GSON.toJson(INSTANCE)); } catch (Exception e) { e.printStackTrace(); }
    }
}
