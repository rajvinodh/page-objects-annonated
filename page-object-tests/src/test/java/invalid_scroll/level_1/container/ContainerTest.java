package invalid_scroll.level_1.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow5.NestedContainerPageScreen;

public class ContainerTest extends BaseTest {

    @Test
    public void testByNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.invalidInnerContainerWithScroll.isDisplayed(), "invalidInnerContainerWithScroll is displayed");
    }

    @Test
    public void testByAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        try {
            screen.outerContainer.invalidInnerContainerWithScroll.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_inner_container]");
    }
}
