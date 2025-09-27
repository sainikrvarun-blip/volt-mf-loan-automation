package com.volt.automation.base;

import com.volt.automation.configs.EnvironmentConfig;
import com.volt.automation.driver.BaseWebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.Cookie;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public abstract class BasePage {

    protected WebDriver driver;
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);

    public BasePage() {
        this.driver = BaseWebDriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    /** Navigate to a URL (full URL or relative path) */
    public void navigateTo(String url) {
        if (!url.startsWith("http")) {
            // relative URL -> prepend base URL automatically
            url = EnvironmentConfig.getInstance().getBaseUrl() + url;
        }
        logger.info("Navigating to URL: {}", url);
        driver.get(url);
    }

    /** Get current URL */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /** Refresh page */
    public void refreshPage() {
        logger.info("Refreshing page");
        driver.navigate().refresh();
    }

    /** Switch to a specific window by URL */
    public void switchToWindowByUrl(String url) {
        driver.getWindowHandles().forEach(window -> {
            driver.switchTo().window(window);
            if (driver.getCurrentUrl().equals(url)) return;
        });
    }
}
