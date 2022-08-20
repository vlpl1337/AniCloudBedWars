package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;

import java.util.List;

public interface IMenuPattern extends IWidgetContainer {


   IPlayerMenu createMenu(Player player);

   IPlayerMenu createMenuWithParameter(Player player, List<String> parameters);

}
