package ua.darkphantom1337.anicloud.bedwars.menu.api;

import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPatternContainer;

import java.util.HashMap;
import java.util.Map;

public class MenuPatternContainer extends ClassContainer<IMenuPattern> implements IMenuPatternContainer {

    public MenuPatternContainer() {
        this(new HashMap<>());
    }

    public MenuPatternContainer(Map<Class<? extends IMenuPattern>, IMenuPattern> patternMap) {
        super(patternMap);
    }

    public void addPattern(Class<? extends IMenuPattern> clazz, IMenuPattern pattern) {
        container.put(clazz, pattern);
    }

    public void addPattern(IMenuPattern pattern) {
        container.put(pattern.getClass(), pattern);
    }

}
