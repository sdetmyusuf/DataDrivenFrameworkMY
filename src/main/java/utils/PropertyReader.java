package utils;

import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {
    private static Properties props = new Properties();

    static {
        try (InputStream input = PropertyReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in resources!");
            }
            props.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
