package schemas.flow4;

import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Lazy;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;
import pageobjects.proxy.ElementProxy;
import pageobjects.proxy.LazyProxy;

@Screen
public class NestedLazy extends BaseScreen {

    @Element(android = @Find(resourceId = "nested_screen_title"),
             ios     = @Find(resourceId = "nested_screen_title"))
    public ElementProxy title;

    @Lazy(android    = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"category_item_\\d+\")"),
            ios      = @Find(predicate   = "name BEGINSWITH 'category_item_'"),
            waitSync = true)
    public LazyProxy<Category> categories;
}
