package systems;

import components.IComponent;
import entity.EntityManager;
import entity.IEntity;

import java.util.HashMap;
import java.util.Map;

abstract public class ISystem {

    private final Class<? extends IComponent>[] componentsClasses;
    private final Map<Integer, IEntity> entities = new HashMap<>();

    public abstract void update();

    @SafeVarargs
    public ISystem(Class<? extends IComponent>... componentsClasses) {
        this.componentsClasses = componentsClasses;
    }

    public void addEntity(IEntity entity) {
        entities.put(entity.getId(), entity);
    }

    protected Class<? extends IComponent>[] getComponents() {
        return this.componentsClasses;
    }

    public void removeEntity(int entityId) {
        entities.remove(entityId);
    }

    protected Map<Integer, IEntity> getEntities() {
        return entities;
    }

    /// Безопасное получение компонента с проверкой инварианта
    @SuppressWarnings("unchecked")
    protected <T extends IComponent> T requireComponent(IEntity entity, Class<T> componentClass) {
        T component = entity.getComponent(componentClass);
        if (component == null) {
            throw new IllegalStateException(
                    "Сущность " + entity + " находится в " + this.getClass().getSimpleName() +
                            ", но у неё отсутствует " + componentClass.getSimpleName() +
                            ". Баг в isApplySystem()."
            );
        }
        return component;
    }

    /// Проверяем что сущность ещё не в системе, и у неё есть все нужные компоненты.
    public boolean isApplySystem(IEntity entity) {
        if (entities.containsKey(entity.getId())) {
            return false;
        }
        for (Class<? extends IComponent> componentsClass : componentsClasses) {
            if (entity.getComponent(componentsClass) == null) {
                return false;
            }
        }
        return true;
    }

    /// - Если компонент добавили → проверяем, может ли теперь сущность подходит системе (вызывает первый метод)
    /// - Если компонент удалили → проверяем, был ли это компонент нужен системе. Если да — сущность надо убрать из
    /// системы, потому что у неё теперь не хватает компонентов
    public boolean isApplySystem(EntityManager.ComponentChangeEvent event) {
        return switch (event.type) {
            case ADD -> isApplySystem(event.entity);
            case DELETE -> {
                for (Class<?> componentsClass : componentsClasses) {
                    if (event.targetComponents.containsKey(componentsClass)) {
                        yield true;
                    }
                }
                yield false;
            }
        };
    }
}
