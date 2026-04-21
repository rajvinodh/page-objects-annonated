package schemas.flow3;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;

@Item
public class ProductCard extends BaseItem {

    @Element(android = @Find(resourceId = "product_card_name"),
            ios = @Find(resourceId = "product_card_name"))
    public ElementProxy name;

    @Element(android = @Find(resourceId = "invalid_product_card_name"),
            ios = @Find(resourceId = "invalid_product_card_name"))
    public ElementProxy invalidName;

    @Element(android = @Find(resourceId = "invalid_product_card_name"),
            ios = @Find(resourceId = "invalid_product_card_name"),
            scrollDirection = ScrollDirection.UP)
    public ElementProxy invalidNameWithScroll;

    @Element(android = @Find(resourceId = "product_card_price"),
            ios = @Find(resourceId = "product_card_price"))
    public ElementProxy price;

    @Element(android = @Find(resourceId = "product_card_add_button"),
            ios = @Find(resourceId = "product_card_add_button"))
    public ElementProxy addButton;

    @Element(android = @Find(resourceId = "product_card_badge"),
            ios = @Find(resourceId = "product_card_badge"),
            alwaysOnScreen = false)
    public ElementProxy badge;
}
