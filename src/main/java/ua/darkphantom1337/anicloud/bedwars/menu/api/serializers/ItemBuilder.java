package ua.darkphantom1337.anicloud.bedwars.menu.api.serializers;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class ItemBuilder {

    private Material material;
    private String itemName;
    private List<String> itemLore;
    private Integer amount=1;

    public ItemBuilder(Material material, String itemName, List<String> itemLore) {
        this.material = material;
        this.itemName = itemName;
        this.itemLore = itemLore;
    }

    public ItemBuilder(Material material, String itemName, List<String> itemLore, Integer amount) {
        this(material, itemName, itemLore);
        this.amount = amount;
    }

    public ItemStack build() {
        ItemStack itemStack = new ItemStack(material, amount);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.displayName(Component.text(itemName));
        itemMeta.setLore(itemLore);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public String replace(String toReplace, String id, String value) {
        return toReplace.replace("id", value);
    }

    public List<String> replace(List<String> toReplace, String id, String value) {
        List<String> replacedList = new ArrayList<>();
        toReplace.forEach(str -> replacedList.add(replace(str, id, value)));
        return replacedList;
    }

    public Component reBuild(String value) {
        return Component.text(value);
    }

    public List<Component> reBuild(List<String> value) {
        List<Component> reBuildList = new ArrayList<>();
        value.forEach(str -> reBuildList.add(reBuild(str)));
        return reBuildList;
    }

}
