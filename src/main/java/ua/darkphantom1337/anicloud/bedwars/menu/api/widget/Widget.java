package ua.darkphantom1337.anicloud.bedwars.menu.api.widget;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.widget.IWidget;

import java.util.Objects;


public abstract class Widget implements IWidget {

    protected ItemStack rawItem;

    public Widget(ItemStack rawItem) {
        this.rawItem = rawItem;
    }

    @Override
    public ItemStack rawItem() {
        return rawItem;
    }

    @Override
    public void setRawItem(ItemStack rawItem) {
        this.rawItem = rawItem == null ? new ItemStack(Material.AIR) : rawItem;
    }

    @Override
    public ItemStack buildItem() {
        return Objects.requireNonNullElse(rawItem, new ItemStack(Material.AIR));
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
