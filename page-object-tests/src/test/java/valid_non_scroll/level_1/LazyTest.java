package valid_non_scroll.level_1;

import assertion.UISoftAssert;
import base.BaseTest;
import helpers.NavigationHelper;
import org.testng.annotations.Test;
import schemas.flow6.ContainerLazyPageScreen;
import schemas.flow6.NestedCard;
import schemas.flow6.SectionItem;

public class LazyTest extends BaseTest {

    // P → C → L
    @Test
    public void sectionItemsListVisible() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        UISoftAssert.getInstance().assertTrue(screen.sectionContainer.isDisplayed());
        UISoftAssert.getInstance().assertTrue(screen.sectionContainer.sectionItems.isDisplayed());
    }

    // P → C → L → E
    @Test
    public void sectionItemLabelsByIndex() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(0).label.getText(), "Frontend");
        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(1).label.getText(), "Backend");
        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(2).label.getText(), "DevOps");
    }

    // P → C → L → E  (find by predicate)
    @Test
    public void sectionItemFoundByPredicate() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        SectionItem backend = screen.sectionContainer.sectionItems
                .findItem(item -> item.label.getText().equals("Backend"));

        UISoftAssert.getInstance().assertNotNull(backend);
        UISoftAssert.getInstance().assertEquals(backend.label.getText(), "Backend");
    }

    // P → C → L → C
    @Test
    public void detailsContainerVisiblePerItem() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(0).detailsContainer.isDisplayed());
        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(1).detailsContainer.isDisplayed());
        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(2).detailsContainer.isDisplayed());
    }

    // P → C → L → C → E
    @Test
    public void detailsContainerLabelsByIndex() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(0).detailsContainer.label.getText(),
                "UI Layer");
        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(1).detailsContainer.label.getText(),
                "Server Layer");
        UISoftAssert.getInstance().assertEquals(
                screen.sectionContainer.sectionItems.getItem(2).detailsContainer.label.getText(),
                "Infra Layer");
    }

    // P → C → L → L
    @Test
    public void nestedCardsListVisiblePerItem() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(0).nestedCards.isDisplayed());
        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(1).nestedCards.isDisplayed());
        UISoftAssert.getInstance().assertTrue(
                screen.sectionContainer.sectionItems.getItem(2).nestedCards.isDisplayed());
    }

    // P → C → L → L → E
    @Test
    public void nestedCardLabelsByIndex() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        SectionItem frontend = screen.sectionContainer.sectionItems.getItem(0);
        UISoftAssert.getInstance().assertEquals(frontend.nestedCards.getItem(0).label.getText(), "React");
        UISoftAssert.getInstance().assertEquals(frontend.nestedCards.getItem(1).label.getText(), "Vue");
        UISoftAssert.getInstance().assertEquals(frontend.nestedCards.getItem(2).label.getText(), "Angular");

        SectionItem backend = screen.sectionContainer.sectionItems.getItem(1);
        UISoftAssert.getInstance().assertEquals(backend.nestedCards.getItem(0).label.getText(), "Node");
        UISoftAssert.getInstance().assertEquals(backend.nestedCards.getItem(1).label.getText(), "Spring");
        UISoftAssert.getInstance().assertEquals(backend.nestedCards.getItem(2).label.getText(), "Go");
    }

    // P → C → L → L → E  (find by predicate across nested list)
    @Test
    public void nestedCardFoundByPredicate() {
        ContainerLazyPageScreen screen = NavigationHelper.goToContainerLazy();

        SectionItem devops = screen.sectionContainer.sectionItems.getItem(2);

        NestedCard k8s = devops.nestedCards
                .findItem(card -> card.label.getText().equals("K8s"));

        UISoftAssert.getInstance().assertNotNull(k8s);
        UISoftAssert.getInstance().assertEquals(k8s.label.getText(), "K8s");
    }
}
