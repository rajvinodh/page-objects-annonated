package valid_non_scroll;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow4.Category;
import schemas.flow4.NestedLazyScreen;

public class NestedLazyTest extends BaseTest {

    @Test
    public void titleVisibleOnLoad() {
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();
        UISoftAssert.getInstance().assertEquals(screen.title.getText(), "Categories");
    }

    @Test
    public void categoryNamesCorrect() {
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();

        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(0).name.getText(), "Electronics");
        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(1).name.getText(), "Clothing");
        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(2).name.getText(), "Books");
    }

    @Test
    public void electronicsCarouselItems() {
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();
        Category electronics = screen.categories.getItem(0);
        electronics.carousel.getItem(0).label.click();
        UISoftAssert.getInstance().assertEquals(electronics.carousel.getItem(0).label.getText(), "iPhone");
        UISoftAssert.getInstance().assertEquals(electronics.carousel.getItem(0).price.getText(), "$999");
        UISoftAssert.getInstance().assertEquals(electronics.carousel.getItem(1).label.getText(), "MacBook");
        UISoftAssert.getInstance().assertEquals(electronics.carousel.getItem(2).label.getText(), "iPad");
        UISoftAssert.getInstance().assertEquals(electronics.carousel.getItem(2).price.getText(), "$599");
    }

    @Test
    public void clothingCarouselItems() {
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();
        Category clothing = screen.categories.getItem(1);

        UISoftAssert.getInstance().assertEquals(clothing.carousel.getItem(0).label.getText(), "T-Shirt");
        UISoftAssert.getInstance().assertEquals(clothing.carousel.getItem(0).price.getText(), "$29");
        UISoftAssert.getInstance().assertEquals(clothing.carousel.getItem(2).label.getText(), "Jacket");
    }

    @Test
    public void booksCarouselItems() {
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();
        Category books = screen.categories.getItem(2);

        UISoftAssert.getInstance().assertEquals(books.carousel.getItem(1).label.getText(), "Textbook");
        UISoftAssert.getInstance().assertEquals(books.carousel.getItem(1).price.getText(), "$45");
    }

    @Test
    public void deepNestedAccess() {
        // The key path: screen.categories.getItem(N).carousel.getItem(M).label.getText()
        NestedLazyScreen screen = NavigationHelper.goToNestedLazy();

        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(0).carousel.getItem(2).label.getText(), "iPad");
        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(1).carousel.getItem(0).label.getText(), "T-Shirt");
        UISoftAssert.getInstance().assertEquals(screen.categories.getItem(2).carousel.getItem(1).price.getText(), "$45");
    }
}