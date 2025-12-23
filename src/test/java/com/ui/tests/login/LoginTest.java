package com.ui.tests.login;

import com.ui.tests.base.BaseUITest;
import com.ui.tests.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseUITest {

    private LoginPage loginPage;

    // Valid credentials for the-internet.herokuapp.com
    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";

    @BeforeMethod
    public void navigateToLoginPage() {
        navigateTo("/login");
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        logger.info("Testing successful login");

        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        assertThat(loginPage.isLogoutButtonDisplayed())
                .as("Logout button should be displayed after successful login")
                .isTrue();

        assertThat(loginPage.getFlashMessage())
                .as("Flash message should indicate successful login")
                .contains("You logged into a secure area");
    }

    @Test(description = "Verify login fails with invalid username")
    public void testLoginWithInvalidUsername() {
        logger.info("Testing login with invalid username");

        loginPage.login("invaliduser", VALID_PASSWORD);

        assertThat(loginPage.getFlashMessage())
                .as("Flash message should indicate invalid username")
                .contains("Your username is invalid");
    }

    @Test(description = "Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        logger.info("Testing login with invalid password");

        loginPage.login(VALID_USERNAME, "wrongpassword");

        assertThat(loginPage.getFlashMessage())
                .as("Flash message should indicate invalid password")
                .contains("Your password is invalid");
    }

    @Test(description = "Verify logout functionality")
    public void testLogout() {
        logger.info("Testing logout functionality");

        // First login
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        loginPage.waitForLogoutButton();

        // Then logout
        loginPage.clickLogout();

        assertThat(loginPage.getFlashMessage())
                .as("Flash message should indicate successful logout")
                .contains("You logged out of the secure area");
    }

    @Test(description = "Verify login page elements are displayed")
    public void testLoginPageElements() {
        logger.info("Testing login page elements");

        assertThat(driver.getTitle())
                .as("Page title should contain 'The Internet'")
                .contains("The Internet");

        assertThat(driver.findElement(org.openqa.selenium.By.tagName("h2")).getText())
                .as("Page should have Login Page heading")
                .isEqualTo("Login Page");
    }
}
