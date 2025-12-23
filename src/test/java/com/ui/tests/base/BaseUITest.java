package com.ui.tests.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public abstract class BaseUITest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseUITest.class);
    protected WebDriver driver;
    protected static final String BASE_URL = "https://the-internet.herokuapp.com";

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("Starting UI Test Suite");
        logger.info("Browser: {}", getBrowser());
        logger.info("Headless: {}", isHeadless());
        logger.info("Base URL: {}", BASE_URL);
        logger.info("========================================");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        logger.info("Setting up WebDriver for: {}", this.getClass().getSimpleName());
        driver = createDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Tearing down WebDriver for: {}", this.getClass().getSimpleName());
        if (driver != null) {
            driver.quit();
        }
    }

    private WebDriver createDriver() {
        String browser = getBrowser();
        boolean headless = isHeadless();

        return switch (browser.toLowerCase()) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("--headless");
                }
                yield new FirefoxDriver(options);
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
                yield new ChromeDriver(options);
            }
        };
    }

    private String getBrowser() {
        return System.getProperty("browser", "chrome");
    }

    private boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    protected void navigateTo(String path) {
        String url = BASE_URL + path;
        logger.info("Navigating to: {}", url);
        driver.get(url);
    }
}
