package schemas.flow2;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Container;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;

@Screen
public class ContainerDemo extends BaseScreen {

    @Container(android      = @Find(resourceId = "header_container"),
                ios         = @Find(resourceId = "header_container"),
                waitSync    = true)
    public Header header;

    @Container(android        = @Find(resourceId = "login_form_container"),
               ios            = @Find(resourceId = "login_form_container"))
    public LoginForm loginForm;

    @Container(android        = @Find(resourceId = "profile_container"),
               ios            = @Find(resourceId = "profile_container"),
               alwaysOnScreen = false)
    public Profile profile;

    @Container(android = @Find(resourceId = "invalid_login_form_container"),
            ios = @Find(resourceId = "invalid_login_form_container"))
    public LoginForm invalidLoginForm;

    @Container(android = @Find(resourceId = "invalid_login_form_container"),
            ios = @Find(resourceId = "invalid_login_form_container"),
            scrollDirection = ScrollDirection.UP)
    public LoginForm invalidLoginFormWithScroll;
}
