package com.thiagomuniz.automation.config;

/**
 * Central configuration for the framework. Values can be overridden with
 * system properties, e.g. {@code mvn test -Dheadless=true -Dbase.url=https://www.saucedemo.com}.
 */
public final class Config {

    public static final String BASE_URL =
            System.getProperty("base.url", "https://www.saucedemo.com");
    public static final String API_BASE_URL =
            System.getProperty("api.base.url", "https://jsonplaceholder.typicode.com");
    public static final boolean HEADLESS =
            Boolean.parseBoolean(System.getProperty("headless", "false"));
    public static final int EXPLICIT_WAIT_SECONDS = 10;

    private Config() {
    }
}
