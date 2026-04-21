package support.actions.scroll;

import base.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;

import static support.actions.ThreadActions.getTestHelper;

public interface ElementSwipe {
    Logger log = LoggerFactory.getLogger(ElementSwipe.class);

    default void swipe(WebElement element, ScrollActions scrollActions) {
        if (scrollActions.isVertical()) {
            swipeVertical(element, scrollActions);
        } else {
            swipeHorizontal(element, scrollActions);
        }

        if (scrollActions.isTakeScreenshotAfterScroll()) {
            Allure.addAttachment(scrollActions.getScreenshotName(),
                    new ByteArrayInputStream(DriverManager.getDriver().getScreenshotAs(OutputType.BYTES)));
        }
    }

    default void swipeVertical(WebElement element, ScrollActions scrollActions) {
        Rectangle elementRect = element.getRect();
        getTestHelper().hardSwipe(
                elementRect.getX() + elementRect.getWidth() / 2,
                elementRect.getY() + (int) (elementRect.getHeight() * ((double) scrollActions.getStartPercentage() / 100)),
                elementRect.getX() + elementRect.getWidth() / 2,
                elementRect.getY() + (int) (elementRect.getHeight() * ((double) scrollActions.getEndPercentage() / 100)),
                scrollActions.getSwipeDuration());
    }

    default void swipeHorizontal(WebElement element, ScrollActions scrollActions) {
        Rectangle elementRect = element.getRect();
        getTestHelper().hardSwipe(
                elementRect.getX() + (int) (elementRect.getWidth() * ((double) scrollActions.getStartPercentage() / 100)),
                elementRect.getY() + elementRect.getHeight() / 2,
                elementRect.getX() + (int) (elementRect.getWidth() * ((double) scrollActions.getEndPercentage() / 100)),
                elementRect.getY() + elementRect.getHeight() / 2,
                scrollActions.getSwipeDuration());
    }
}
