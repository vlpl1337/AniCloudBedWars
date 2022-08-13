package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;


public interface IWidgetContainer {

    int inventorySize();

    IWidget getWidget(int x, int y);

    IWidget getWidget(int index);

    void setWidget(int x, int y, IWidget widget);

    void setWidget(int index, IWidget widget);

    IWidget[] get1DWidgetArray();

    IWidget[][] get2DWidgetArray();

    Inventory buildInventory(Player p);

    Component getTitle();

    void setTitle(Component component);

    void placeItemMap(HashMap<Integer, ItemStack> itemMap);

    @SuppressWarnings("unchecked")
    default <T extends IWidget> void replaceElements(Class<T> type, Function<T, IWidget> replacer) {
        Arrays.stream(get1DWidgetArray()).forEach(withCounter((i, widget) -> {
            if (!type.isAssignableFrom(widget.getClass())) return;
            IWidget newWidget = replacer.apply((T) widget);
            newWidget.setRawItem(widget.rawItem());
            setWidget(i, newWidget);

        }));
    }

    static <T> Consumer<T> withCounter(BiConsumer<Integer, T> consumer) {
        AtomicInteger counter = new AtomicInteger(0);
        return item -> consumer.accept(counter.getAndIncrement(), item);
    }


}
