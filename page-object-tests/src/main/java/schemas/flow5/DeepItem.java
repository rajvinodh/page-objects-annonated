package schemas.flow5;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;

@Item
public class DeepItem extends BaseItem {

    // P → C → C → L → E
    @Element(android = @Find(resourceId = "deep_item_label"),
            ios = @Find(resourceId = "deep_item_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_deep_item_label"),
            ios = @Find(resourceId = "invalid_deep_item_label"))
    public ElementProxy invalidLabel;

    @Element(android = @Find(resourceId = "invalid_deep_item_label"),
            ios = @Find(resourceId = "invalid_deep_item_label"),
            scrollDirection = ScrollDirection.RIGHT)
    public ElementProxy invalidLabelWithScroll;
}