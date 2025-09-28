package com.volt.automation.configs;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class EnvironmentConfig {

    private static EnvironmentConfig instance;
    private Properties properties;

    private EnvironmentConfig(String env) {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader()
            .getResourceAsStream("env." + env + ".properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load environment properties for " + env, e);
        }
    }

    public static synchronized void init(String env) {
        if (instance == null) {
            instance = new EnvironmentConfig(env);
        }
    }

    public static EnvironmentConfig getInstance() {
        if (instance == null) {
            throw new IllegalStateException("EnvironmentConfig is not initialized. Call init(env) first.");
        }
        return instance;
    }

    // API Base URL
    public String getApiBaseUrl() {
        return properties.getProperty("api.base.url");
    }

    // UI Base URL
    public String getUiBaseUrl() {
        return properties.getProperty("ui.base.url");
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
