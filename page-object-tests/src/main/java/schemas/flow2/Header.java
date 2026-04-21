package schemas.flow2;

import pageobjects.annotation.Component;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;

@Component
public class Header extends ContainerProxy {

    @Element(android = @Find(resourceId = "header_title"),
             ios     = @Find(resourceId = "header_title"))
    public ElementProxy title;

    @Element(android = @Find(resourceId = "header_subtitle"),
             ios     = @Find(resourceId = "header_subtitle"))
    public ElementProxy subtitle;
}
