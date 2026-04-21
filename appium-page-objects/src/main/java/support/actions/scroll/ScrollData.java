package support.actions.scroll;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.openqa.selenium.WebElement;

@AllArgsConstructor
@Getter
public class ScrollData {
    boolean scrolled;
    WebElement element;
}
