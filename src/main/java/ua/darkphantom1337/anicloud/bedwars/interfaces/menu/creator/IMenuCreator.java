package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.creator;

import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.ICustomOpener;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.annotation.reflect.IAnnotatedMethodListener;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container.IMenuPatternContainer;

import java.util.function.Function;

public interface IMenuCreator {

    IAnnotatedMethodListener getMethodListener();

    IMenuPatternContainer getPatternContainer();

    default  <T extends ICustomOpener> void customMenu(Class<T> clazz, Function<T, IPlayerMenu> menuOpener) {
        getMethodListener().registerMenu(menuOpener.apply(getPatternContainer().pattern(clazz)));
    }

    default <T extends IMenuPattern> void simpleMenu(Class<T> clazz, Player player) {
        if(clazz.isAssignableFrom(ICustomOpener.class)) {
           // Bukkitogger().severe(clazz.getName() + " not simple and not using createMenu(Player player)");
        } else getMethodListener().registerMenu(getPatternContainer().pattern(clazz).createMenu(player));
    }

    default <T extends IMenuPattern> IPlayerMenu openPattern(T pattern, Function<T, IPlayerMenu> menuOpener) {
        IPlayerMenu menu = menuOpener.apply(pattern);
        getMethodListener().registerMenu(menu);
        return menu;
    }

}
