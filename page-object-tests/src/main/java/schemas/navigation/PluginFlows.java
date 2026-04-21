package schemas.navigation;

import pageobjects.annotation.Element;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;
import pageobjects.proxy.ElementProxy;

@Screen
public class PluginFlows extends BaseScreen {

    @Element(android    = @Find(resourceId = "flow_card_elements_and_stale"),
            ios         = @Find(resourceId = "flow_card_elements_and_stale"),
            waitSync    = true)
    public ElementProxy elementsAndStaleCard;

    @Element(android = @Find(resourceId = "flow_card_container_components"),
             ios     = @Find(resourceId = "flow_card_container_components"))
    public ElementProxy containerComponentsCard;

    @Element(android = @Find(resourceId = "flow_card_product_list"),
             ios     = @Find(resourceId = "flow_card_product_list"))
    public ElementProxy productListCard;

    @Element(android = @Find(resourceId = "flow_card_nested_lazy"),
             ios     = @Find(resourceId = "flow_card_nested_lazy"))
    public ElementProxy nestedLazyCard;

    @Element(android = @Find(resourceId = "flow_card_nested_containers"),
             ios     = @Find(resourceId = "flow_card_nested_containers"))
    public ElementProxy nestedContainersCard;

    @Element(android = @Find(resourceId = "flow_card_container_lazy"),
             ios     = @Find(resourceId = "flow_card_container_lazy"))
    public ElementProxy containerLazyCard;
}
