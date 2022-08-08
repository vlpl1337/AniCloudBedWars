package ua.darkphantom1337.anicloud.bedwars.menu.api.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryCreativeEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.annotation.reflect.IAnnotatedMethodListener;

import java.util.*;
import java.util.stream.Collectors;

public class MethodWidgetListener implements IAnnotatedMethodListener {

    private final List<IPlayerMenu> menuList = new ArrayList<>();

    private HashMap<UUID, IPlayerMenu> menuListNW = new HashMap<>();

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onInventoryClick(InventoryClickEvent event) {
        /*try {
            boolean isCo = false;
            String name1 = "";
            for (String name : LollipopCreativeModePlugin.inventoryNames)
                if (name.contains("Crafting"))
                    continue;
                else if (name.contains("%currentPage%")) {
                    if (event.getView().getTitle().contains("Список ваших миров") ||
                            event.getView().getTitle().contains("Публичные миры") ||
                            event.getView().getTitle().contains("Жители вашего мира") ||
                            event.getView().getTitle().contains("Администраторы мира")) {
                        isCo = true;
                        name1 = name;
                        break;
                    }
                } else {
                    if (name.contains(event.getView().getTitle())) {
                        isCo = true;
                        name1 = name;
                        break;
                    }
                }
            if (isCo) {
                //System.out.println("isCo " + event.getView().getTitle() + " name1 " + name1);
                IPlayerMenu menu = getPlayerMenu((Player) event.getWhoClicked());
                if (menu != null) {
                    event.setCancelled(true);
                    event.setResult(Event.Result.DENY);
                    if (event.getSlot() >= 0)
                        if (menu.getWidget(event.getSlot()) != null) {
                            menu.getWidget(event.getSlot()).onButtonClick(event);
                        }
                    return;
                }
            }
        /*
        IPlayerMenu menu = getPlayerMenu((Player) event.getWhoClicked());
        if (menu == null) return;
        if (event.getInventory().equals(menu.getInventory())) {
            if (event.getInventory().getType().equals(InventoryType.PLAYER)) {
                event.setResult(Event.Result.DENY);
                event.setCancelled(true);
                return;
            }
        }/*
        if (menu == null) return;
        event.setCursor(new ItemStack(Material.AIR));
        if (menu.getWidget(event.getSlot()) != null) {
            event.setCancelled(true);
            event.setResult(Event.Result.DENY);
            menu.getWidget(event.getSlot()).onButtonClick(event);
        } else {
            event.setResult(Event.Result.DENY);
            event.setCancelled(true);
        }*//*
        } catch (Exception e){
            e.printStackTrace();
        }*/
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onCloseInventory(InventoryCloseEvent event) {
       /* EventMembersListMenuPattern.currentPageNumber.remove(event.getPlayer());
        PrivateWorldListMenuPattern.currentPageNumber.remove(event.getPlayer());
        PrivateWorldListMenuPattern.maxPages.remove(event.getPlayer());
        PublicWorldListMenuPattern.currentPageNumber.remove(event.getPlayer());
        PublicWorldListMenuPattern.maxPages.remove(event.getPlayer());*/
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onInventoryDrag(InventoryDragEvent event) {
        /*if (LollipopCreativeModePlugin.inventoryNames.contains(event.getView().getTitle())) {
            event.setResult(Event.Result.DENY);
            event.setCancelled(true);
            return;
        }/*
        IPlayerMenu menu = getPlayerMenu((Player) event.getWhoClicked());
        if (menu == null) return;
        if (event.getInventory().equals(menu.getInventory())) {
            if (event.getInventory().getType().equals(InventoryType.PLAYER)) {
                event.setResult(Event.Result.DENY);
                event.setCancelled(true);
                return;
            }
        }*/
/*
        if (menu == null) return;
        event.setCancelled(true);
        event.setResult(Event.Result.DENY);
        event.setCancelled(true);*/
    }


    @Override
    public void registerMenu(IPlayerMenu menu) {
        UUID uniqueId = menu.getPlayer().getUniqueId();
        menuListNW.put(uniqueId, menu);

    }

    @Override
    public void remove(IPlayerMenu menu) {
        menuListNW.remove(menu.getPlayer().getUniqueId());

        /// menuList.remove(menu);
    }

    @Override
    public void remove(Player player) {
        menuListNW.remove(player.getUniqueId());
        //menuList.removeIf(menu -> menu.getPlayer().equals(player));
    }

    @Override
    public boolean contains(Player player) {
        return getPlayerMenu(player) != null;
    }

    @Override
    public <T extends IMenuPattern> Collection<IPlayerMenu> getMenuWithPattern(Class<T> clazz) {
        return menuListNW.values().stream()
                .filter(playerMenu -> playerMenu.getPattern().getClass().isAssignableFrom(clazz))
                .collect(Collectors.toList());
    }

    @Override
    public IPlayerMenu getPlayerMenu(Player player) {
        return menuListNW.get(player.getUniqueId());
        //return menuList.stream().filter(menu -> menu.getPlayer().equals(player)).findFirst().orElse(null);
    }


}
