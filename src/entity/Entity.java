package entity;

import components.IComponent;

import java.awt.*;
import java.util.HashMap;
import java.util.logging.Logger;

public class Entity extends IEntity {
    private static final Logger logger = Logger.getLogger(Entity.class.getName());

    private final int id;
    private final EntityType type;

    private final HashMap<Class<?>, IComponent> components = new HashMap<>();

    @Override
    public final int getId() {
        return id;
    }

    @Override
    public final EntityType getType() {
        return type;
    }

    Entity(int id, EntityType type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public HashMap<Class<?>, IComponent> getComponents() {
        return components;
    }

    @Override
    public void addComponent(IComponent component) {
        if (components.containsKey(component.getClass())) {
            logger.warning( "Объект уже содержит компонент: " + component.getClass().getSimpleName());
            return;
        }
        components.put(component.getClass(), component);
    }

    @Override
    public <T> void deleteComponent(Class<T> clazz) {
        components.remove(clazz);
    }

    @Override
    public <T extends IComponent> T getComponent(Class<T> clazz) {
        return (T) components.get(clazz);
    }
}
