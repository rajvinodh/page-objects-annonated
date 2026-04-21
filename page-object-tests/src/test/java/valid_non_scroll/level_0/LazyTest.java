package valid_non_scroll.level_0;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow3.ProductCard;
import schemas.flow3.ProductListScreen;

public class LazyTest extends BaseTest {

    @Test
    public void listIsPresentOnLoad() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertTrue(screen.productCards.isDisplayed());
    }

    @Test
    public void emptyStateAbsentWhenProductsExist() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertFalse(screen.emptyState.isDisplayed());
    }

    @Test
    public void cartStartsAtZero() {
        ProductListScreen screen = NavigationHelper.goToProductList();
        UISoftAssert.getInstance().assertEquals(screen.cartCount.getText(), "Cart: 0");
    }

    @Test
    public void getItemByIndex() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        ProductCard first = screen.productCards.getItem(0);
        UISoftAssert.getInstance().assertEquals(first.name.getText(), "Nike Air Max");
        UISoftAssert.getInstance().assertEquals(first.price.getText(), "$120");

        ProductCard second = screen.productCards.getItem(1);
        UISoftAssert.getInstance().assertEquals(second.name.getText(), "Adidas Runner");
        UISoftAssert.getInstance().assertEquals(second.price.getText(), "$85");
    }

    @Test
    public void findItemByPredicate() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        ProductCard puma = screen.productCards.findItem(
                item -> item.name.getText().equals("Puma Speed"));

        UISoftAssert.getInstance().assertEquals(puma.price.getText(), "$95");
    }

    @Test
    public void saleBadgePresentOnSaleItems() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        // Index 0 (Nike Air Max) and 2 (Puma Speed) have SALE badge
        UISoftAssert.getInstance().assertTrue(screen.productCards.getItem(0).badge.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.productCards.getItem(2).badge.isDisplayed());
    }

    @Test
    public void saleBadgeAbsentOnNonSaleItems() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        // Index 1 (Adidas Runner), 3 (New Balance), 4 (Reebok Classic) have no badge
        UISoftAssert.getInstance().assertFalse(screen.productCards.getItem(1).badge.isDisplayed());
        UISoftAssert.getInstance().assertFalse(screen.productCards.getItem(3).badge.isDisplayed());
        UISoftAssert.getInstance().assertFalse(screen.productCards.getItem(4).badge.isDisplayed());
    }

    @Test
    public void addToCartUpdatesCartCount() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        // click triggers stale invalidation — cartCount re-resolves on next access
        screen.productCards.getItem(0).addButton.click();
        UISoftAssert.getInstance().assertEquals(screen.cartCount.getText(), "Cart: 1");

        screen.productCards.getItem(1).addButton.click();
        UISoftAssert.getInstance().assertEquals(screen.cartCount.getText(), "Cart: 2");
    }

    @Test
    public void staleReResolvesAfterAddToCart() {
        ProductListScreen screen = NavigationHelper.goToProductList();

        // After add, the entire proxy tree is stale — getItem() re-fetches from DOM
        screen.productCards.getItem(2).addButton.click();

        // All list items still accessible after stale invalidation
        UISoftAssert.getInstance().assertEquals(screen.productCards.getItem(0).name.getText(), "Nike Air Max");
        UISoftAssert.getInstance().assertEquals(screen.productCards.getItem(4).name.getText(), "Reebok Classic");
    }
}