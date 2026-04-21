package support.android;

import base.DriverManager;
import config.EnvConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import lombok.extern.slf4j.Slf4j;
import support.IHelpers;
import support.ISwipeHelper;

import java.util.List;
import java.util.Map;

import static java.util.Map.entry;

@Slf4j
public class AndroidHelpers implements IHelpers {
    public static final Map<Character, AndroidKey> keys = Map.ofEntries(
            entry('0', AndroidKey.DIGIT_0),
            entry('1', AndroidKey.DIGIT_1),
            entry('2', AndroidKey.DIGIT_2),
            entry('3', AndroidKey.DIGIT_3),
            entry('4', AndroidKey.DIGIT_4),
            entry('5', AndroidKey.DIGIT_5),
            entry('6', AndroidKey.DIGIT_6),
            entry('7', AndroidKey.DIGIT_7),
            entry('8', AndroidKey.DIGIT_8),
            entry('9', AndroidKey.DIGIT_9),
            entry('a', AndroidKey.A),
            entry('b', AndroidKey.B),
            entry('c', AndroidKey.C),
            entry('d', AndroidKey.D),
            entry('e', AndroidKey.E),
            entry('f', AndroidKey.F),
            entry('g', AndroidKey.G),
            entry('h', AndroidKey.H),
            entry('i', AndroidKey.I),
            entry('j', AndroidKey.J),
            entry('k', AndroidKey.K),
            entry('l', AndroidKey.L),
            entry('m', AndroidKey.M),
            entry('n', AndroidKey.N),
            entry('o', AndroidKey.O),
            entry('p', AndroidKey.P),
            entry('q', AndroidKey.Q),
            entry('r', AndroidKey.R),
            entry('s', AndroidKey.S),
            entry('t', AndroidKey.T),
            entry('u', AndroidKey.U),
            entry('v', AndroidKey.V),
            entry('w', AndroidKey.W),
            entry('x', AndroidKey.X),
            entry('y', AndroidKey.Y),
            entry('z', AndroidKey.Z),
            entry(' ', AndroidKey.SPACE));

    @Override
    public void keyPadTyping(Character character) {
        if (Character.isUpperCase(character)) {
            ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent().withKey(AndroidKey.CAPS_LOCK));
            ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent().withKey(keys.get(character)));
            ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent().withKey(AndroidKey.CAPS_LOCK));
        } else {
            ((AndroidDriver) DriverManager.getDriver()).pressKey(new KeyEvent().withKey(keys.get(character)));
        }
    }

    @Override
    public void clearAppData(List<String> permissionsToIgnore) {
        new AndroidAppData().clear(EnvConfig.getInstance().getAppIdentifier());

        AndroidPermissions permissions = new AndroidPermissions();
        List<String> appPermissions = permissions.getAppPermission();

        permissions.grantPermissions(appPermissions, permissionsToIgnore);
    }
}
