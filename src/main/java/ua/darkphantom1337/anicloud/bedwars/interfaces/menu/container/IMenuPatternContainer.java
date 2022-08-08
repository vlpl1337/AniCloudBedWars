package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container;


import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.IMenuPattern;

public interface IMenuPatternContainer extends IClassContainer<IMenuPattern> {

    default <T extends IMenuPattern> T pattern(Class<T> type) {
        if(contains(type)) return get(type);
       // SkyWarsPlugin.logger().warning(type.getName() + " this pattern class not contains in container");
        return null;
    }

    void addPattern(Class<? extends IMenuPattern> clazz, IMenuPattern pattern);

    void addPattern(IMenuPattern pattern);

}
