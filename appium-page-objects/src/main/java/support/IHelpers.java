package support;

import java.util.List;

public interface IHelpers extends ISwipeHelper, IAppStateHelper, IAppContext {

    void keyPadTyping(Character character);

    default void keyPadTyping(String data) {
        for (int i = 0; i < data.length(); i++) {
            keyPadTyping(data.charAt(i));
        }
    }

    void clearAppData(List<String> permissionsToIgnore);
}
