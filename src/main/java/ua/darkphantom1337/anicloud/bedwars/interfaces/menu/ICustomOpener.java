package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;

public interface ICustomOpener extends IMenuPattern{
    @Override
    @Deprecated
    default IPlayerMenu createMenu(Player player) {
        throw new UnsupportedOperationException(this.getClass().getName() + " not support createMenu(Player player)");
    }
}
