package pageobjects.proxy;

import lombok.extern.slf4j.Slf4j;
import config.EnvConfig;
import pageobjects.ChildRegistry;
import pageobjects.ScrollDirection;
import pageobjects.Stale;
import org.openqa.selenium.*;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ContainerProxy extends ElementProxy implements SearchContext, ChildRegistry {

    private final List<Stale> children = new ArrayList<>();

    public ContainerProxy(SearchContext parent, By locator,
                          ScrollDirection scrollDirection,
                          boolean waitSync, boolean alwaysOnScreen) {
        super(parent, locator, scrollDirection, waitSync, alwaysOnScreen);
    }

    protected ContainerProxy() {}

    @Override
    public void addChild(Stale child) {
        if (EnvConfig.getInstance().isStaleLog()) log.debug("[addChild]   {} → {}", child.getClass().getSimpleName(), getClass().getSimpleName());
        children.add(child);
    }

    @Override
    public void markStale() {
        if (EnvConfig.getInstance().isStaleLog()) log.debug("[markStale]  container {} (cascading to {} children)", getClass().getSimpleName(), children.size());
        super.markStale();
        children.forEach(Stale::markStale);
    }

    public ContainerProxy waitForSync() { return this; }

    @Override
    public WebElement findElement(By by) {
        WebElement resolved = resolve();
        if (resolved instanceof NoSuchElementProxy noSuchElementProxy) {
            if(noSuchElementProxy.getCause() != null) {
                throw new ContainerNotFoundException(locator, by, noSuchElementProxy.getCause());
            }
            throw new ContainerNotFoundException(locator, by);
        }
        return resolved.findElement(by);
    }

    @Override
    public List<WebElement> findElements(By by) {
        WebElement resolved = resolve();
        if (resolved instanceof NoSuchElementProxy noSuchElementProxy) {
            if(noSuchElementProxy.getCause() != null) {
                throw new ContainerNotFoundException(locator, by, noSuchElementProxy.getCause());
            }
            throw new ContainerNotFoundException(locator, by);
        }
        return resolved.findElements(by);
    }
}
