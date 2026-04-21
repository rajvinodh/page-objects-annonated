package invalid_non_scroll.level_2.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow5.NestedContainerPageScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.invalidLabel.isDisplayed(), "invalidLabel is displayed");
        try {
            screen.outerContainer.innerContainer.invalidLabel.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_inner_container_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_inner_container_label]");
    }

    @Test
    public void testInvalidOuterContainerByBothActionAndNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.wrongOuterContainer.innerContainer.label.isDisplayed(), "wrong_outer_container is displayed");
        try {
            screen.wrongOuterContainer.innerContainer.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: inner_container] — cannot resolve child: AppiumBy.id: inner_container_label");

            UISoftAssert.getInstance().assertTrue(e.getCause() instanceof ContainerNotFoundException, "ContainerNotFoundException inner cause not found");
            UISoftAssert.getInstance().assertEquals(e.getCause().getMessage().split("\n")[0], "Container not found [AppiumBy.id: wrong_outer_container] — cannot resolve child: AppiumBy.id: inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: inner_container] — cannot resolve child: AppiumBy.id: inner_container_label]");
    }

    @Test
    public void testInvalidInnerContainerByBothActionAndNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.invalidInnerContainer.label.isDisplayed(), "invalid_inner_container is displayed");
        try {
            screen.outerContainer.invalidInnerContainer.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_inner_container] — cannot resolve child: AppiumBy.id: inner_container_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: inner_container] — cannot resolve child: AppiumBy.id: inner_container_label]");
    }

}
