package ua.darkphantom1337.anicloud.bedwars.menu.api;

import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import ua.darkphantom1337.anicloud.bedwars.configurations.DarkYAMLFileAPI;
import ua.darkphantom1337.anicloud.bedwars.menu.configs.SelectTeamMenuConfig;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public abstract class AbstractPatternConfig<T extends DarkYAMLFileAPI> extends DarkYAMLFileAPI {

    /**
     * CONSTRUCTORS
     */

    public AbstractPatternConfig(Plugin plugin, String fileName, String path) {
        super(plugin, fileName, path);
    }

    public AbstractPatternConfig(Plugin plugin, String fileName, File path) {
        super(plugin, fileName, path);
    }

    /**
     * GET METHODS
     */

    public final Component getComponentTitle() {
        return Component.text(getString("InventorySettings.Title"));
    }

    public final String getTitle() {
        return getString("InventorySettings.Title");
    }

    public final int getSize() {
        return getInt("InventorySettings.Size");
    }

    public final HashMap<Integer, ItemStack> getItemMap() {
        HashMap<Integer, ItemStack> itemMap = new HashMap<>();
        int slot = 0;
        for (String inventoryLine : getVisualInventoryMap()) {
            for (char symbol : inventoryLine.toCharArray()) {
                if (symbol != ' ')
                    itemMap.put(slot, getItemStack("Inventory.Items." + symbol + ".Item"));
                slot++;
            }
        }
        return itemMap;
    }

    public final HashMap<SelectTeamMenuConfig.StaticFunctional, Integer> getAllStaticFunctional() {
        List<String> allStaticFunctionalList = getStringList("StaticFunctional");
        HashMap<SelectTeamMenuConfig.StaticFunctional, Integer> allStaticFunctional = new HashMap<>();
        allStaticFunctionalList.forEach(string -> {
            String[] spl = string.split(";");
            allStaticFunctional.put(SelectTeamMenuConfig.StaticFunctional.valueOf(spl[0]),
                    Integer.parseInt(spl[1]));
        });
        return allStaticFunctional;
    }

    public final List<String> getVisualInventoryMap() {
        return getStringList("VisualInventoryMap");
    }

    /**
     * VOID SET METHODS
     */

    public void setTitle(String title) {
        setString("InventorySettings.Title", title);
    }

    public void setSize(Integer size) {
        setInt("InventorySettings.Title", size);
    }

    public void addStaticFunctional(SelectTeamMenuConfig.StaticFunctional staticFunctional, Integer slot) {
        List<String> allStaticFunctional = new ArrayList<>();
        if (isSet("StaticFunctional"))
            allStaticFunctional = getStringList("StaticFunctional");
        allStaticFunctional.add(staticFunctional.name() + ";" + slot);
        setStringList("StaticFunctional", allStaticFunctional);
    }

    public void addItemStack(ItemStack item, char symbol) {
        setItem("Inventory.Items." + symbol + ".Item", item);
    }

    public void setVisualInventoryMap(List<String> map) {
        setStringList("VisualInventoryMap", map);
    }

}
