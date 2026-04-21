package schemas.flow6;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;

@Item
public class NestedCard extends BaseItem {

    // P → C → L → L → E
    @Element(android = @Find(resourceId = "nested_card_label"),
             ios     = @Find(resourceId = "nested_card_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_nested_card_label"),
             ios     = @Find(resourceId = "invalid_nested_card_label"))
    public ElementProxy invalidLabel;

    @Element(android        = @Find(resourceId = "invalid_nested_card_label"),
             ios            = @Find(resourceId = "invalid_nested_card_label"),
             scrollDirection = ScrollDirection.RIGHT)
    public ElementProxy invalidLabelWithScroll;
}
