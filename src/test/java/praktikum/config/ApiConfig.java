package praktikum.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ApiConfig {

    private static final String DEFAULT_BASE_URL =
            "https://stellarburgers.education-services.ru";

    private ApiConfig() {
    }

    public static String getBaseUrl() {
        String systemValue = System.getProperty("baseUrl");

        if (systemValue != null && !systemValue.isBlank()) {
            return removeTrailingSlash(systemValue);
        }

        Properties properties = new Properties();

        try (InputStream inputStream =
                     ApiConfig.class
                             .getClassLoader()
                             .getResourceAsStream("api.properties")) {

            if (inputStream != null) {
                properties.load(inputStream);

                String propertyValue =
                        properties.getProperty("base.url");

                if (propertyValue != null &&
                        !propertyValue.isBlank()) {

                    return removeTrailingSlash(propertyValue);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Cannot read api.properties",
                    exception
            );
        }

        return DEFAULT_BASE_URL;
    }

    private static String removeTrailingSlash(String value) {
        if (value.endsWith("/")) {
            return value.substring(0, value.length() - 1);
        }

        return value;
    }
}