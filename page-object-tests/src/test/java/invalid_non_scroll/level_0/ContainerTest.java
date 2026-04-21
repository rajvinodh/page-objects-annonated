package invalid_non_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow2.ContainerDemoScreen;

public class ContainerTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction() {
        ContainerDemoScreen screen = NavigationHelper.goToContainerComponents();
        UISoftAssert.getInstance().assertFalse(screen.invalidLoginForm.isDisplayed(), "invalidLoginForm is displayed");
        try {
            screen.invalidLoginForm.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_login_form_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_login_form_container]");
    }
}