package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.widget;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.function.Function;

public interface IWidget extends Cloneable {

    ItemStack rawItem();

    void setRawItem(ItemStack item);

    default void updateRawItem(Function<ItemStack, ItemStack> updateFunc) {
        setRawItem(updateFunc.apply(rawItem()));
    }

    ItemStack buildItem();

    void onButtonClick(InventoryClickEvent event);

    Object clone() throws CloneNotSupportedException;

}
