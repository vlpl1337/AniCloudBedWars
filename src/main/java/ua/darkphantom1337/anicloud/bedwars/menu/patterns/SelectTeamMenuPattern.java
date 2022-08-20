package ua.darkphantom1337.anicloud.bedwars.menu.patterns;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuCreator;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;
import ua.darkphantom1337.anicloud.bedwars.menu.MenuID;
import ua.darkphantom1337.anicloud.bedwars.menu.actions.FunctionalActionType;
import ua.darkphantom1337.anicloud.bedwars.menu.actions.SelectTeamMenuButtons;
import ua.darkphantom1337.anicloud.bedwars.menu.api.AbstractMenuPattern;
import ua.darkphantom1337.anicloud.bedwars.menu.configs.SelectTeamMenuConfig;

import java.util.HashMap;
import java.util.List;


public class SelectTeamMenuPattern extends AbstractMenuPattern {

    private final IMenuCreator menuCreator;
    private final SelectTeamMenuConfig patternConfig;
    private final SelectTeamMenuButtons selectTeamMenuButtons;

    public SelectTeamMenuPattern(IMenuCreator menuCreator, SelectTeamMenuConfig selectTeamMenuConfig,
                                 SelectTeamMenuButtons selectTeamMenuButtons) {
        super(selectTeamMenuConfig.getSize(),
                selectTeamMenuConfig.getComponentTitle(),
                selectTeamMenuConfig.getItemMap());
        this.menuCreator = menuCreator;
        this.patternConfig = selectTeamMenuConfig;
        this.selectTeamMenuButtons = selectTeamMenuButtons;
    }

    @Override
    public IPlayerMenu createMenu(Player player) {
        IPlayerMenu playerMenu = super.createMenu(player);

        /**
         * Обработка не статического функционала
         */
        // Здесь можно создать меню если для его открытия не нужны никакие дополнительные параметры.
        /**
         * Обработка статического функционала
         */
        HashMap<SelectTeamMenuConfig.StaticFunctional, Integer> allStaticFunctional
                = patternConfig.getAllStaticFunctional();
        allStaticFunctional.keySet().forEach(sf -> {
            if (sf.getFunctionalActionType().equals(FunctionalActionType.OPEN_NEW_MENU))
                selectTeamMenuButtons.openNewMenu(MenuID.valueOf(sf.getFunctionalActionType().getDescription()));
            if (sf.getFunctionalActionType().equals(FunctionalActionType.RUN_OTHER_ACTION))
                selectTeamMenuButtons.performOtherAction(sf.getFunctionalActions());
        });
        return playerMenu;
    }

    @Override
    public IPlayerMenu createMenuWithParameter(Player player, List<String> parameters) {
        return null;
    }

    @Override
    public Inventory buildInventory(Player p) {
        Inventory inventory = Bukkit.createInventory(null,
                patternConfig.getSize(),
                patternConfig.getComponentTitle());
        for (int i = 0; i < inventory.getSize(); i++)
            inventory.setItem(i, get1DWidgetArray()[i].buildItem());
        return inventory;
    }


}
