package ua.darkphantom1337.anicloud.bedwars.menu.api.container;


import ua.darkphantom1337.anicloud.bedwars.interfaces.menu.container.IClassContainer;

import java.util.Map;

public abstract class ClassContainer<T> implements IClassContainer<T> {

    protected Map<Class<? extends T>, T> container;

    public ClassContainer(Map<Class<? extends T>, T> container) {
        this.container = container;
    }

    @Override
    public <E extends T> E get(Class<E> type) {
        return (E) container.get(type);
    }

    @Override
    public <E> boolean contains(Class<E> type) {
        return container.containsKey(type);
    }




}
