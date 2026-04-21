package invalid_non_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow3.ProductListScreen;

@Slf4j
public class LazyTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertFalse(screen.invalidProductCards.isDisplayed());
        try {
            screen.invalidProductCards.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"invalid_product_card_\\d+\")");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.androidUIAutomator: new UiSelector().resourceIdMatches(\"invalid_product_card_\\d+\")]");
    }

    @Test
    public void testElementsAccess() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        try {
            screen.invalidProductCards.getItem(0);
        } catch (IndexOutOfBoundsException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Item index 0 is out of bounds — list has 0 items");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw IndexOutOfBoundsException[Item index 0 is out of bounds — list has 0 items]");
    }
}
