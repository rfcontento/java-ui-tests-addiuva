package com.narca.ui.config;

public final class TestConfig {
    private static final String DEFAULT_BASE_URL = "http://addiuva.s3-website.us-east-2.amazonaws.com/addiuva-prod/cotizador/#/";
    private static final String DEFAULT_BROWSER = "chrome";
    private static final boolean DEFAULT_HEADLESS = true;
    private static final long DEFAULT_TIMEOUT_SECONDS = 20L;

    private TestConfig() {
    }

    public static String baseUrl() {
        return systemProperty("baseUrl", DEFAULT_BASE_URL);
    }

    public static String browser() {
        return systemProperty("browser", DEFAULT_BROWSER).toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(systemProperty("headless", String.valueOf(DEFAULT_HEADLESS)));
    }

    public static long timeoutSeconds() {
        return Long.parseLong(systemProperty("timeoutSeconds", String.valueOf(DEFAULT_TIMEOUT_SECONDS)));
    }

    private static String systemProperty(String key, String defaultValue) {
        String value = System.getProperty(key);
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }
}
