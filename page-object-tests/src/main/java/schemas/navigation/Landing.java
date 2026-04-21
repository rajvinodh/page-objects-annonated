package schemas.navigation;

import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;
import pageobjects.proxy.ElementProxy;

@Screen
public class Landing extends BaseScreen {

    @Element(android    = @Find(resourceId = "plugin_card_page_object_demo"),
            ios         = @Find(resourceId = "plugin_card_page_object_demo"),
            waitSync    = true)
    public ElementProxy pageObjectDemoCard;

}
