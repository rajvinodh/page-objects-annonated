package invalid_non_scroll.level_3.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow5.NestedContainerPageScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.deepContainer.invalidLabel.isDisplayed(), "invalidLabel is displayed");
        try {
            screen.outerContainer.innerContainer.deepContainer.invalidLabel.click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_deep_container_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_deep_container_label]");
    }

    @Test
    public void testInvalidOuterContainerByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.wrongOuterContainer.innerContainer.deepContainer.label.isDisplayed(), "wrong_outer_container is displayed");
        try {
            screen.wrongOuterContainer.innerContainer.deepContainer.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: deep_container] — cannot resolve child: AppiumBy.id: deep_container_label");

            UISoftAssert.getInstance().assertTrue(e.getCause() instanceof ContainerNotFoundException, "ContainerNotFoundException inner cause not found");
            UISoftAssert.getInstance().assertEquals(e.getCause().getMessage().split("\n")[0], "Container not found [AppiumBy.id: inner_container] — cannot resolve child: AppiumBy.id: deep_container");

            UISoftAssert.getInstance().assertTrue(e.getCause().getCause() instanceof ContainerNotFoundException, "ContainerNotFoundException inner cause not found");
            UISoftAssert.getInstance().assertEquals(e.getCause().getCause().getMessage().split("\n")[0], "Container not found [AppiumBy.id: wrong_outer_container] — cannot resolve child: AppiumBy.id: inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: deep_container] — cannot resolve child: AppiumBy.id: deep_container_label]");
    }

    @Test
    public void testInvalidInnerContainerByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.invalidInnerContainer.deepContainer.label.isDisplayed(), "invalid_inner_container is displayed");
        try {
            screen.outerContainer.invalidInnerContainer.deepContainer.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: deep_container] — cannot resolve child: AppiumBy.id: deep_container_label");

            UISoftAssert.getInstance().assertTrue(e.getCause() instanceof ContainerNotFoundException, "ContainerNotFoundException inner cause not found");
            UISoftAssert.getInstance().assertEquals(e.getCause().getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_inner_container] — cannot resolve child: AppiumBy.id: deep_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: deep_container] — cannot resolve child: AppiumBy.id: deep_container_label]");
    }

    @Test
    public void testInvalidDeeperContainerByBothActionAndNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.invalidDeepContainer.label.isDisplayed(), "invalid_inner_container is displayed");
        try {
            screen.outerContainer.innerContainer.invalidDeepContainer.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_deep_container] — cannot resolve child: AppiumBy.id: deep_container_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: invalid_deep_container] — cannot resolve child: AppiumBy.id: deep_container_label]");
    }


}
