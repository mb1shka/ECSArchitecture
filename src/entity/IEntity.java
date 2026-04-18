package entity;

import components.IComponent;

import java.awt.*;
import java.util.Map;

abstract public class IEntity {
    abstract public EntityType getType();
    abstract public int getId();

    //abstract void draw(Graphics2D g2);

    abstract public Map<Class<?>, IComponent> getComponents();
    abstract public void addComponent(IComponent component);
    abstract public <T> void deleteComponent(Class<T> clazz);
    abstract public <T extends IComponent> T getComponent(Class<T> clazz);
}
