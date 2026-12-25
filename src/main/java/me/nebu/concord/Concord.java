package me.nebu.concord;

import me.nebu.concord.config.ConcordConfig;
import me.nebu.concord.config.ConcordConfigException;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class Concord extends JavaPlugin {

    private static Concord instance;
    private static ConcordConfig config;

    @Override
    public void onEnable() {
        long now = System.currentTimeMillis();
        instance = this;

        getLogger().info("Parsing configuration file.");

        File configFile = new File(getDataFolder(), "config.yml");

        if (!configFile.exists()) {
            getLogger().info("Could not find config.yml; creating new config.");
            saveDefaultConfig();
        }

        try {
            config = new ConcordConfig(getConfig());
        } catch (ConcordConfigException e) {
            getLogger().severe("An unexpected error was encountered: " + e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        getLogger().info("Found no issues with the configuration file.");
        getLogger().info("Finished loading in " + (System.currentTimeMillis() - now) + "ms.");
    }

    @Override
    public void onDisable() {

    }

    public static Concord getInstance() {
        return instance;
    }

    public static ConcordConfig getConcordConfig() {
        return config;
    }
}
