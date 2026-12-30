package com.hrms.driver;

import com.hrms.config.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void startDriver() {

        String browser = ConfigReader.get("browser");

        if (!"chrome".equalsIgnoreCase(browser)) {
            throw new IllegalArgumentException(
                    "Currently supported browser: chrome"
            );
        }

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        boolean ciExecution = Boolean.parseBoolean(
                System.getProperty(
                        "ci",
                        ConfigReader.get("ci")
                )
        );

        if (ciExecution) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
        } else {
            options.addArguments("--start-maximized");
        }

        DRIVER.set(new ChromeDriver(options));
    }

    public static WebDriver getDriver() {

        if (DRIVER.get() == null) {
            throw new IllegalStateException(
                    "WebDriver has not been started"
            );
        }

        return DRIVER.get();
    }

    public static void quitDriver() {

        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}