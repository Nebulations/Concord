package me.nebu.concord.config;

import org.bukkit.configuration.file.FileConfiguration;

public class ConcordConfig {

    private final FileConfiguration config;

    private String token;

    public ConcordConfig(FileConfiguration config) throws ConcordConfigException {
        this.config = config;

        token = config.getString("token");

        if (token == null || token.isEmpty()) {
            throw new ConcordConfigException("Invalid bot token.");
        }
    }

    public String getToken() {
        return token;
    }

}
