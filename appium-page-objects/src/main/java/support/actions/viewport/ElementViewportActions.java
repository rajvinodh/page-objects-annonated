package support.actions.viewport;

import lombok.*;
import lombok.experimental.SuperBuilder;
import support.Constants;
import support.actions.scroll.ScrollActions;

import java.time.Duration;

@EqualsAndHashCode(callSuper = true, exclude = {"startPercentage", "endPercentage"})
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"startPercentage", "endPercentage"})
public class ElementViewportActions extends ScrollActions {
    private static final ThreadLocal<ElementViewportActions> instance = ThreadLocal.withInitial(ElementViewportActions::new);

    public static ElementViewportActions getElementViewportActions() {
        return instance.get();
    }

    @Builder.Default
    private int scrollIterationCount = Constants.IterationData.TENS;

    @Builder.Default
    private boolean takeScreenshotAfterScroll = true;

    @Builder.Default
    private String screenshotName = "Post bringing element into viewport";

    @Builder.Default
    private int startPercentage = -1;

    @Builder.Default
    private int endPercentage = -1;

    @Builder.Default
    private Duration swipeDuration = Duration.ofSeconds(1);

    @Builder.Default
    private boolean vertical = true;

    public ScrollActions validate() {
        if (startPercentage != -1 || endPercentage != -1) {
            throw new IllegalStateException("For ElementViewportActions, startPercentage and endPercentage needs to be -1");
        }
        return this;
    }

    @Override
    public int getStartPercentage() {
        throw new UnsupportedOperationException("startPercentage is not supported in ElementViewportActions.");
    }

    @Override
    public void setStartPercentage(int startPercentage) {
        throw new UnsupportedOperationException("startPercentage is not supported in ElementViewportActions.");
    }

    @Override
    public int getEndPercentage() {
        throw new UnsupportedOperationException("endPercentage is not supported in ElementViewportActions.");
    }

    @Override
    public void setEndPercentage(int endPercentage) {
        throw new UnsupportedOperationException("endPercentage is not supported in ElementViewportActions.");
    }

    public static void cleanup() {
        instance.remove();
    }
}
