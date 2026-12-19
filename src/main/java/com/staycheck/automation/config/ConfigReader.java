package com.staycheck.automation.config;

import java.io.InputStream;
import java.util.Properties;

/** Reads config.properties; any key can be overridden with -Dkey=value on the Maven command line. */
public final class ConfigReader {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (in == null) throw new IllegalStateException("config/config.properties not found on classpath");
            PROPS.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() { }

    public static String get(String key) {
        String v = System.getProperty(key);
        return (v != null && !v.isBlank()) ? v : PROPS.getProperty(key);
    }

    public static boolean getBoolean(String key) { return Boolean.parseBoolean(get(key)); }

    public static int getInt(String key) { return Integer.parseInt(get(key)); }
}
