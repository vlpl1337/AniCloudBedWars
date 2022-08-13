package ua.darkphantom1337.anicloud.bedwars.interfaces.menu;


public interface IMenuPatternContainer extends IClassContainer<IMenuPattern> {

    default <T extends IMenuPattern> T pattern(Class<T> type) {
        if (contains(type)) return get(type);
        return null;
    }

    void addPattern(Class<? extends IMenuPattern> clazz, IMenuPattern pattern);

    void addPattern(IMenuPattern pattern);

}
