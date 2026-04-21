package support.actions.viewport;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import support.actions.ThreadActions;

import java.io.ByteArrayInputStream;

import static support.actions.ThreadActions.getTestHelper;

public interface ElementViewportHandler {
    Logger log = LoggerFactory.getLogger(ElementViewportHandler.class);

    default void alignToViewportYAxis(WebElement element, int offset, ElementViewportActions elementViewportActions) {
        if (offset < 0 || offset > 100) {
            throw new IllegalArgumentException("Offset must be non-negative, and =<100%");
        }

        Rectangle elementRect = element.getRect();
        int targetY = (int) (ThreadActions.getDeviceDimension().getHeight() * ((double) offset / 100));

        if (elementRect.getY() > targetY) {
            log.info("Scrolling up to align element to viewport Y-axis");
            getTestHelper()
                    .hardSwipe(ThreadActions.getDeviceDimension().getWidth() / 2,
                            elementRect.getY(),
                            ThreadActions.getDeviceDimension().getWidth() / 2,
                            targetY / 2,
                            elementViewportActions.getSwipeDuration());

            if (elementViewportActions.isTakeScreenshotAfterScroll()) {
                Allure.addAttachment(elementViewportActions.getScreenshotName() + " - Y-axis alignment",
                        new ByteArrayInputStream(element.getScreenshotAs(OutputType.BYTES)));
            }
        } else {
            log.info("Element is already aligned to viewport Y-axis");
        }
    }

    default void alignToViewportXAxis(WebElement element, int offset, ElementViewportActions elementViewportActions) {
        if (offset < 0 || offset > 100) {
            throw new IllegalArgumentException("Offset must be non-negative, and =<100%");
        }

        Rectangle elementRect = element.getRect();
        int targetX = (int) (ThreadActions.getDeviceDimension().getHeight() * ((double) offset / 100));

        if (elementRect.getY() > targetX) {
            log.info("Scrolling up to align element to viewport X-axis");
            getTestHelper()
                    .hardSwipe(elementRect.getX(),
                            ThreadActions.getDeviceDimension().getHeight() / 2,
                            targetX / 2,
                            ThreadActions.getDeviceDimension().getHeight() / 2,
                            elementViewportActions.getSwipeDuration());

            if (elementViewportActions.isTakeScreenshotAfterScroll()) {
                Allure.addAttachment(elementViewportActions.getScreenshotName() + " - X-axis alignment",
                        new ByteArrayInputStream(element.getScreenshotAs(OutputType.BYTES)));
            }
        } else {
            log.info("Element is already aligned to viewport X-axis");
        }
    }


}