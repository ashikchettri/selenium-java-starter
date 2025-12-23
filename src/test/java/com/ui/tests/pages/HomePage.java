package com.ui.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By heading = By.tagName("h1");
    private final By subHeading = By.tagName("h2");
    private final By availableExamples = By.cssSelector("ul li a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
    }

    public String getSubHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subHeading)).getText();
    }

    public List<WebElement> getAvailableExamples() {
        return driver.findElements(availableExamples);
    }

    public int getExampleCount() {
        return getAvailableExamples().size();
    }

    public void clickExample(String exampleName) {
        logger.info("Clicking on example: {}", exampleName);
        List<WebElement> examples = getAvailableExamples();
        for (WebElement example : examples) {
            if (example.getText().equalsIgnoreCase(exampleName)) {
                example.click();
                return;
            }
        }
        throw new RuntimeException("Example not found: " + exampleName);
    }

    public boolean isExampleAvailable(String exampleName) {
        return getAvailableExamples().stream()
                .anyMatch(e -> e.getText().equalsIgnoreCase(exampleName));
    }
}
