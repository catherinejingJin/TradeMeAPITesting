package TradeMeAPIs.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApiConfig {
    private static Properties properties;

    static {
        loadProperties();
    }

    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ApiConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return getProperty("api.base.url");
    }

    public static String getApiVersion() {
        return getProperty("api.version");
    }

    public static String getOAuthConsumerKey() {
        return getProperty("oauth.consumer.key");
    }

    public static String getOAuthToken() {
        return getProperty("oauth.token");
    }

    public static String getOAuthConsumerSecret() {
        return getProperty("oauth.consumer.secret");
    }

    public static String getOAuthSignature() {
        return getProperty("oauth.signature");
    }
}
