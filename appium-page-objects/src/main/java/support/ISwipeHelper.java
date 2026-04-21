package support;

import base.DriverManager;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Collections;

public interface ISwipeHelper {
    Logger log = LoggerFactory.getLogger(ISwipeHelper.class);

    default void hardSwipe(int startX, int startY, int endX, int endY, Duration moveDuration, Duration initialWait) {
        log.info("Performing swipe {startX: {}, startY: {}, endX: {}, endY: {}}", startX, startY, endX, endY);

        /* Creating PointerInput (Actions that we want to do)
        and Sequence (Execution controller for created actions) */
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 1);

        /* Move to start position */
        sequence.addAction(finger.createPointerMove(Duration.ofSeconds(0), PointerInput.Origin.viewport(),
                startX, startY));

        /* Pointer down on the start position */
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.MIDDLE.asArg()));

        /* Time to wait after reaching start positions (need to debug this in detail) */
        sequence.addAction(new Pause(finger, initialWait));

        /* Draw along to end position */
        sequence.addAction(finger.createPointerMove(moveDuration, PointerInput.Origin.viewport(),
                endX, endY));

        /* Pointer up on the end position */
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.MIDDLE.asArg()));

        /* perform that seq */
        DriverManager.getDriver().perform(Collections.singletonList(sequence));
    }

    default void hardSwipe(int startX, int startY, int endX, int endY) {
        hardSwipe(startX, startY, endX, endY, Duration.ofSeconds(5l), Duration.ofSeconds(2l));
    }

    default void hardSwipe(int startX, int startY, int endX, int endY, Duration moveDuration) {
        hardSwipe(startX, startY, endX, endY, moveDuration, Duration.ofSeconds(2l));
    }

}
