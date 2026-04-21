package pageobjects.base;

import lombok.Getter;
import org.openqa.selenium.*;
import pageobjects.proxy.ItemElementNotFoundException;

import java.util.List;

@Getter
public abstract class BaseItem implements SearchContext {

    private WebElement boundElement;
    private By listLocator;
    private int itemIndex;

    public void bindTo(WebElement element, By listLocator, int itemIndex) {
        this.boundElement = element;
        this.listLocator = listLocator;
        this.itemIndex = itemIndex;
    }

    @Override
    public WebElement findElement(By by) {
        try {
            return boundElement.findElement(by);
        } catch (NoSuchElementException e) {
            throw new ItemElementNotFoundException(by, listLocator, itemIndex);
        }
    }

    @Override
    public List<WebElement> findElements(By by) {
        return boundElement.findElements(by);
    }
}
