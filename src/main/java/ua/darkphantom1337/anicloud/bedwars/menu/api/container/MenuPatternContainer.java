package ua.darkphantom1337.anicloud.bedwars.menu.api.container;

import net.lollipopmc.creativemode.interfaces.menu.IMenuPattern;
import net.lollipopmc.creativemode.interfaces.menu.container.IMenuPatternContainer;
import net.lollipopmc.creativemode.storages.ClassContainer;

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
