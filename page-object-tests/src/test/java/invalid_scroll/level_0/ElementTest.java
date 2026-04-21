package invalid_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import schemas.flow1.ElementsAndStaleScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByNonAction() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();
        UISoftAssert.getInstance().assertFalse(screen.invalidSearchInputWithScroll.isDisplayed(), "invalidSearchInputWithScroll is displayed");
    }

    @Test
    public void testByAction() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();
        try {
            screen.invalidSearchInputWithScroll.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_elements_search_input");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_elements_search_input]");
    }
}