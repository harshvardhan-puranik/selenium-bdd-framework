package com.training.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPERTIES.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String sysVal = System.getProperty(key);
        if (sysVal != null && !sysVal.isBlank()) {
            return sysVal.trim();
        }
        String fileVal = PROPERTIES.getProperty(key);
        if (fileVal == null || fileVal.isBlank()) {
            throw new IllegalArgumentException("Missing required configuration key: " + key);
        }
        return fileVal.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
