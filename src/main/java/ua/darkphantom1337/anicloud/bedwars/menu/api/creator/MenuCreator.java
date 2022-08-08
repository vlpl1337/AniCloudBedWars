package ua.darkphantom1337.anicloud.bedwars.menu.api.creator;

import net.lollipopmc.creativemode.interfaces.menu.annotation.reflect.IAnnotatedMethodListener;
import net.lollipopmc.creativemode.interfaces.menu.container.IMenuPatternContainer;
import net.lollipopmc.creativemode.interfaces.menu.creator.IMenuCreator;


public class MenuCreator implements IMenuCreator {

    private final IAnnotatedMethodListener methodListener;
    private final IMenuPatternContainer patternContainer;


    public MenuCreator(IAnnotatedMethodListener methodListener, IMenuPatternContainer patternContainer) {
        this.methodListener = methodListener;
        this.patternContainer = patternContainer;
    }

    @Override
    public IAnnotatedMethodListener getMethodListener() {
        return methodListener;
    }

    @Override
    public IMenuPatternContainer getPatternContainer() {
        return patternContainer;
    }
}
