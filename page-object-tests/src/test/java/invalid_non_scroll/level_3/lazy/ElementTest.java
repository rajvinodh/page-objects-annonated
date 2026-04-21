package invalid_non_scroll.level_3.lazy;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import pageobjects.proxy.ItemElementNotFoundException;
import schemas.flow5.NestedContainerPageScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.deepItems.getItem(0).invalidLabel.isDisplayed());
        try {
            screen.outerContainer.innerContainer.deepItems.getItem(0).invalidLabel.click();
        } catch (ItemElementNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0],
                    "Element not found: AppiumBy.id: invalid_deep_item_label (in list [AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"deep_item_\\d+\")] at index 0)");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ItemElementNotFoundException[Element not found: AppiumBy.id: invalid_deep_item_label (in list [AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"deep_item_\\d+\")] at index 0)]");
    }
}
