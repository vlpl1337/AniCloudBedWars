package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container.IWidgetContainer;

public interface IMenuPattern extends IWidgetContainer {


    IPlayerMenu createMenu(Player player);

}
