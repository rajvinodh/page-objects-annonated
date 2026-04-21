package schemas.flow5;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Container;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;

@Component
public class OuterContainer extends ContainerProxy {

    // P → C → C
    @Container(android = @Find(resourceId = "inner_container"),
               ios     = @Find(resourceId = "inner_container"))
    public InnerContainer innerContainer;

    @Container(android = @Find(resourceId = "invalid_inner_container"),
            ios     = @Find(resourceId = "invalid_inner_container"))
    public InnerContainer invalidInnerContainer;

    @Container(android = @Find(resourceId = "invalid_inner_container"),
            ios     = @Find(resourceId = "invalid_inner_container"),
    scrollDirection = ScrollDirection.RIGHT)
    public InnerContainer invalidInnerContainerWithScroll;

}