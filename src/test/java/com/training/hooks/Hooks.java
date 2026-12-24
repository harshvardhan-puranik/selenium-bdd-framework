package com.training.hooks;

import com.training.utils.ConfigReader;
import com.training.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
    public void captureScreenshotOnFailure(Scenario scenario) {
        System.out.println("[AFTER order=2] Checking scenario status for screenshot: " + scenario.getName());
        if (scenario.isFailed() && DriverFactory.getDriver() != null) {
            byte[] png = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", scenario.getName());

            try {
                Path dir = Path.of("target", "screenshots");
                Files.createDirectories(dir);
                String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                Files.write(dir.resolve(safeName + "_" + timestamp + ".png"), png);
            } catch (IOException e) {
                throw new RuntimeException("Failed to save screenshot to disk", e);
            }
        }
    }

    @After(value = "not @api", order = 1)
    public void quitDriver() {
        System.out.println("[AFTER order=1] Quitting WebDriver via DriverFactory");
        DriverFactory.quitDriver();
    }
}
