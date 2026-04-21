package schemas.flow5;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Container;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Lazy;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;
import pageobjects.proxy.LazyProxy;

@Component
public class InnerContainer extends ContainerProxy {

    // P → C → C → E
    @Element(android = @Find(resourceId = "inner_container_label"),
            ios = @Find(resourceId = "inner_container_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_inner_container_label"),
            ios = @Find(resourceId = "invalid_inner_container_label"))
    public ElementProxy invalidLabel;

    @Element(android = @Find(resourceId = "invalid_inner_container_label"),
            ios = @Find(resourceId = "invalid_inner_container_label"),
            scrollDirection = ScrollDirection.LEFT)
    public ElementProxy invalidLabelWithScroll;

    // P → C → C → C
    @Container(android = @Find(resourceId = "deep_container"),
            ios = @Find(resourceId = "deep_container"))
    public DeepContainer deepContainer;

    @Container(android = @Find(resourceId = "invalid_deep_container"),
            ios = @Find(resourceId = "invalid_deep_container"))
    public DeepContainer invalidDeepContainer;

    @Container(android = @Find(resourceId = "invalid_deep_container"),
            ios = @Find(resourceId = "invalid_deep_container"),
            scrollDirection = ScrollDirection.LEFT)
    public DeepContainer invalidDeepContainerWithScroll;

    // P → C → C → L
    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"deep_item_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'deep_item_'"))
    public LazyProxy<DeepItem> deepItems;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_deep_item_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'deep_item_'"))
    public LazyProxy<DeepItem> invalidDeepItems;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_deep_item_\\d+\")"),
            ios = @Find(predicate = "name BEGINSWITH 'deep_item_'"),
            scrollDirection = ScrollDirection.LEFT)
    public LazyProxy<DeepItem> invalidDeepItemsWithScroll;
}