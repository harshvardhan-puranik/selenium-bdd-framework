package com.training.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.logging.Logger;

public class SmartLocator {
    private static final Logger LOGGER = Logger.getLogger(SmartLocator.class.getName());
    private static boolean degraded = false;

    private final By primary;
    private final By fallback;

    public SmartLocator(By primary, By fallback) {
        this.primary = primary;
        this.fallback = fallback;
    }

    public WebElement find(WebDriver driver) {
        try {
            return driver.findElement(primary);
        } catch (NoSuchElementException e) {
            degraded = true;
            LOGGER.warning(String.format(
                "DEGRADED RUN — SELF-HEALING TRIGGERED: primary locator [%s] failed; fell back to [%s]",
                primary, fallback
            ));
            return driver.findElement(fallback);
        }
    }

    public static boolean isDegraded() { return degraded; }
    public static void resetDegradedFlag() { degraded = false; }
}
