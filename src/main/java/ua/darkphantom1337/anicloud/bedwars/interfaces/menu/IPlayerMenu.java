package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container.IWidgetContainer;

public interface IPlayerMenu extends IWidgetContainer {

    Player getPlayer();

    IMenuPattern getPattern();

    Inventory getInventory();

    void updateInventory();

    void openMenu();

}
