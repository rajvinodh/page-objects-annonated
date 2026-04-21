package pageobjects.proxy;

import pageobjects.ScrollDirection;
import pageobjects.base.BaseItem;
import pageobjects.context.ScreenContext;
import support.actions.PageUtils;
import support.actions.scroll.ScrollData;
import org.openqa.selenium.*;

import java.util.List;
import java.util.function.Predicate;

public class LazyProxy<T extends BaseItem> extends ElementProxy {

    private final java.util.function.Supplier<? extends T> itemFactory;

    public LazyProxy(SearchContext parent, By locator,
                     java.util.function.Supplier<? extends T> itemFactory,
                     ScrollDirection scrollDirection,
                     boolean waitSync, boolean alwaysOnScreen) {
        super(parent, locator, scrollDirection, waitSync, alwaysOnScreen);
        this.itemFactory = itemFactory;
    }

    private List<WebElement> fetchRows() {
        if (!scrollDirection.equals(ScrollDirection.NONE)) {
            ScrollData scrollData = PageUtils.getInstance()
                    .scrollTillElementIsDisplayed(locator, parent, scrollActions);
            if (scrollData.isScrolled()) {
                ScreenContext.invalidateCurrent();
            }
            if (scrollData.getElement() == null) {
                return List.of();
            }
        }
        return parent.findElements(locator);
    }

    public T getItem(int index) {
        List<WebElement> rows = fetchRows();
        if (index >= rows.size()) {
            throw new IndexOutOfBoundsException(
                    "Item index " + index + " is out of bounds — list has " + rows.size() + " items");
        }
        T item = itemFactory.get();
        item.bindTo(rows.get(index), locator, index);
        return item;
    }

    public T findItem(Predicate<T> predicate) {
        List<WebElement> rows = fetchRows();
        for (int i = 0; i < rows.size(); i++) {
            T item = itemFactory.get();
            item.bindTo(rows.get(i), locator, i);
            if (predicate.test(item)) {
                return item;
            }
        }
        throw new NoSuchElementException("No item in list matched the given predicate");
    }
}
