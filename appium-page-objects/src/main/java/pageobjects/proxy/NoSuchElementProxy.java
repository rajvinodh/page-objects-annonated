package pageobjects.proxy;

import lombok.Getter;
import org.openqa.selenium.*;

import java.util.List;

@Getter
public class NoSuchElementProxy implements WebElement {

    private final By locator;
    private final RuntimeException cause;

    NoSuchElementProxy(By locator) {
        this.locator = locator;
        this.cause = null;
    }

    NoSuchElementProxy(RuntimeException cause) {
        this.locator = null;
        this.cause = cause;
    }

    @Override public String getText()                         { return ""; }
    @Override public boolean isDisplayed()                   { return false; }
    @Override public boolean isEnabled()                     { return false; }
    @Override public boolean isSelected()                    { return false; }
    @Override public String getAttribute(String name)        { return null; }
    @Override public String getDomAttribute(String name)     { return null; }
    @Override public String getDomProperty(String name)      { return null; }
    @Override public String getTagName()                     { return ""; }
    @Override public Point getLocation()                     { throw noSuch(); }
    @Override public Dimension getSize()                     { throw noSuch(); }
    @Override public Rectangle getRect()                     { throw noSuch(); }
    @Override public String getCssValue(String propertyName) { return ""; }

    @Override
    public List<WebElement> findElements(By by) {
        throw noSuch();
    }

    @Override public void click()                              { throw noSuch(); }
    @Override public void sendKeys(CharSequence... keys)       { throw noSuch(); }
    @Override public void submit()                             { throw noSuch(); }
    @Override public void clear()                              { throw noSuch(); }
    @Override public WebElement findElement(By by)            { throw noSuch(); }

    @Override
    public <X> X getScreenshotAs(OutputType<X> outputType) {
        throw noSuch();
    }

    private RuntimeException noSuch() {
        return cause != null ? cause : new NoSuchElementException("Element not found: " + locator);
    }
}
