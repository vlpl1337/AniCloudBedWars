package ua.darkphantom1337.anicloud.bedwars.menu.api;

import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.widget.IWidget;
import ua.darkphantom1337.anicloud.bedwars.menu.api.widget.WidgetContainer;


public class PlayerMenu extends WidgetContainer implements IPlayerMenu {

    private final Player player;
    private final Inventory inventory;
    private final IMenuPattern pattern;

    public PlayerMenu(Player player, Inventory inventory, IMenuPattern pattern) {
        super(inventory.getSize(), pattern.getTitle());
        this.player = player;
        this.inventory = inventory;

        this.pattern = pattern;
        for (int x = 0; x < 9; x++)
            for (int y = 0; y < inventorySize() / 9; y++)
                try {
                    setWidget(x, y, (IWidget) pattern.getWidget(x, y).clone());
                } catch (Exception e) {
                    e.printStackTrace();
                }
    }

    @Override
    public Player getPlayer() {
        return player;
    }

    @Override
    public IMenuPattern getPattern() {
        return pattern;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void updateInventory() {

        for (int i = 0; i < inventorySize(); i++) {
            ItemStack itemStack = get1DWidgetArray()[i].buildItem();
            inventory.setItem(i, itemStack);

        }
    }

    @Override
    public void openMenu() {
        updateInventory();
        player.openInventory(inventory);
    }


}
