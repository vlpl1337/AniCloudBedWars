package ua.darkphantom1337.anicloud.bedwars.menu.configs;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import ua.darkphantom1337.anicloud.bedwars.enums.AniCloudBedWarsTeamColor;
import ua.darkphantom1337.anicloud.bedwars.menu.ItemBuilder;
import ua.darkphantom1337.anicloud.bedwars.menu.actions.FunctionalActionType;
import ua.darkphantom1337.anicloud.bedwars.menu.actions.FunctionalActions;
import ua.darkphantom1337.anicloud.bedwars.menu.api.AbstractPatternConfig;

import java.io.File;
import java.util.Arrays;

public class SelectTeamMenuConfig extends AbstractPatternConfig {

    public enum StaticFunctional {
        EXIT(FunctionalActionType.RUN_OTHER_ACTION, FunctionalActions.CLOSE_INVENTORY),
        EXIT_TO_HUB(FunctionalActionType.RUN_OTHER_ACTION, FunctionalActions.BACK_TO_HUB);

        private FunctionalActionType functionalActionType;
        private FunctionalActions functionalActions;

        StaticFunctional(FunctionalActionType functionalActionType, FunctionalActions functionalActions) {
            this.functionalActionType = functionalActionType;
            this.functionalActions = functionalActions;
        }

        public FunctionalActionType getFunctionalActionType() {
            return functionalActionType;
        }

        public FunctionalActions getFunctionalActions() {
            return functionalActions;
        }

    }

    public SelectTeamMenuConfig(Plugin plugin, String fileName, File path) {
        super(plugin, fileName, path);
    }

    @Override
    public void onFirstFill() {
        super.onFirstFill();
        setTitle("§7Выберите команду: ");
        setSize(27);
        int slot = 0;
        for (AniCloudBedWarsTeamColor teamColor : AniCloudBedWarsTeamColor.values()) {
            addItemStack(new ItemBuilder(Material.AXOLOTL_BUCKET,
                    "§7Команда " + teamColor.getTeamName(),
                    Arrays.asList("§7",
                            "§7Игроков: %" + teamColor + "_joined%/%" + teamColor + "_size%"
                            , "§7Нажми чтобы выбрать")).build(), slot);
            slot++;
        }
        addStaticFunctional(StaticFunctional.EXIT, 26);
        addStaticFunctional(StaticFunctional.EXIT_TO_HUB, 25);
    }

    @Override
    public void onFileReload(File file, FileConfiguration fileConfiguration) {
        super.onFileReload(file, fileConfiguration);
    }

    @Override
    public void onFileSave(File file, FileConfiguration fileConfiguration) {
        super.onFileSave(file, fileConfiguration);
    }


}
