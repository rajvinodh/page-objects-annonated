package valid_non_scroll.level_1;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow5.DeepItem;
import schemas.flow5.NestedContainerPageScreen;

public class ContainerTest extends BaseTest {

    // P → C → C
    @Test
    public void innerContainerVisible() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertTrue(screen.outerContainer.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.outerContainer.innerContainer.isDisplayed());
    }

    // P → C → C → E
    @Test
    public void innerContainerLabelText() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertEquals(
                screen.outerContainer.innerContainer.label.getText(),
                "Inner Container");
    }

    // P → C → C → C
    @Test
    public void deepContainerVisible() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertTrue(
                screen.outerContainer.innerContainer.deepContainer.isDisplayed());
    }

    // P → C → C → C → E
    @Test
    public void deepContainerLabelText() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertEquals(
                screen.outerContainer.innerContainer.deepContainer.label.getText(),
                "Deep Container");
    }

    // P → C → C → L
    @Test
    public void deepItemsListVisible() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        UISoftAssert.getInstance().assertTrue(
                screen.outerContainer.innerContainer.deepItems.isDisplayed());
    }

    // P → C → C → L → E
    @Test
    public void deepItemsLabelsByIndex() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        DeepItem first  = screen.outerContainer.innerContainer.deepItems.getItem(0);
        DeepItem second = screen.outerContainer.innerContainer.deepItems.getItem(1);
        DeepItem third  = screen.outerContainer.innerContainer.deepItems.getItem(2);

        UISoftAssert.getInstance().assertEquals(first.label.getText(),  "Alpha");
        UISoftAssert.getInstance().assertEquals(second.label.getText(), "Beta");
        UISoftAssert.getInstance().assertEquals(third.label.getText(),  "Gamma");
    }

    // P → C → C → L → E  (find by predicate)
    @Test
    public void deepItemFoundByPredicate() {
        NestedContainerPageScreen screen = NavigationHelper.goToNestedContainers();

        DeepItem beta = screen.outerContainer.innerContainer.deepItems
                .findItem(item -> item.label.getText().equals("Beta"));

        UISoftAssert.getInstance().assertNotNull(beta);
        UISoftAssert.getInstance().assertEquals(beta.label.getText(), "Beta");
    }
}
