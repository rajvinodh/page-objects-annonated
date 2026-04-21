package helpers;

import schemas.flow1.ElementsAndStaleScreen;
import schemas.flow2.ContainerDemoScreen;
import schemas.flow3.ProductListScreen;
import schemas.flow4.NestedLazyScreen;
import schemas.flow5.NestedContainerPageScreen;
import schemas.flow6.ContainerLazyPageScreen;
import schemas.navigation.LandingScreen;
import schemas.navigation.PluginFlowsScreen;

public final class NavigationHelper {

    private NavigationHelper() {}

    public static ElementsAndStaleScreen goToElementsAndStale() {
        openPluginFlows().elementsAndStaleCard.click();
        return new ElementsAndStaleScreen().waitForSync();
    }

    public static ContainerDemoScreen goToContainerComponents() {
        openPluginFlows().containerComponentsCard.click();
        return new ContainerDemoScreen().waitForSync();
    }

    public static ProductListScreen goToProductList() {
        openPluginFlows().productListCard.click();
        return new ProductListScreen().waitForSync();
    }

    public static NestedLazyScreen goToNestedLazy() {
        openPluginFlows().nestedLazyCard.click();
        return new NestedLazyScreen().waitForSync();
    }

    public static NestedContainerPageScreen goToNestedContainers() {
        openPluginFlows().nestedContainersCard.click();
        return new NestedContainerPageScreen().waitForSync();
    }

    public static ContainerLazyPageScreen goToContainerLazy() {
        openPluginFlows().containerLazyCard.click();
        return new ContainerLazyPageScreen().waitForSync();
    }

    private static PluginFlowsScreen openPluginFlows() {
        LandingScreen landing = new LandingScreen().waitForSync();
        landing.pageObjectDemoCard.click();
        return new PluginFlowsScreen().waitForSync();
    }
}
