package ua.darkphantom1337.anicloud.bedwars.menu.api.widget;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.function.BiConsumer;

public class ButtonWidget extends Widget {

    private final BiConsumer<ButtonWidget, InventoryClickEvent> consumer;

    public ButtonWidget(BiConsumer<ButtonWidget, InventoryClickEvent> consumer) {
        this(null, consumer);
    }

    public ButtonWidget(ItemStack rawItem, BiConsumer<ButtonWidget, InventoryClickEvent> consumer) {
        super(rawItem);
        this.consumer = consumer;
    }

    @Override
    public void onButtonClick(InventoryClickEvent event) {
        event.setCancelled(true);
        consumer.accept(this, event);
    }

}
