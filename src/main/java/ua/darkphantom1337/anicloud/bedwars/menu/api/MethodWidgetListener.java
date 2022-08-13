package ua.darkphantom1337.anicloud.bedwars.menu.api;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IAnnotatedMethodListener;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;

import java.util.*;
import java.util.stream.Collectors;

public class MethodWidgetListener implements IAnnotatedMethodListener {

    private HashMap<UUID, List<String>> openedInventoryNames = new HashMap<>();

    private HashMap<UUID, IPlayerMenu> playerMenuList = new HashMap<>();

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onInventoryClick(InventoryClickEvent event) {
        try {
            Player p = (Player) event.getWhoClicked();
            if (getOpenedInventoryNames(p.getUniqueId()).contains(event.getView().getTitle())) {
                event.setResult(Event.Result.DENY);
                event.setCancelled(true);
                IPlayerMenu menu = getPlayerMenu((Player) event.getWhoClicked());
                if (menu != null) {
                    if (event.getSlot() >= 0)
                        if (menu.getWidget(event.getSlot()) != null) {
                            menu.getWidget(event.getSlot()).onButtonClick(event);
                        }
                    return;
                }
                return;
            }
        } catch (Exception e) {
            System.out.println("[!] -> Error [MethodWidgetListener] onInventoryClick:");
            e.printStackTrace();
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onCloseInventory(InventoryCloseEvent event) {
        openedInventoryNames.remove(event.getPlayer().getUniqueId());
        remove((Player) event.getPlayer());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    private void onInventoryDrag(InventoryDragEvent event) {
        Player p = (Player) event.getWhoClicked();
        if (getOpenedInventoryNames(p.getUniqueId()).contains(event.getView().getTitle())) {
            event.setResult(Event.Result.DENY);
            event.setCancelled(true);
            return;
        }
    }

    @Override
    public void registerMenu(IPlayerMenu menu) {
        UUID uniqueId = menu.getPlayer().getUniqueId();
        String title = LegacyComponentSerializer.legacySection().serialize(menu.getTitle());
        addOpenedInventoryName(uniqueId, title);
        playerMenuList.put(uniqueId, menu);
    }

    @Override
    public void remove(IPlayerMenu menu) {
        String title = LegacyComponentSerializer.legacySection().serialize(menu.getTitle());
        removeOpenedInventoryName(menu.getPlayer().getUniqueId(), title);
        playerMenuList.remove(menu.getPlayer().getUniqueId());
    }

    @Override
    public void remove(Player player) {
        remove(getPlayerMenu(player));
    }

    @Override
    public boolean contains(Player player) {
        return getPlayerMenu(player) != null;
    }

    @Override
    public <T extends IMenuPattern> Collection<IPlayerMenu> getMenuWithPattern(Class<T> clazz) {
        return playerMenuList.values().stream().filter(playerMenu -> playerMenu.getPattern()
                .getClass().isAssignableFrom(clazz)).collect(Collectors.toList());
    }

    @Override
    public IPlayerMenu getPlayerMenu(Player player) {
        return playerMenuList.getOrDefault(player.getUniqueId(), null);
    }

    private List<String> getOpenedInventoryNames(UUID id) {
        return openedInventoryNames.getOrDefault(id, new ArrayList<>());
    }

    private void addOpenedInventoryName(UUID id, String inventoryTitle) {
        List<String> openedInventoryNames = getOpenedInventoryNames(id);
        if (!openedInventoryNames.contains(inventoryTitle)) {
            openedInventoryNames.add(inventoryTitle);
            this.openedInventoryNames.put(id, openedInventoryNames);
        }
    }

    private void removeOpenedInventoryName(UUID id, String inventoryTitle) {
        List<String> openedInventoryNames = getOpenedInventoryNames(id);
        if (openedInventoryNames.contains(inventoryTitle)) {
            openedInventoryNames.remove(inventoryTitle);
            this.openedInventoryNames.put(id, openedInventoryNames);
        }
    }


}
