package com.training.hooks;

import com.training.utils.ConfigReader;
import com.training.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before(order = 1)
    public void loadConfig() {
        System.out.println("[BEFORE order=1] Loading config for base.url=" + ConfigReader.get("base.url"));
    }

    @Before(value = "@api", order = 2)
    public void skipBrowserForApi() {
        System.out.println("[BEFORE @api order=2] Skipping browser startup for API scenario");
    }

    @Before(value = "not @api", order = 2)
    public void startDriver() {
        System.out.println("[BEFORE order=2] Starting WebDriver via DriverFactory");
        DriverFactory.initDriver();
    }

    @After(value = "not @api", order = 2)
    public void captureScreenshotStep(Scenario scenario) {
        System.out.println("[AFTER order=2] Screenshot check step for: " + scenario.getName());
    }

    @After(value = "not @api", order = 1)
    public void quitDriver() {
        System.out.println("[AFTER order=1] Quitting WebDriver via DriverFactory");
        DriverFactory.quitDriver();
    }
}
