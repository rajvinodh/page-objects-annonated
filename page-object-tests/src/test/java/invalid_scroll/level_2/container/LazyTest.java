package invalid_scroll.level_2.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow5.NestedContainerPageScreen;

public class LazyTest extends BaseTest {

    @Test
    public void testByNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.invalidDeepItemsWithScroll.isDisplayed());
    }

    @Test
    public void testByAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        try {
            screen.outerContainer.innerContainer.invalidDeepItemsWithScroll.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"invalid_deep_item_\\d+\")");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"invalid_deep_item_\\d+\")]");
    }

    @Test
    public void testElementsAccess() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        try {
            screen.outerContainer.innerContainer.invalidDeepItemsWithScroll.getItem(0);
        } catch (IndexOutOfBoundsException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Item index 0 is out of bounds — list has 0 items");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw IndexOutOfBoundsException[Item index 0 is out of bounds — list has 0 items]");

    }
}
