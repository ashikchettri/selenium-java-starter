package com.ui.tests.home;

import com.ui.tests.base.BaseUITest;
import com.ui.tests.pages.HomePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HomePageTest extends BaseUITest {

    private HomePage homePage;

    @BeforeMethod
    public void navigateToHomePage() {
        navigateTo("");
        homePage = new HomePage(driver);
    }

    @Test(description = "Verify home page loads successfully")
    public void testHomePageLoads() {
        logger.info("Testing home page loads");

        assertThat(homePage.getHeading())
                .as("Heading should be 'Welcome to the-internet'")
                .isEqualTo("Welcome to the-internet");
    }

    @Test(description = "Verify home page has available examples")
    public void testAvailableExamples() {
        logger.info("Testing available examples on home page");

        int exampleCount = homePage.getExampleCount();
        logger.info("Found {} examples on home page", exampleCount);

        assertThat(exampleCount)
                .as("Home page should have multiple examples available")
                .isGreaterThan(10);
    }

    @Test(description = "Verify specific examples are available")
    public void testSpecificExamplesAvailable() {
        logger.info("Testing specific examples are available");

        assertThat(homePage.isExampleAvailable("Form Authentication"))
                .as("Form Authentication example should be available")
                .isTrue();

        assertThat(homePage.isExampleAvailable("Checkboxes"))
                .as("Checkboxes example should be available")
                .isTrue();

        assertThat(homePage.isExampleAvailable("Dropdown"))
                .as("Dropdown example should be available")
                .isTrue();
    }

    @Test(description = "Verify navigation to Form Authentication page")
    public void testNavigateToFormAuthentication() {
        logger.info("Testing navigation to Form Authentication");

        homePage.clickExample("Form Authentication");

        assertThat(driver.getCurrentUrl())
                .as("URL should contain /login")
                .contains("/login");
    }

    @Test(description = "Verify page title is correct")
    public void testPageTitle() {
        logger.info("Testing page title");

        assertThat(driver.getTitle())
                .as("Page title should be 'The Internet'")
                .isEqualTo("The Internet");
    }
}
