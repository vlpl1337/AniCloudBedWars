package ua.darkphantom1337.anicloud.bedwars.menu.api;

import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IAnnotatedMethodListener;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuCreator;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPatternContainer;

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
