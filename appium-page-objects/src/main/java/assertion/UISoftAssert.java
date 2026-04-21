package assertion;

import base.DriverManager;
import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;
import pageobjects.proxy.NoSuchElementProxy;

import java.io.ByteArrayInputStream;

@Slf4j
public class UISoftAssert extends SoftAssert {
    private static ThreadLocal<UISoftAssert> instance = ThreadLocal.withInitial(UISoftAssert::new);

    public static UISoftAssert getInstance() {
        return instance.get();
    }

    public static void setNewInstance() {
        instance.set(new UISoftAssert());
    }

    @Override
    public synchronized void onAssertSuccess(IAssert<?> assertCommand) {
        if (assertCommand.getMessage() == null) {
            String assertLog =
                    String.format("Actual Result : [%s] and Expected Result : [%s]",
                            assertCommand.getActual() == null ? "null" : assertCommand.getActual().toString(),
                            assertCommand.getExpected() == null ? "null" : assertCommand.getExpected().toString());
            log.info("Assertion [PASSED] : {}", assertLog);
        } else {
            String assertLog =
                    String.format("Actual Result : [%s] and Expected Result : [%s]",
                            assertCommand.getActual() == null ? "null" : assertCommand.getActual().toString(),
                            assertCommand.getExpected() == null ? "null" : assertCommand.getExpected().toString());
            log.info("Assertion [PASSED] : {}. Message : {}", assertLog, assertCommand.getMessage());
        }
    }

    @Override
    public synchronized void onAssertFailure(IAssert<?> assertCommand, AssertionError ex) {
        if (assertCommand.getMessage() == null) {
            Allure.addAttachment("Assertion failure",
                    new ByteArrayInputStream(DriverManager.getDriver().getScreenshotAs(OutputType.BYTES)));
            String assertLog =
                    String.format(
                            "Expected [%s] but found [%s]",
                            assertCommand.getExpected() == null ? "null" : assertCommand.getExpected().toString(),
                            assertCommand.getActual() == null ? "null" : assertCommand.getActual().toString());
            log.error("Assertion [FAILED] : {}", assertLog);
        } else {
            Allure.addAttachment(assertCommand.getMessage(),
                    new ByteArrayInputStream(DriverManager.getDriver().getScreenshotAs(OutputType.BYTES)));
            String assertLog =
                    String.format(
                            "Expected [%s] but found [%s]",
                            assertCommand.getExpected() == null ? "null" : assertCommand.getExpected().toString(),
                            assertCommand.getActual() == null ? "null" : assertCommand.getActual().toString());
            log.error("Assertion [FAILED] : {}. Message : {}", assertLog, assertCommand.getMessage());
        }
    }

    private boolean isNoSuchElement(WebElement webElement, String message) {
        if (webElement instanceof NoSuchElementProxy noSuchElementProxy) {
            fail(String.format("{Locator: {%s}} element itself not found. [Actual Assert message: %s]",
                    noSuchElementProxy.getLocator().toString(), message));
            return true;
        }
        return false;
    }

    public void assertElementIsDisplayed(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertTrue(webElement.isDisplayed(), message);
    }

    public void assertElementIsNotDisplayed(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertFalse(webElement.isDisplayed(), message);
    }

    public void assertElementIsSelected(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertTrue(webElement.isSelected(), message);
    }

    public void assertElementIsNotSelected(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertFalse(webElement.isSelected(), message);
    }

    public void assertElementIsEnabled(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertTrue(webElement.isEnabled(), message);
    }

    public void assertElementIsNotEnabled(WebElement webElement, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertFalse(webElement.isEnabled(), message);
    }

    public void assertElementTagName(WebElement webElement, String expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getTagName(), expected, message);
    }

    public void assertElementAttributeValue(WebElement webElement, String name, String expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getAttribute(name), expected, message);
    }

    public void assertElementText(WebElement webElement, String expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getText(), expected, message);
    }

    public void assertElementCssValue(WebElement webElement, String name, String expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getCssValue(name), expected, message);
    }

    public void assertElementXPoint(WebElement webElement, int expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getLocation().getX(), expected, message);
    }

    public void assertElementYPoint(WebElement webElement, int expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getLocation().getY(), expected, message);
    }

    public void assertElementHeight(WebElement webElement, int expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getSize().getHeight(), expected, message);
    }

    public void assertElementWidth(WebElement webElement, int expected, String message) {
        if (isNoSuchElement(webElement, message)) {
            return;
        }

        assertEquals(webElement.getSize().getWidth(), expected, message);
    }
}
