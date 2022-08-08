package ua.darkphantom1337.anicloud.bedwars.menu.api.widget;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container.IWidgetContainer;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.widget.IWidget;
import ua.darkphantom1337.anicloud.bedwars.utils.StreamUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public abstract class WidgetContainer implements IWidgetContainer {

    protected int menuSize;
    protected IWidget[][] menuWidgetArray;
    private Component title;

    public WidgetContainer(int menuSize, Component title) {
        this.title = title;
        this.menuSize = menuSize;
        overwrite();
    }

    public void setMenuSize(int menuSize) {
        this.menuSize = menuSize;
        overwrite();
    }

    protected void overwrite() {
        menuWidgetArray = new IWidget[9][inventorySize() / 9];
        for (int x = 0; x < 9; x++)
            for (int y = 0; y < inventorySize() / 9; y++)
                menuWidgetArray[x][y] = (IWidget) new LabelWidget(new ItemStack(Material.AIR));
    }

    @Override
    public int inventorySize() {
        return menuSize;
    }

    @Override
    public IWidget getWidget(int x, int y) {
        return (IWidget) menuWidgetArray[x][y];
    }

    @Override
    public IWidget getWidget(int index) {
        return menuWidgetArray[index - ((index / 9) * 9)][(index / 9)];
    }

    @Override
    public void setWidget(int x, int y, IWidget widget) {
        ItemStack oldItem = getWidget(x, y).rawItem();
        menuWidgetArray[x][y] = widget;
        if(getWidget(x, y).rawItem() == null)
            getWidget(x,y).setRawItem(oldItem);
    }

    @Override
    public void setWidget(int index, IWidget widget) {
        ItemStack oldItem = getWidget(index).rawItem();
        menuWidgetArray[index - ((index / 9) * 9)][(index / 9)] = widget;
        if(widget.rawItem() == null)
            getWidget(index).setRawItem(oldItem);
    }

    @Override
    public IWidget[] get1DWidgetArray() {
        return convertTo1DArray();
    }

    @Override
    public IWidget[][] get2DWidgetArray() {
        return menuWidgetArray;
    }

    @Override
    public Inventory buildInventory(Player p) {
        Inventory inventory = Bukkit.createInventory(null, inventorySize(), getTitle());
        for (int i = 0; i < inventory.getSize(); i++) inventory.setItem(i, get1DWidgetArray()[i].buildItem());
        return inventory;
    }

    private IWidget[] convertTo1DArray() {
        List<IWidget> widgetList = new ArrayList<>();
        for (int y = 0; y < inventorySize() / 9; y++)
            for (int x = 0; x < 9; x++)
                widgetList.add(menuWidgetArray[x][y]);
        return widgetList.toArray(IWidget[]::new);
    }


    @Override
    public void setTitle(Component title) {
        this.title = title;
    }

    public void placeItemMap(ItemStack[] itemMap) {
        Arrays.stream(itemMap).forEach(StreamUtils.withCounter(((integer, itemStack) -> {
            if (itemStack == null) return;
            IWidget widget = getWidget(integer);
            widget.setRawItem(itemStack);
            setWidget(integer, widget);
        })));
    }

    @Override
    public Component getTitle() {
        return title;
    }

}
