package com.patterns.friend.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Thread-safe configuration manager singleton for application settings.
 * Implements the Bill Pugh Singleton pattern (Initialization-on-demand holder idiom).
 */
public class ConfigurationManager {
    private final Map<String, String> settings = new HashMap<>();

    // Private constructor prevents instantiation
    private ConfigurationManager() {
        // Load default config
        settings.put("app.name", "FriendPracticeApp");
        settings.put("app.env", "Development");
        settings.put("db.host", "localhost");
    }

    // Static helper class that holds the singleton instance
    private static class SingletonHolder {
        private static final ConfigurationManager INSTANCE = new ConfigurationManager();
    }

    /**
     * Retrieve the single instance of ConfigurationManager.
     */
    public static ConfigurationManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public String getSetting(String key) {
        return settings.get(key);
    }

    public void setSetting(String key, String value) {
        settings.put(key, value);
    }
}
