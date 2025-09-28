package com.volt.automation.base;

import com.volt.automation.configs.EnvironmentConfig;
import com.volt.automation.driver.BaseWebDriverManager;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.openqa.selenium.support.pagefactory.DefaultFieldDecorator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public abstract class BasePage {

    private static final long DEFAULT_TIMEOUT = 15;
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
            url = EnvironmentConfig.getInstance().getUiBaseUrl() + url;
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


    /** Wait for element to be visible */
    protected WebElement waitForVisible(WebElement element) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            throw new RuntimeException("Element not visible after " + DEFAULT_TIMEOUT + " seconds: " + element, e);
        }
    }

    /** Wait for element to be clickable */
    protected WebElement waitForClickable(WebElement element) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            throw new RuntimeException("Element not clickable after " + DEFAULT_TIMEOUT + " seconds: " + element, e);
        }
    }

    /** Fluent wait for element to be displayed */
    protected void waitForElement(WebElement element, long timeoutSec, long pollMillis) {
        try {
            new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSec))
                .pollingEvery(Duration.ofMillis(pollMillis))
                .ignoring(Exception.class)
                .until(driver -> element.isDisplayed());
        } catch (Exception e) {
            throw new RuntimeException("Element not displayed after " + timeoutSec + " seconds: " + element, e);
        }
    }

    /**
     * Unconditional wait for a specific duration (in milliseconds).
     * @param millis time to wait in milliseconds
     */
    protected void waitFor(long millis) {
        try {
            Thread.sleep(millis);
            logger.info("Waited for {} milliseconds", millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted during wait", e);
        }
    }

    /**
     * Re-initializes all @FindBy elements in this page.
     * Call this after a page reload or DOM update.
     */
    public void refreshElements() {
        PageFactory.initElements(new DefaultFieldDecorator(new DefaultElementLocatorFactory(driver)), this);
    }
}
