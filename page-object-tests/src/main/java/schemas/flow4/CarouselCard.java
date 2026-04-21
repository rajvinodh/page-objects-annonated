package schemas.flow4;

import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;

@Item
public class CarouselCard extends BaseItem {

    @Element(android = @Find(resourceId = "carousel_item_label"),
             ios     = @Find(resourceId = "carousel_item_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "carousel_item_price"),
             ios     = @Find(resourceId = "carousel_item_price"))
    public ElementProxy price;
}
