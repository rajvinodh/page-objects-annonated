package invalid_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow3.ProductListScreen;

public class LazyTest extends BaseTest {

    @Test
    public void testByNonAction() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertFalse(screen.invalidProductCardsWithScroll.isDisplayed());
    }

    @Test
    public void testByAction() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        try {
            screen.invalidProductCardsWithScroll.click();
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
            screen.invalidProductCardsWithScroll.getItem(0);
        } catch (IndexOutOfBoundsException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Item index 0 is out of bounds — list has 0 items");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw IndexOutOfBoundsException[Item index 0 is out of bounds — list has 0 items]");
    }
}
