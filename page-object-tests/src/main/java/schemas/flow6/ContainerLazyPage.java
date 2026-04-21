package schemas.flow6;

import pageobjects.annotation.Container;
import pageobjects.annotation.Find;
import pageobjects.annotation.Screen;
import pageobjects.base.BaseScreen;

@Screen
public class ContainerLazyPage extends BaseScreen {

    // P → C
    @Container(android  = @Find(resourceId = "section_container"),
               ios      = @Find(resourceId = "section_container"),
               waitSync = true)
    public SectionContainer sectionContainer;
}
