package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;

import java.util.Collection;


public interface IAnnotatedMethodListener extends IEventListener {

    void registerMenu(IPlayerMenu menu);

    void remove(IPlayerMenu menu);

    void remove(Player player);

    boolean contains(Player player);

    IPlayerMenu getPlayerMenu(Player player);

    <T extends IMenuPattern> Collection<IPlayerMenu> getMenuWithPattern(Class<T> clazz);

}
