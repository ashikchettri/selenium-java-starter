package com.api.framework.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Logger logger = LoggerFactory.getLogger(ConfigManager.class);
    private static ConfigManager instance;
    private final Properties properties;
    private final String environment;

    private ConfigManager() {
        this.environment = System.getProperty("env", "dev");
        this.properties = new Properties();
        loadConfiguration();
    }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private void loadConfiguration() {
        String configFile = String.format("config/%s.properties", environment);
        logger.info("Loading configuration from: {}", configFile);

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(configFile)) {
            if (input == null) {
                throw new RuntimeException("Unable to find configuration file: " + configFile);
            }
            properties.load(input);
            logger.info("Successfully loaded configuration for environment: {}", environment);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", configFile, e);
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: {}", key);
        }
        return value;
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public String getBaseUrl() {
        return getProperty("base.url");
    }

    public String getEnvironmentName() {
        return environment;
    }

    public int getApiTimeout() {
        return Integer.parseInt(getProperty("api.timeout", "30000"));
    }

    public String getApiKey() {
        return getProperty("api.key");
    }

    public String getApiSecret() {
        return getProperty("api.secret");
    }

    public int getRetryCount() {
        return Integer.parseInt(getProperty("retry.count", "3"));
    }

    public int getRetryDelay() {
        return Integer.parseInt(getProperty("retry.delay", "1000"));
    }

    // UI Configuration getters
    public String getUiBaseUrl() {
        return getProperty("ui.base.url");
    }

    public int getImplicitWait() {
        return Integer.parseInt(getProperty("ui.implicit.wait", "10"));
    }

    public int getExplicitWait() {
        return Integer.parseInt(getProperty("ui.explicit.wait", "15"));
    }

    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("ui.page.load.timeout", "30"));
    }

    public String getBrowser() {
        return System.getProperty("browser", "chrome");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static void reset() {
        instance = null;
    }
}
