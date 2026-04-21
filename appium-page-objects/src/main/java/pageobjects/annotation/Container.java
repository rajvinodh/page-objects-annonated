package pageobjects.annotation;

import pageobjects.ScrollDirection;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.SOURCE)
public @interface Container {
    Find android();
    Find ios();
    boolean waitSync()                default false;
    boolean alwaysOnScreen()          default true;
    ScrollDirection scrollDirection() default ScrollDirection.NONE;
}
