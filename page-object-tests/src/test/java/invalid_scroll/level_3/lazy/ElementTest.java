package invalid_scroll.level_3.lazy;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow5.NestedContainerPageScreen;

public class ElementTest extends BaseTest {

    @Test
    public void invalidNonScrollLazyLevelElementByNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.deepItems.getItem(1).invalidLabelWithScroll.isDisplayed());
    }

    @Test
    public void invalidNonScrollLazyLevelElementByAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        try {
            screen.outerContainer.innerContainer.deepItems.getItem(2).invalidLabelWithScroll.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0],
                    "Element not found: AppiumBy.id: invalid_deep_item_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_deep_item_label]");
    }
}
