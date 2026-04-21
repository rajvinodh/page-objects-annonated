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
public class ScrollDownActions extends ScrollActions {

    private static final ThreadLocal<ScrollDownActions> instance = ThreadLocal.withInitial(ScrollDownActions::new);

    public static ScrollDownActions getInstance() {
        return instance.get();
    }

    @Builder.Default
    private int scrollIterationCount = Constants.IterationData.TENS;

    @Builder.Default
    private boolean takeScreenshotAfterScroll = true;

    @Builder.Default
    private String screenshotName = "Post Scroll down";

    @Builder.Default
    private int startPercentage = 20;

    @Builder.Default
    private int endPercentage = 70;

    @Builder.Default
    private Duration swipeDuration = Duration.ofSeconds(1);

    @Builder.Default
    private boolean vertical = true;

    @Override
    public ScrollActions validate() {
        if (getStartPercentage() > getEndPercentage()) {
            throw new IllegalStateException(String.format("For ScrollDownActions, startPercentage(%d) must be less than endPercentage(%d).",
                    getStartPercentage(), getEndPercentage()));
        }
        return this;
    }

    public static void cleanup() {
        instance.remove();
    }
}
