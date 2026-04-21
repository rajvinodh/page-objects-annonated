package invalid_non_scroll.level_1.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow5.NestedContainerPageScreen;

public class ContainerTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.invalidInnerContainer.isDisplayed(), "invalidInnerContainer is displayed");
        try {
            screen.outerContainer.invalidInnerContainer.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_inner_container]");
    }

    @Test
    public void testInvalidContainerByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.wrongOuterContainer.innerContainer.isDisplayed(), "wrongOuterContainer is displayed");
        try {
            screen.wrongOuterContainer.innerContainer.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: wrong_outer_container] — cannot resolve child: AppiumBy.id: inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: wrong_outer_container] — cannot resolve child: AppiumBy.id: inner_container]");
    }
}
