package schemas.flow4;

import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.annotation.Lazy;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;
import pageobjects.proxy.LazyProxy;

@Item
public class Category extends BaseItem {

    @Element(android = @Find(resourceId = "category_item_name"),
             ios     = @Find(resourceId = "category_item_name"))
    public ElementProxy name;

    @Lazy(android       = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"carousel_item_\\d+\")"),
            ios         = @Find(predicate   = "name BEGINSWITH 'category_item_'"))
    public LazyProxy<CarouselCard> carousel;
}
