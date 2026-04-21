package support.actions.scroll;

import base.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ContainerNotFoundException;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ItemElementNotFoundException;
import support.actions.ThreadActions;

import java.io.ByteArrayInputStream;
import java.util.Objects;

import static support.actions.ThreadActions.getTestHelper;
import static support.actions.scroll.ScrollUpActions.getInstance;

public interface Scroll extends ElementSwipe {
    Logger log = LoggerFactory.getLogger(Scroll.class);

    default ScrollData scrollTillElementIsDisplayed(By by, SearchContext searchContext, ScrollActions scrollActions) {
        Objects.requireNonNull(searchContext);
        boolean scrolled = false;
        for (int i = 0; i < scrollActions.getScrollIterationCount(); i++) {
            try {
                WebElement webElement = searchContext.findElement(by);
                return new ScrollData(scrolled, webElement);
            } catch (ContainerNotFoundException e) {
                    throw e;
            } catch (WebDriverException | ItemElementNotFoundException e) {
                log.info("Element not found, scrolling down...");
                if (searchContext instanceof WebElement webElement)
                    swipe(webElement, scrollActions);
                else if (searchContext instanceof ContainerProxy containerProxy)
                    swipe(containerProxy.resolve(), scrollActions);
                else if (searchContext instanceof BaseItem baseItem)
                    swipe(baseItem.getBoundElement(), scrollActions);
                else
                    scroll(scrollActions);
                scrolled = true;
            }
        }
        return new ScrollData(scrolled, null);
    }

    default ScrollData scrollTillElementIsDisplayed(By by, ScrollActions scrollActions) {
        return scrollTillElementIsDisplayed(by, DriverManager.getDriver(), scrollActions);
    }

    default ScrollData scrollTillElementIsDisplayed(By by, SearchContext searchContext) {
        return scrollTillElementIsDisplayed(by, searchContext, getInstance());
    }

    default void scroll(ScrollActions scrollActions) {
        if (scrollActions.isVertical()) {
            scrollVertical(scrollActions);
        } else {
            scrollHorizontal(scrollActions);
        }

        if (scrollActions.isTakeScreenshotAfterScroll()) {
            Allure.addAttachment(scrollActions.getScreenshotName(),
                    new ByteArrayInputStream(DriverManager.getDriver().getScreenshotAs(OutputType.BYTES)));
        }
    }

    default void scrollVertical(ScrollActions scrollActions) {
        getTestHelper()
                .hardSwipe(ThreadActions.getDeviceDimension().getWidth() / 2,
                        (int) (ThreadActions.getDeviceDimension().getHeight() * ((double) scrollActions.getStartPercentage() / 100)),
                        ThreadActions.getDeviceDimension().getWidth() / 2,
                        (int) (ThreadActions.getDeviceDimension().getHeight() * ((double) scrollActions.getEndPercentage() / 100)),
                        scrollActions.getSwipeDuration());
    }

    default void scrollHorizontal(ScrollActions scrollActions) {
        getTestHelper()
                .hardSwipe((int) (ThreadActions.getDeviceDimension().getWidth() * ((double) scrollActions.getStartPercentage() / 100)),
                        ThreadActions.getDeviceDimension().getHeight() / 2,
                        (int) (ThreadActions.getDeviceDimension().getWidth() * ((double) scrollActions.getEndPercentage() / 100)),
                        ThreadActions.getDeviceDimension().getHeight() / 2,
                        scrollActions.getSwipeDuration());
    }


}
