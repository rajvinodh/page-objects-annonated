package support.actions.scroll;

import lombok.experimental.SuperBuilder;

import java.time.Duration;

@SuperBuilder
public abstract class ScrollActions {

    protected ScrollActions() {
        // Prevent direct instantiation
    }
    public abstract void setScrollIterationCount(int scrollIterationCount);
    public abstract int getScrollIterationCount();

    public abstract void setTakeScreenshotAfterScroll(boolean takeScreenshotAfterScroll);
    public abstract boolean isTakeScreenshotAfterScroll();

    public abstract void setScreenshotName(String screenshotName);
    public abstract String getScreenshotName();

    public abstract void setStartPercentage(int startPercentage);
    public abstract int getStartPercentage();

    public abstract void setEndPercentage(int endPercentage);
    public abstract int getEndPercentage();

    public abstract void setSwipeDuration(Duration swipeDuration);
    public abstract Duration getSwipeDuration();

    public abstract boolean isVertical();

    public abstract ScrollActions validate();
}
