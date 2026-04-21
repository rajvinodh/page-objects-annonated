package schemas.flow6;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Find;
import pageobjects.annotation.Lazy;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.LazyProxy;

@Component
public class SectionContainer extends ContainerProxy {

    // P → C → L
    @Lazy(android  = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"section_item_\\d+\")"),
          ios      = @Find(predicate   = "name BEGINSWITH 'section_item_'"),
          waitSync = true)
    public LazyProxy<SectionItem> sectionItems;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_section_item_\\d+\")"),
          ios     = @Find(predicate   = "name BEGINSWITH 'invalid_section_item_'"))
    public LazyProxy<SectionItem> invalidSectionItems;

    @Lazy(android         = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_section_item_\\d+\")"),
          ios             = @Find(predicate   = "name BEGINSWITH 'invalid_section_item_'"),
          scrollDirection = ScrollDirection.DOWN)
    public LazyProxy<SectionItem> invalidSectionItemsWithScroll;
}
