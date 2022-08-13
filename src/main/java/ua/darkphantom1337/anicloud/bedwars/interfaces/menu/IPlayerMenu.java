package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public interface IPlayerMenu extends IWidgetContainer {

    Player getPlayer();

    IMenuPattern getPattern();

    Inventory getInventory();

    void updateInventory();

    void openMenu();

}
