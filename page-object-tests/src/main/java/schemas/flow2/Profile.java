package schemas.flow2;

import pageobjects.annotation.Component;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;

@Component
public class Profile extends ContainerProxy {

    @Element(android = @Find(resourceId = "profile_name"),
            ios = @Find(resourceId = "profile_name"))
    public ElementProxy name;

    @Element(android = @Find(resourceId = "profile_email"),
            ios = @Find(resourceId = "profile_email"))
    public ElementProxy email;

    @Element(android = @Find(resourceId = "profile_logout_button"),
            ios = @Find(resourceId = "profile_logout_button"),
            waitSync = true)
    public ElementProxy logoutButton;
}
