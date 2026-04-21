package pageobjects.proxy;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import config.EnvConfig;
import pageobjects.ChildRegistry;
import pageobjects.ScrollDirection;
import pageobjects.Stale;
import pageobjects.context.ScreenContext;
import org.openqa.selenium.*;
import support.Constants;
import support.actions.PageUtils;
import support.actions.scroll.*;

import java.util.List;

@Slf4j
@Getter
public class ElementProxy implements WebElement, Stale {

    protected SearchContext parent;
    protected By locator;
    protected ScrollDirection scrollDirection;
    protected boolean waitSync;
    protected boolean alwaysOnScreen;
    protected ScrollActions scrollActions;

    private WebElement delegate;
    private boolean stale = true;

    public ElementProxy(SearchContext parent, By locator,
                        ScrollDirection scrollDirection,
                        boolean waitSync, boolean alwaysOnScreen) {
        init(parent, locator, scrollDirection, waitSync, alwaysOnScreen);
    }

    protected ElementProxy() {}

    protected void init(SearchContext parent, By locator,
                        ScrollDirection scrollDirection,
                        boolean waitSync, boolean alwaysOnScreen) {
        this.parent = parent;
        this.locator = locator;
        this.scrollDirection = scrollDirection;
        this.waitSync = waitSync;
        this.alwaysOnScreen = alwaysOnScreen;
        if (parent instanceof ChildRegistry registry) {
            if (EnvConfig.getInstance().isStaleLog()) log.debug("[addChild]   {} registered with {}", locator, registry.getClass().getSimpleName());
            registry.addChild(this);
        }
        if (!scrollDirection.equals(ScrollDirection.NONE))
            switch (scrollDirection) {
                case LEFT: scrollActions = ScrollLeftActions.builder().scrollIterationCount(Constants.IterationData.TWOS).build();
                break;
                case RIGHT: scrollActions = ScrollRightActions.builder().scrollIterationCount(Constants.IterationData.TWOS).build();
                break;
                case UP: scrollActions = ScrollUpActions.builder().scrollIterationCount(Constants.IterationData.TWOS).build();
                break;
                case DOWN: scrollActions = ScrollDownActions.builder().scrollIterationCount(Constants.IterationData.TWOS).build();
                break;
                default:
            }
    }

    public WebElement resolve() {
        if (stale) {
            if (!scrollDirection.equals(ScrollDirection.NONE)) {
                ScrollData scrollData = new ScrollData(false, null);
                try {
                    scrollData = PageUtils.getInstance().scrollTillElementIsDisplayed(locator, parent, scrollActions);
                } catch (ContainerNotFoundException exception) {
                    delegate = new NoSuchElementProxy(exception);
                    ScreenContext.invalidateCurrent();
                    return delegate;
                }

                if (scrollData.isScrolled()) {
                    ScreenContext.invalidateCurrent();
                    stale = false;
                }

                if (scrollData.getElement() != null) {
                    delegate = scrollData.getElement();
                } else {
                    delegate = new NoSuchElementProxy(locator);
                }
                return delegate;
            } else {
                try {
                    delegate = parent.findElement(locator);
                    stale = false;
                } catch (ContainerNotFoundException | ItemElementNotFoundException e) {
                    delegate = new NoSuchElementProxy(e);
                } catch (NoSuchElementException e) {
                    delegate = new NoSuchElementProxy(locator);
                }
            }
        }
        return delegate;
    }

    @Override
    public void markStale() {
        if (EnvConfig.getInstance().isStaleLog()) log.debug("[markStale]  {}", locator);
        stale = true;
    }

    @Override
    public String getText() {
        return resolve().getText();
    }

    @Override
    public boolean isDisplayed() {
        return resolve().isDisplayed();
    }

    @Override
    public boolean isEnabled() {
        return resolve().isEnabled();
    }

    @Override
    public boolean isSelected() {
        return resolve().isSelected();
    }

    @Override
    public String getAttribute(String name) {
        return resolve().getAttribute(name);
    }

    @Override
    public String getDomAttribute(String name) {
        return resolve().getDomAttribute(name);
    }

    @Override
    public String getDomProperty(String name) {
        return resolve().getDomProperty(name);
    }

    @Override
    public String getTagName() {
        return resolve().getTagName();
    }

    @Override
    public Point getLocation() {
        return resolve().getLocation();
    }

    @Override
    public Dimension getSize() {
        return resolve().getSize();
    }

    @Override
    public Rectangle getRect() {
        return resolve().getRect();
    }

    @Override
    public String getCssValue(String propertyName) {
        return resolve().getCssValue(propertyName);
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> outputType) {
        return resolve().getScreenshotAs(outputType);
    }

    @Override
    public List<WebElement> findElements(By by) {
        return resolve().findElements(by);
    }

    @Override
    public WebElement findElement(By by) {
        return resolve().findElement(by);
    }

    @Override
    public void click() {
        resolve().click();
        ScreenContext.invalidateCurrent();
    }

    @Override
    public void sendKeys(CharSequence... keysToSend) {
        resolve().sendKeys(keysToSend);
        ScreenContext.invalidateCurrent();
    }

    @Override
    public void submit() {
        resolve().submit();
        ScreenContext.invalidateCurrent();
    }

    @Override
    public void clear() {
        resolve().clear();
        ScreenContext.invalidateCurrent();
    }
}
