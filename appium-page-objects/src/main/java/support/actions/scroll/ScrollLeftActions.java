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
public class ScrollLeftActions extends ScrollActions {

    private static final ThreadLocal<ScrollLeftActions> instance = ThreadLocal.withInitial(ScrollLeftActions::new);

    public static ScrollLeftActions getInstance() {
        return instance.get();
    }

    @Builder.Default
    private int scrollIterationCount = Constants.IterationData.TENS;

    @Builder.Default
    private boolean takeScreenshotAfterScroll = true;

    @Builder.Default
    private String screenshotName = "Post Scroll left";

    @Builder.Default
    private int startPercentage = 80;

    @Builder.Default
    private int endPercentage = 20;

    @Builder.Default
    private Duration swipeDuration = Duration.ofSeconds(1);

    @Builder.Default
    private boolean vertical = false;

    @Override
    public ScrollActions validate() {
        if (getStartPercentage() < getEndPercentage()) {
            throw new IllegalStateException(String.format("For ScrollLeftActions, startPercentage(%d) must be greater than endPercentage(%d).",
                    getStartPercentage(), getEndPercentage()));
        }
        return this;
    }

    public static void cleanup() {
        instance.remove();
    }
}
