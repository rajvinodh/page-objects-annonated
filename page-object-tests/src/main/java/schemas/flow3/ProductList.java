package schemas.flow3;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Lazy;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;
import pageobjects.proxy.ElementProxy;
import pageobjects.proxy.LazyProxy;

@Screen
public class ProductList extends BaseScreen {

    @Element(android = @Find(resourceId = "product_screen_title"),
            ios = @Find(resourceId = "product_screen_title"))
    public ElementProxy title;

    @Element(android = @Find(resourceId = "product_cart_count"),
            ios = @Find(resourceId = "product_cart_count"))
    public ElementProxy cartCount;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"product_card_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'product_card_'"),
            waitSync = true)
    public LazyProxy<ProductCard> productCards;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_product_card_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'product_card_'"))
    public LazyProxy<ProductCard> invalidProductCards;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_product_card_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'product_card_'"),
            scrollDirection = ScrollDirection.DOWN)
    public LazyProxy<ProductCard> invalidProductCardsWithScroll;

    @Element(android = @Find(resourceId = "product_empty_state"),
            ios = @Find(resourceId = "product_empty_state"),
            waitSync = true,
            alwaysOnScreen = false)
    public ElementProxy emptyState;
}
