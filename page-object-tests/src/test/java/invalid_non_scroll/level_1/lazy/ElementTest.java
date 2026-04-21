package invalid_non_scroll.level_1.lazy;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import pageobjects.proxy.ItemElementNotFoundException;
import schemas.flow3.ProductListScreen;

public class ElementTest extends BaseTest {
    @Test
    public void testByBothActionAndNonAction(){
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertFalse(screen.productCards.getItem(0).invalidName.isDisplayed());
        try {
            screen.productCards.getItem(0).invalidName.click();
        } catch (ItemElementNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0],
                    "Element not found: AppiumBy.id: invalid_product_card_name (in list [AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"product_card_\\d+\")] at index 0)");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ItemElementNotFoundException[Element not found: AppiumBy.id: invalid_product_card_name (in list [AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"product_card_\\d+\")] at index 0)]");
    }
}
