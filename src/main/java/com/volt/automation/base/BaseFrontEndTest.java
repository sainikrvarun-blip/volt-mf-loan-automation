package com.volt.automation.base;

import com.volt.automation.configs.EnvironmentConfig;
import com.volt.automation.driver.BaseWebDriverManager;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.annotations.*;

public abstract class BaseFrontEndTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseFrontEndTest.class);

    @BeforeSuite(alwaysRun = true)
    @Parameters({"env"})
    public void initEnvironment(@Optional("qa") String env) {
        logger.info("Initializing environment: {}", env);
        EnvironmentConfig.init(env);
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters({"selenium.browser", "isRemote", "remoteUrl"})
    public void setupDriver(@Optional("chrome") String browser,
        @Optional("false") boolean isRemote,
        @Optional("") String remoteUrl,
        ITestContext context) throws Exception {
        BaseWebDriverManager.initDriver(browser, isRemote, remoteUrl);
        logger.info("Driver initialized for test: {}", context.getName());

        // Automatically navigate to base URL from EnvironmentConfig
        String baseUrl = EnvironmentConfig.getInstance().getUiBaseUrl();
        logger.info("Navigating to base URL: {}", baseUrl);
        try {
            BaseWebDriverManager.getDriver().get(baseUrl);
            waitForPageToLoad();  // JS readyState check
        } catch (Exception e) {
            logger.error("Error loading base URL: {}. Test cannot continue.", baseUrl, e);
            throw new RuntimeException("Base URL failed to load properly: " + baseUrl, e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver() {
        BaseWebDriverManager.quitDriver();
        logger.info("Driver quit after test");
    }

    /** Utility methods for logging & assertion */
    public void logStep(String message) {
        logger.info(message);
    }

    public void logStep(String message, Object... args) {
        logger.info(String.format(message, args));
    }

    public void assertStep(boolean condition, String message) {
        logStep("ASSERT: " + message);
        if (!condition) throw new AssertionError(message);
    }

    /** Navigation helper relative to base URL */
    public void navigateTo(String relativeUrl) {
        String fullUrl = EnvironmentConfig.getInstance().getUiBaseUrl() + relativeUrl;
        logger.info("Navigating to URL: {}", fullUrl);
        BaseWebDriverManager.getDriver().get(fullUrl);
    }

    protected void waitForPageToLoad() {
        new org.openqa.selenium.support.ui.WebDriverWait(BaseWebDriverManager.getDriver(), Duration.ofSeconds(20))
            .until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
        logger.info("Page fully loaded.");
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
}
