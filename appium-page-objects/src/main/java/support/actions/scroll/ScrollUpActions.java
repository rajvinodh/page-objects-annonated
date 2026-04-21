package support.actions.scroll;

import lombok.*;
import lombok.experimental.SuperBuilder;
import support.Constants;

import java.time.Duration;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class ScrollUpActions extends ScrollActions {

    private static final ThreadLocal<ScrollUpActions> instance = ThreadLocal.withInitial(ScrollUpActions::new);

    public static ScrollUpActions getInstance() {
        return instance.get();
    }

    @Builder.Default
    private int scrollIterationCount = Constants.IterationData.TENS;

    @Builder.Default
    private boolean takeScreenshotAfterScroll = true;

    @Builder.Default
    private String screenshotName = "Post Scroll up";

    @Builder.Default
    private int startPercentage = 70;

    @Builder.Default
    private int endPercentage = 20;

    @Builder.Default
    private Duration swipeDuration = Duration.ofSeconds(1);

    @Builder.Default
    private boolean vertical = true;

    public ScrollActions validate() {
        if (getStartPercentage() < getEndPercentage()) {
            throw new IllegalStateException(String.format("For ScrollUpActions, startPercentage(%d) must be greater than endPercentage(%d).",
                    getStartPercentage(), getEndPercentage()));
        }
        return this;
    }

    public static void cleanup() {
        instance.remove();
    }
}
