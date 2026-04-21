package valid_non_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow1.ElementsAndStaleScreen;

public class ElementsTest extends BaseTest {

    @Test
    public void titleIsVisibleOnLoad() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();
        UISoftAssert.getInstance().assertEquals(screen.title.getText(), "Element Demo");
        UISoftAssert.getInstance().assertTrue(screen.searchInput.isDisplayed(), "searchInput not displayed");
    }

    @Test
    public void resultSectionAbsentBeforeSearch() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();
        UISoftAssert.getInstance().assertFalse(screen.resultSection.isDisplayed());
    }

    @Test
    public void searchShowsResults() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();

        screen.searchInput.sendKeys("shoes");
        screen.searchButton.click();

        UISoftAssert.getInstance().assertTrue(screen.resultSection.isDisplayed());
        UISoftAssert.getInstance().assertEquals(screen.resultCount.getText(), "2 results for shoes");
        UISoftAssert.getInstance().assertEquals(screen.result1Name.getText(), "Nike Air Max");
        UISoftAssert.getInstance().assertEquals(screen.result1Price.getText(), "$120");
        UISoftAssert.getInstance().assertEquals(screen.result2Name.getText(), "Adidas Runner");
        UISoftAssert.getInstance().assertEquals(screen.result2Price.getText(), "$85");
    }

    @Test
    public void stalePropagatesAfterSearch() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();

        // DOM changes on search button click — all proxies become stale
        screen.searchInput.sendKeys("test");
        screen.searchButton.click();

        // Re-resolution must succeed — proxies re-fetched after stale invalidation
        UISoftAssert.getInstance().assertTrue(screen.resultSection.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.resultCount.getText().contains("test"));
    }

    @Test
    public void clearRemovesResults() {
        ElementsAndStaleScreen screen = NavigationHelper.goToElementsAndStale();

        screen.searchInput.sendKeys("boots");
        screen.searchButton.click();
        UISoftAssert.getInstance().assertTrue(screen.resultSection.isDisplayed());

        // Another DOM change — stale invalidation fires again
        screen.clearButton.click();

        UISoftAssert.getInstance().assertFalse(screen.resultSection.isDisplayed());
    }
}
