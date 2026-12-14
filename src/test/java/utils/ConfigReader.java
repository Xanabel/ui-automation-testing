package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Файл config.properties не найден");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Ошибка загрузки конфигурации", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
