package valid_non_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow2.ContainerDemoScreen;

public class ContainerTest extends BaseTest {

    @Test
    public void headerAlwaysVisible() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        // Header container always present — children scoped through it
        UISoftAssert.getInstance().assertEquals(screen.header.title.getText(), "Container Demo");
        UISoftAssert.getInstance().assertEquals(screen.header.subtitle.getText(), "Step 1: Login");
    }

    @Test
    public void loginFormVisibleProfileAbsentOnLoad() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        UISoftAssert.getInstance().assertTrue(screen.loginForm.isDisplayed());
        UISoftAssert.getInstance().assertFalse(screen.profile.isDisplayed());
    }

    @Test
    public void errorShownOnEmptyLogin() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        // Error hidden initially
        UISoftAssert.getInstance().assertFalse(screen.loginForm.errorMessage.isDisplayed());

        // Submit with empty fields → error appears
        screen.loginForm.submitButton.click();

        UISoftAssert.getInstance().assertTrue(screen.loginForm.errorMessage.isDisplayed());
        UISoftAssert.getInstance().assertEquals(screen.loginForm.errorMessage.getText(), "Invalid credentials");
    }

    @Test
    public void loginTransitionsToProfile() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        screen.loginForm.username.sendKeys("testuser");
        screen.loginForm.password.sendKeys("secret");
        screen.loginForm.submitButton.click();

        // After login — profile visible, login form gone, header subtitle updated
        UISoftAssert.getInstance().assertFalse(screen.loginForm.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.profile.isDisplayed());
        UISoftAssert.getInstance().assertEquals(screen.header.subtitle.getText(), "Step 2: Profile");
    }

    @Test
    public void profileShowsEnteredUsername() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        screen.loginForm.username.sendKeys("alice");
        screen.loginForm.password.sendKeys("pw");
        screen.loginForm.submitButton.click();

        // Profile children are scoped through profile_container
        UISoftAssert.getInstance().assertEquals(screen.profile.name.getText(), "alice");
        UISoftAssert.getInstance().assertEquals(screen.profile.email.getText(), "alice@demo.com");
    }

    @Test
    public void logoutReturnsToLoginState() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        screen.loginForm.username.sendKeys("bob");
        screen.loginForm.password.sendKeys("pw");
        screen.loginForm.submitButton.click();
        UISoftAssert.getInstance().assertTrue(screen.profile.isDisplayed());

        screen.profile.logoutButton.click();

        UISoftAssert.getInstance().assertFalse(screen.profile.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.loginForm.isDisplayed());
        UISoftAssert.getInstance().assertEquals(screen.header.subtitle.getText(), "Step 1: Login");
    }
}