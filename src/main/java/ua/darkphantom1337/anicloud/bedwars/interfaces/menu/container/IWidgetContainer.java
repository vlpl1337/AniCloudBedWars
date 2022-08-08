package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.widget.IWidget;
import ua.darkphantom1337.anicloud.bedwars.utils.StreamUtils;

import java.util.Arrays;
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

    void placeItemMap(ItemStack[] itemMap);

    @SuppressWarnings("unchecked")
    default <T extends IWidget> void replaceElements(Class<T> type, Function<T, IWidget> replacer) {
        Arrays.stream(get1DWidgetArray()).forEach(StreamUtils.withCounter((i, widget) -> {
            if(!type.isAssignableFrom(widget.getClass())) return;
            IWidget newWidget = replacer.apply((T) widget);
            newWidget.setRawItem(widget.rawItem());
            setWidget(i, newWidget);
        }));
    }

}
