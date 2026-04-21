package pageobjects.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({})
@Retention(RetentionPolicy.SOURCE)
public @interface Find {
    String accessibilityId() default "";
    String resourceId()      default "";  // Android — maps to AppiumBy.id(value)
    String uiAutomator()     default "";  // Android — maps to AppiumBy.androidUIAutomator(value), e.g. "new UiSelector().resourceIdMatches(\"product_card_\\\\d+\")"
    String xpath()           default "";
    String className()       default "";
    String predicate()       default "";  // iOS — NSPredicate string
    String classChain()      default "";  // iOS — XCUIElementQuery chain
}
