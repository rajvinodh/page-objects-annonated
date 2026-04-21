package invalid_scroll.level_1.lazy;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow3.ProductListScreen;

public class ElementTest extends BaseTest {

    @Test
    public void invalidNonScrollLazyLevelElementByNonAction(){
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertFalse(screen.productCards.getItem(0).invalidNameWithScroll.isDisplayed());
    }

    @Test
    public void invalidNonScrollLazyLevelElementByAction(){
        ProductListScreen screen = NavigationHelper.goToProductList();
        try {
            screen.productCards.getItem(0).invalidNameWithScroll.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0],
                    "Element not found: AppiumBy.id: invalid_product_card_name");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_product_card_name]");
    }
}
