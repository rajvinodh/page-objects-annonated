package schemas.flow5;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Container;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;

@Screen
public class NestedContainerPage extends BaseScreen {

    // P → C
    @Container(android   = @Find(resourceId = "outer_container"),
               ios       = @Find(resourceId = "outer_container"),
               waitSync  = true)
    public OuterContainer outerContainer;

    @Container(android   = @Find(resourceId = "wrong_outer_container"),
            ios       = @Find(resourceId = "wrong_outer_container"),
            waitSync  = true)
    public OuterContainer wrongOuterContainer;

    @Container(android   = @Find(resourceId = "wrong_outer_container"),
            ios       = @Find(resourceId = "wrong_outer_container"),
            scrollDirection = ScrollDirection.DOWN)
    public OuterContainer wrongOuterContainerWithScroll;
}