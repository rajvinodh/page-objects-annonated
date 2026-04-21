package schemas.flow1;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;
import pageobjects.proxy.ElementProxy;

@Screen
public class ElementsAndStale extends BaseScreen {

    @Element(android = @Find(resourceId = "elements_title"),
            ios = @Find(resourceId = "elements_title"),
            waitSync = true)
    public ElementProxy title;

    @Element(android = @Find(resourceId = "elements_search_input"),
            ios = @Find(resourceId = "elements_search_input"))
    public ElementProxy searchInput;

    @Element(android = @Find(resourceId = "invalid_elements_search_input"),
            ios = @Find(resourceId = "invalid_elements_search_input"))
    public ElementProxy invalidSearchInput;

    @Element(android = @Find(resourceId = "invalid_elements_search_input"),
            ios = @Find(resourceId = "invalid_elements_search_input"),
            scrollDirection = ScrollDirection.UP)
    public ElementProxy invalidSearchInputWithScroll;

    @Element(android = @Find(resourceId = "elements_search_button"),
            ios = @Find(resourceId = "elements_search_button"))
    public ElementProxy searchButton;

    @Element(android = @Find(resourceId = "elements_result_section"),
            ios = @Find(resourceId = "elements_result_section"),
            alwaysOnScreen = false)
    public ElementProxy resultSection;

    @Element(android = @Find(resourceId = "elements_result_count"),
            ios = @Find(resourceId = "elements_result_count"),
            alwaysOnScreen = false)
    public ElementProxy resultCount;

    @Element(android = @Find(resourceId = "elements_result_1_name"),
            ios = @Find(resourceId = "elements_result_1_name"),
            alwaysOnScreen = false)
    public ElementProxy result1Name;

    @Element(android = @Find(resourceId = "elements_result_1_price"),
            ios = @Find(resourceId = "elements_result_1_price"),
            alwaysOnScreen = false)
    public ElementProxy result1Price;

    @Element(android = @Find(resourceId = "elements_result_2_name"),
            ios = @Find(resourceId = "elements_result_2_name"),
            alwaysOnScreen = false)
    public ElementProxy result2Name;

    @Element(android = @Find(resourceId = "elements_result_2_price"),
            ios = @Find(resourceId = "elements_result_2_price"),
            alwaysOnScreen = false)
    public ElementProxy result2Price;

    @Element(android = @Find(resourceId = "elements_clear_button"),
            ios = @Find(resourceId = "elements_clear_button"),
            alwaysOnScreen = false)
    public ElementProxy clearButton;
}
