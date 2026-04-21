package pageobjects.proxy;

import org.openqa.selenium.By;

public class ItemElementNotFoundException extends RuntimeException {

    public ItemElementNotFoundException(By childLocator, By listLocator, int itemIndex) {
        super("Element not found: " + childLocator
                + " (in list [" + listLocator + "] at index " + itemIndex + ")");
    }
}