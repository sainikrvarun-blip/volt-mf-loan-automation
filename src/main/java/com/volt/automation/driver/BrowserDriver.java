package com.volt.automation.driver;

import org.openqa.selenium.WebDriver;

public interface BrowserDriver {
    WebDriver createDriver(boolean isRemote, String remoteUrl) throws Exception;
}
