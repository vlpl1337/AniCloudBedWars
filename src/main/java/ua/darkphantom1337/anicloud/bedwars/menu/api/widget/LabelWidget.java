package ua.darkphantom1337.anicloud.bedwars.menu.api.widget;


import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class LabelWidget extends Widget {

    public LabelWidget(ItemStack itemStack) {
        super(itemStack);
    }

    @Override
    public void onButtonClick(InventoryClickEvent event) {
        event.setCancelled(true);
    }
}
