package ua.darkphantom1337.anicloud.bedwars.menu.actions;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuCreator;
import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IPlayerMenu;
import ua.darkphantom1337.anicloud.bedwars.menu.MenuID;
import ua.darkphantom1337.anicloud.bedwars.menu.api.ButtonWidget;

public class SelectTeamMenuButtons {

    private IMenuCreator menuCreator;

    public SelectTeamMenuButtons(IMenuCreator menuCreator) {
        this.menuCreator = menuCreator;
    }

    public OpenNewMenu openNewMenu(MenuID menuID) {
        return new OpenNewMenu(menuID);
    }

    public PerformOtherAction performOtherAction(FunctionalActions functionalAction) {
        return new PerformOtherAction(functionalAction);
    }

    private class OpenNewMenu extends ButtonWidget {

        private MenuID menuID;

        public OpenNewMenu(MenuID menuID) {
            super(((buttonWidget, event) -> {
                Player p = (Player) event.getWhoClicked();
                /**
                 * Обработка клика для открытия нового меню
                 */
                IPlayerMenu menu = menuCreator.getPatternContainer().get(menuID.getMenuPatternClass())
                        .createMenu(p);
                menuCreator.getMethodListener().registerMenu(menu);
                menu.openMenu();
            }));
            this.menuID = menuID;
        }

        @Override
        public ItemStack buildItem() {
            /**
             * Замена предмета если нужно.
             */
            return super.buildItem();
        }
    }

    private class PerformOtherAction extends ButtonWidget {

        private FunctionalActions functionalAction;

        public PerformOtherAction(FunctionalActions functionalAction) {
            super(((buttonWidget, event) -> {
                Player p = (Player) event.getWhoClicked();
                /**
                 * Обработка клика для открытия нового меню
                 */
                if (functionalAction.equals(FunctionalActions.CLOSE_INVENTORY))
                    p.closeInventory();
                if (functionalAction.equals(FunctionalActions.BACK_TO_HUB))
                    Bukkit.dispatchCommand(p, functionalAction.getDescription());
                if (functionalAction.equals(FunctionalActions.RUN_COMMAND))
                    Bukkit.dispatchCommand(p, functionalAction.getDescription());
            }));
            this.functionalAction = functionalAction;
        }

        @Override
        public ItemStack buildItem() {
            /**
             * Замена предмета если нужно.
             */
            return super.buildItem();
        }
    }
}
