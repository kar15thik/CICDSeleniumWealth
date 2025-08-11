package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/Config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file", e);
        }
    }

    /**
     * Returns the value of a given property key.
     *
     * @param key The property key from config.properties
     * @return Value for the provided key
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }

    /**
     * Returns an integer value for timeouts or numeric properties.
     */
    
    
    
   
    public static int getInt(String key) {
        return Integer.parseInt(properties.getProperty(key));
    }
}