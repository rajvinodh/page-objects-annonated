package schemas.flow5;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;

@Component
public class DeepContainer extends ContainerProxy {

    // P → C → C → C → E
    @Element(android = @Find(resourceId = "deep_container_label"),
             ios     = @Find(resourceId = "deep_container_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_deep_container_label"),
            ios     = @Find(resourceId = "invalid_deep_container_label"))
    public ElementProxy invalidLabel;

    @Element(android = @Find(resourceId = "invalid_deep_container_label"),
            ios     = @Find(resourceId = "invalid_deep_container_label"),
    scrollDirection = ScrollDirection.DOWN)
    public ElementProxy invalidLabelWithScroll;


}