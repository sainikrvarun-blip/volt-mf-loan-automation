package com.volt.automation.base;

import com.volt.automation.configs.EnvironmentConfig;
import com.volt.automation.driver.BaseWebDriverManager;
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
        String baseUrl = EnvironmentConfig.getInstance().getBaseUrl();
        logger.info("Navigating to base URL: {}", baseUrl);
        BaseWebDriverManager.getDriver().get(baseUrl);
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

    public void assertStep(boolean condition, String message) {
        logStep("ASSERT: " + message);
        if (!condition) throw new AssertionError(message);
    }

    /** Navigation helper relative to base URL */
    public void navigateTo(String relativeUrl) {
        String fullUrl = EnvironmentConfig.getInstance().getBaseUrl() + relativeUrl;
        logger.info("Navigating to URL: {}", fullUrl);
        BaseWebDriverManager.getDriver().get(fullUrl);
    }
}
