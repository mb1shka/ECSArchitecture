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

    //TODO: мне почему-то кажется что этого метода тут не должно быть..
    //@Override
    //void draw(Graphics2D g2) {
        //TODO: присвоить конкретную картинку от компонента спрайта если она сушествует?
        // а как мне понять какую картинку ставить если я не знаю куда смотрит персонаж?
        // хотя по идее мне и не надо заморачиваться - просто смотрю на компонент велосити, в
        // зависимости от него меняю? система там сама обноалвяется
        // ..
        // мне кажется нет.. сделать отдельный маппер, где спрайт зависит от того куда смотрит персонаж?
        // или в RenderSystem пробрасывать состояние, от которого ТАМ, а не тут будет выбираться спрайт?
    //}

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
    public <T> IComponent getComponent(Class<T> clazz) {
        return components.get(clazz);
    }
}
