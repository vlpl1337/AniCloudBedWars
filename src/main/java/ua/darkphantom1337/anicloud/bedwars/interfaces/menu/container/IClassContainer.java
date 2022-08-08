package ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container;

public interface IClassContainer<T> {

    <E extends T> E get(Class<E> type);

    <E> boolean contains(Class<E> type);

}
