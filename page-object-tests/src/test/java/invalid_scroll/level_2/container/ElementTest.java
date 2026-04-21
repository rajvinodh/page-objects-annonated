package invalid_scroll.level_2.container;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.openqa.selenium.NoSuchElementException;
import org.testng.annotations.Test;
import pageobjects.proxy.ContainerNotFoundException;
import schemas.flow5.NestedContainerPageScreen;

public class ElementTest extends BaseTest {

    @Test
    public void testByNonAction() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertFalse(screen.outerContainer.innerContainer.invalidLabelWithScroll.isDisplayed(), "invalidLabelWithScroll is displayed");
    }

    @Test
    public void testByAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();
        try {
            screen.outerContainer.innerContainer.invalidLabelWithScroll .click();
        } catch (NoSuchElementException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Element not found: AppiumBy.id: invalid_inner_container_label");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw NoSuchElementException[Element not found: AppiumBy.id: invalid_inner_container_label]");
    }

    @Test
    public void testInvalidOuterContainerByBothActionAndNonAction(){
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        try {
            screen.wrongOuterContainer.invalidInnerContainerWithScroll.label.click();
        } catch (ContainerNotFoundException e) {
            UISoftAssert.getInstance().assertEquals(e.getMessage().split("\n")[0], "Container not found [AppiumBy.id: invalid_inner_container] — cannot resolve child: AppiumBy.id: inner_container_label");

            UISoftAssert.getInstance().assertTrue(e.getCause() instanceof ContainerNotFoundException, "ContainerNotFoundException inner cause not found");
            UISoftAssert.getInstance().assertEquals(e.getCause().getMessage().split("\n")[0], "Container not found [AppiumBy.id: wrong_outer_container] — cannot resolve child: AppiumBy.id: invalid_inner_container");
            return;
        }
        UISoftAssert.getInstance().fail("Should throw ContainerNotFoundException[Container not found [AppiumBy.id: invalid_inner_container] — cannot resolve child: AppiumBy.id: inner_container_label]");
    }
}
