package me.nebu.concord;

import me.nebu.concord.config.ConcordConfig;
import me.nebu.concord.config.ConcordConfigException;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.sharding.DefaultShardManagerBuilder;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class Concord extends JavaPlugin {

    private static Concord instance;
    private static ConcordConfig config;
    private JDA jda;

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

        JDABuilder.createLight(config.getToken())
                .addEventListeners()
                .build();

        jda.getRestPing().queue(ping -> jda.updateCommands()
                .addCommands(
                        Commands.slash("link", "Link your discord account to your Minecraft account.")
                                .setContexts(InteractionContextType.GUILD)
                                .addOption(OptionType.STRING, "code", "Use /link in-game to obtain your verification code.", true)
                ).queue());

        getLogger().info("Found no issues with the configuration file.");
        getLogger().info("Finished loading in " + (System.currentTimeMillis() - now) + "ms.");
    }

    @Override
    public void onDisable() {
        if (jda != null) {
            jda.shutdown();
        }
    }

    public static Concord getInstance() {
        return instance;
    }

    public static ConcordConfig getConcordConfig() {
        return config;
    }
}
