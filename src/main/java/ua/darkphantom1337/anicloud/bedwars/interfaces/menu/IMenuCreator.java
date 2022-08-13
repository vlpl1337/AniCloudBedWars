package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;


import org.bukkit.entity.Player;

import java.util.function.Function;

public interface IMenuCreator {

    IAnnotatedMethodListener getMethodListener();

    IMenuPatternContainer getPatternContainer();

    default <T extends IMenuPattern> void simpleMenu(Class<T> clazz, Player player) {
        getMethodListener().registerMenu(getPatternContainer().pattern(clazz).createMenu(player));
    }

    default <T extends IMenuPattern> IPlayerMenu openPattern(T pattern, Function<T, IPlayerMenu> menuOpener) {
        IPlayerMenu menu = menuOpener.apply(pattern);
        getMethodListener().registerMenu(menu);
        return menu;
    }

}
