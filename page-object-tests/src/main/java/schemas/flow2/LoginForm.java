package schemas.flow2;

import pageobjects.ScrollDirection;
import pageobjects.annotation.Component;
import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.proxy.ContainerProxy;
import pageobjects.proxy.ElementProxy;

@Component
public class LoginForm extends ContainerProxy {

    @Element(android = @Find(resourceId = "login_form_username"),
             ios     = @Find(resourceId = "login_form_username"))
    public ElementProxy username;

    @Element(android = @Find(resourceId = "login_form_password"),
             ios     = @Find(resourceId = "login_form_password"))
    public ElementProxy password;

    @Element(android = @Find(resourceId = "login_form_submit"),
             ios     = @Find(resourceId = "login_form_submit"))
    public ElementProxy submitButton;

    @Element(android        = @Find(resourceId = "login_form_error"),
             ios            = @Find(resourceId = "login_form_error"),
             alwaysOnScreen = false)
    public ElementProxy errorMessage;

    @Element(android        = @Find(resourceId = "login_form_error"),
            ios            = @Find(resourceId = "login_form_error"),
            scrollDirection = ScrollDirection.UP)
    public ElementProxy invalidErrorMessage;
}
