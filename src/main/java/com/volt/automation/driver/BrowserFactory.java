package com.volt.automation.driver;

import com.volt.automation.base.ChromeDriverImpl;

public class BrowserFactory {

    public static BrowserDriver getBrowserDriver(String browserName) {
        if (browserName == null) {
            throw new IllegalArgumentException("Browser name cannot be null");
        }

        switch (browserName.toLowerCase()) {
            case "chrome":
                return new ChromeDriverImpl();
            // future browsers can be added here
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
    }
}
