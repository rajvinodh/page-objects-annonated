package schemas.flow6;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Container;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Item;
import pageobjects.annotation.Lazy;
import pageobjects.base.BaseItem;
import pageobjects.proxy.ElementProxy;
import pageobjects.proxy.LazyProxy;

@Item
public class SectionItem extends BaseItem {

    // P → C → L → E
    @Element(android = @Find(resourceId = "section_item_label"),
             ios     = @Find(resourceId = "section_item_label"))
    public ElementProxy label;

    @Element(android = @Find(resourceId = "invalid_section_item_label"),
             ios     = @Find(resourceId = "invalid_section_item_label"))
    public ElementProxy invalidLabel;

    @Element(android        = @Find(resourceId = "invalid_section_item_label"),
             ios            = @Find(resourceId = "invalid_section_item_label"),
             scrollDirection = ScrollDirection.UP)
    public ElementProxy invalidLabelWithScroll;

    // P → C → L → C
    @Container(android = @Find(resourceId = "item_details_container"),
               ios     = @Find(resourceId = "item_details_container"))
    public ItemDetailsContainer detailsContainer;

    @Container(android = @Find(resourceId = "invalid_item_details_container"),
               ios     = @Find(resourceId = "invalid_item_details_container"))
    public ItemDetailsContainer invalidDetailsContainer;

    @Container(android        = @Find(resourceId = "invalid_item_details_container"),
               ios            = @Find(resourceId = "invalid_item_details_container"),
               scrollDirection = ScrollDirection.UP)
    public ItemDetailsContainer invalidDetailsContainerWithScroll;

    // P → C → L → L
    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"nested_card_\\d+\")"),
          ios     = @Find(predicate   = "name BEGINSWITH 'nested_card_'"))
    public LazyProxy<NestedCard> nestedCards;

    @Lazy(android = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_nested_card_\\d+\")"),
          ios     = @Find(predicate   = "name BEGINSWITH 'invalid_nested_card_'"))
    public LazyProxy<NestedCard> invalidNestedCards;

    @Lazy(android         = @Find(uiAutomator = "new UiSelector().resourceIdMatches(\"invalid_nested_card_\\d+\")"),
          ios             = @Find(predicate   = "name BEGINSWITH 'invalid_nested_card_'"),
          scrollDirection = ScrollDirection.UP)
    public LazyProxy<NestedCard> invalidNestedCardsWithScroll;
}
