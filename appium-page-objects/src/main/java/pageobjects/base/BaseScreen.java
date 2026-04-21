package pageobjects.base;

import base.DriverManager;
import lombok.extern.slf4j.Slf4j;
import config.EnvConfig;
import pageobjects.ChildRegistry;
import pageobjects.Stale;
import pageobjects.context.ScreenContext;
import org.openqa.selenium.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public abstract class BaseScreen implements SearchContext, ChildRegistry {

    private final List<Stale> children = new ArrayList<>();

    protected BaseScreen() {
        ScreenContext.register(this::invalidateAll);
    }

    @Override
    public void addChild(Stale child) {
        if (EnvConfig.getInstance().isStaleLog()) log.debug("[addChild]   {} registered with {}", child.getClass().getSimpleName(), getClass().getSimpleName());
        children.add(child);
    }

    public void invalidateAll() {
        if (EnvConfig.getInstance().isStaleLog()) log.debug("[invalidateAll] {} — marking {} children stale", getClass().getSimpleName(), children.size());
        children.forEach(Stale::markStale);
    }

    public BaseScreen waitForSync() { return this; }

    @Override
    public WebElement findElement(By by) {
        return DriverManager.getDriver().findElement(by);
    }

    @Override
    public List<WebElement> findElements(By by) {
        return DriverManager.getDriver().findElements(by);
    }
}
