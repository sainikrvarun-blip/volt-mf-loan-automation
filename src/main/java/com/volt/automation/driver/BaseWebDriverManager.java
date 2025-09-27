package com.volt.automation.driver;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseWebDriverManager {

    private static final Logger logger = LoggerFactory.getLogger(BaseWebDriverManager.class);

    private static ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    public static void initDriver(String browser, boolean isRemote, String remoteUrl) throws Exception {
        if (driverHolder.get() != null) return;

        BrowserDriver browserDriver = BrowserFactory.getBrowserDriver(browser);
        WebDriver driver = browserDriver.createDriver(isRemote, remoteUrl);
        driverHolder.set(driver);

        logger.info("Initialized WebDriver for browser: {}", browser);
    }

    public static WebDriver getDriver() {
        return driverHolder.get();
    }

    public static void quitDriver() {
        WebDriver driver = driverHolder.get();
        if (driver != null) {
            driver.quit();
            driverHolder.remove();
            logger.info("WebDriver quit successfully.");
        }
    }
}
