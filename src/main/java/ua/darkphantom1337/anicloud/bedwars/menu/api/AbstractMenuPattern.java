package ua.darkphantom1337.anicloud.bedwars.menu.api;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;

import java.util.HashMap;


public abstract class AbstractMenuPattern extends WidgetContainer implements IMenuPattern {

    public AbstractMenuPattern(int menuSize, Component title, HashMap<Integer, ItemStack> itemMap) {
        super(menuSize, title);
        placeItemMap(itemMap);
    }


    public AbstractMenuPattern(AbstractPatternConfig<?> config) {
        this(config.getSize(), config.getComponentTitle(), config.getItemMap());
    }

    @Override
    public IPlayerMenu createMenu(Player player) {
        PlayerMenu menu = new PlayerMenu(player, buildInventory(player), this);
        //prepareCreateMenu(menu);
        return menu;
    }


}
