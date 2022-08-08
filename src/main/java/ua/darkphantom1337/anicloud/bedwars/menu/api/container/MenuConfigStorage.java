package ua.darkphantom1337.anicloud.bedwars.menu.api.container;

import net.lollipopmc.creativemode.interfaces.storages.IMenuConfigContainer;
import net.lollipopmc.creativemode.menu.pattern.MenuPatternConfig;
import net.lollipopmc.creativemode.storages.ClassContainer;

import java.util.HashMap;
import java.util.Map;

public class MenuConfigStorage extends ClassContainer<MenuPatternConfig> implements IMenuConfigContainer {

    public MenuConfigStorage() {
        this(new HashMap<>());
    }

    public MenuConfigStorage(Map<Class<? extends MenuPatternConfig>, MenuPatternConfig> patternMap) {
        super(patternMap);
    }

    public void addConfig(Class<? extends MenuPatternConfig> clazz, MenuPatternConfig pattern) {
        container.put(clazz, pattern);
    }
    public void addConfig(MenuPatternConfig pattern) {
        container.put(pattern.getClass(), pattern);
    }

    public void saveAll(){

    }

}
