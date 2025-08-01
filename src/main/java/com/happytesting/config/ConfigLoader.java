package com.happytesting.config;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class ConfigLoader {
    private static Map<String, Object> config;

    static {
        Yaml yaml = new Yaml();

        try (InputStream input = ConfigLoader.class.getClassLoader().getResourceAsStream("config.yaml")) {
            config = yaml.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.yaml", e);
        }
    }

    public static String get(String key) {
        return config.get(key).toString();
    }
}
