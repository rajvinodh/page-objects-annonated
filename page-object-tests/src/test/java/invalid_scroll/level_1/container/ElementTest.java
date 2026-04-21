package invalid_scroll.level_1.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow2.ContainerDemoScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByNonAction() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();
        UISoftAssert.getInstance().assertFalse(screen.loginForm.invalidErrorMessage.isDisplayed(), "errorMessage is displayed");
    }

    @Test
    public void testByAction() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();
        try {
            screen.loginForm.invalidErrorMessage.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: login_form_error");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: login_form_error]");
    }

    @Test
    public void testInvalidContainerByBothActionAndNonAction(){
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();

        try {
            screen.invalidLoginFormWithScroll.username.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_login_form_container] — cannot resolve child: AppiumBy.id: login_form_username");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: invalid_login_form_container] — cannot resolve child: AppiumBy.id: login_form_username]");
    }
}
