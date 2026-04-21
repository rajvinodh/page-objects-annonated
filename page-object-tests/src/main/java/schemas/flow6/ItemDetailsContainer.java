package schemas.flow6;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;

@Component
public class ItemDetailsContainer extends ContainerProxy {

    // P → C → L → C → E
    @Element(android = @Find(resourceId = "item_details_label"),
             ios     = @Find(resourceId = "item_details_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_item_details_label"),
             ios     = @Find(resourceId = "invalid_item_details_label"))
    public ElementProxy invalidLabel;

    @Element(android        = @Find(resourceId = "invalid_item_details_label"),
             ios            = @Find(resourceId = "invalid_item_details_label"),
             scrollDirection = ScrollDirection.DOWN)
    public ElementProxy invalidLabelWithScroll;
}
