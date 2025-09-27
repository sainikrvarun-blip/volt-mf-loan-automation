package com.volt.automation.base;

import com.volt.automation.driver.BrowserDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class ChromeDriverImpl implements BrowserDriver {

    @Override
    public WebDriver createDriver(boolean isRemote, String remoteUrl) throws Exception {
        if (isRemote) {
            return new RemoteWebDriver(new URL(remoteUrl), new ChromeOptions());
        } else {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            return new ChromeDriver(options);
        }
    }
}
