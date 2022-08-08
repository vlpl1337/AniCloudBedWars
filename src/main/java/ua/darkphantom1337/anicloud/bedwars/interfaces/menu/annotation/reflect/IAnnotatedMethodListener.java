package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.annotation.reflect;


import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IEventListener;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;

import java.util.Collection;


public interface IAnnotatedMethodListener extends IEventListener {

    void registerMenu(IPlayerMenu menu);

    void remove(IPlayerMenu menu);

    void remove(Player player);

    boolean contains(Player player);

    IPlayerMenu getPlayerMenu(Player player);

    <T extends IMenuPattern> Collection<IPlayerMenu> getMenuWithPattern(Class<T> clazz);

}
