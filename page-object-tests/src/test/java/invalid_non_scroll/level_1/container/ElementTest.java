package invalid_non_scroll.level_1.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow2.ContainerDemoScreen;

public class ElementTest extends BaseTest {
    @Test
    public void testValidContainerByBothActionAndNonAction(){
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        UISoftAssert.getInstance().assertFalse(screen.loginForm.errorMessage.isDisplayed(), "errorMessage is displayed");
        try {
            screen.loginForm.errorMessage.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: login_form_error");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: login_form_error]");
    }

    @Test
    public void testInvalidContainerByBothActionAndNonAction(){
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        UISoftAssert.getInstance().assertFalse(screen.invalidLoginForm.username.isDisplayed(), "username is displayed");
        try {
            screen.invalidLoginForm.username.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_login_form_container] — cannot resolve child: AppiumBy.id: login_form_username");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: invalid_login_form_container] — cannot resolve child: AppiumBy.id: login_form_username]");
    }
}
