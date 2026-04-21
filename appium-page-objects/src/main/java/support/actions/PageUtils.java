package support.actions;

import base.DriverManager;
import base.WaitFactory;
import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import support.actions.scroll.Scroll;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.actions.viewport.ElementViewportHandler;

import java.time.Duration;
import java.util.List;

@Slf4j
public class PageUtils implements Scroll, ElementViewportHandler {
    private static final ThreadLocal<PageUtils> PAGE_UTILS_THREAD_LOCAL = ThreadLocal.withInitial(PageUtils::new);

    public static PageUtils getInstance() {
        return PAGE_UTILS_THREAD_LOCAL.get();
    }

    public void attachPageSourceAttachment(String name) {
        String pageSource = DriverManager.getDriver().getPageSource();
        Allure.addAttachment(name, "text/xml", pageSource, ".xml");
    }

    public void waitAndClick(By by) {
        WaitFactory.getInstance().until(ExpectedConditions.visibilityOfElementLocated(by));
        DriverManager.getDriver().findElement(by).click();
    }

    public void waitUntilElementLoads(By by) {
        WaitFactory.getInstance().until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void coordinateTap(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        DriverManager.getDriver().perform(List.of(tap));
    }

    public Point getElementCenterPoint(Rectangle rect) {
        int centerX = rect.getX() + (rect.getWidth() / 2);
        int centerY = rect.getY() + (rect.getHeight() / 2);
        return new Point(centerX, centerY);
    }

    public static void cleanup() {
        PAGE_UTILS_THREAD_LOCAL.remove();
    }
}
