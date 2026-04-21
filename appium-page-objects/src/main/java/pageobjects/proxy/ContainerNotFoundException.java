package pageobjects.proxy;

import org.openqa.selenium.By;

public class ContainerNotFoundException extends RuntimeException {

    ContainerNotFoundException(By containerLocator, By childLocator) {
        super("Container not found [" + containerLocator + "] — cannot resolve child: " + childLocator);
    }

    ContainerNotFoundException(By containerLocator, By childLocator, Throwable throwable) {
        super("Container not found [" + containerLocator + "] — cannot resolve child: " + childLocator, throwable);
    }
}
