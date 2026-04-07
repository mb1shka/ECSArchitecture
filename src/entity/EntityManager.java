package entity;

import components.IComponent;

import java.util.ArrayList;
import java.util.HashMap;

public class EntityManager {

    private IdGenerator idGenerator = new IdGenerator();
    private HashMap<Integer, IEntity> entities = new HashMap();

    private volatile boolean hasChanges = false;

    private HashMap<Integer, IEntity> addedEntities = new HashMap<>();
    private HashMap<Integer, IEntity> deletedEntities = new HashMap<>();

    private ArrayList<ComponentChangeEvent> addedComponents = new ArrayList<>();
    private ArrayList<ComponentChangeEvent> deletedComponents = new ArrayList<>();

    public IEntity createEntity(EntityType type, IComponent... components) {
        hasChanges = true;
        final int nextId = idGenerator.nextId();
        IEntity entity = new Entity(nextId, type);

        for (IComponent component : components) {
            entity.addComponent(component);
        }
        addedEntities.put(nextId, entity);
        entity.getId();
        return entity;
    }

    public void deleteEntity(IEntity entity) {
        hasChanges = true;
        deletedEntities.put(entity.getId(), entity);
    }

    public void addComponents(int entityId, IComponent... components) {
        hasChanges = true;
        addedComponents.add(new ComponentChangeEvent(ComponentChangeEvent.Type.ADD, entities.get(entityId), components));
    }

    public void deleteComponents(int entityId, IComponent... components) {
        hasChanges = true;
        deletedComponents.add(new ComponentChangeEvent(ComponentChangeEvent.Type.DELETE, entities.get(entityId), components));
    }

    public interface EntityEventCallback {
        void call(IEntity entity);
    }

    public interface ComponentEventCallback {
        void call(ComponentChangeEvent componentChangeEvent);
    }

    public static class ComponentChangeEvent {

        public enum Type {
            ADD, DELETE;
        }

        public final Type type;
        public final IEntity entity;
        public final HashMap<Class, IComponent> targetComponents;

        public ComponentChangeEvent(Type type, IEntity entity, IComponent... newComponents) {
            this.type = type;
            this.entity = entity;

            HashMap<Class, IComponent> targetComponents = new HashMap<>();
            for (IComponent changeComponent : newComponents) {
                targetComponents.put(changeComponent.getClass(), changeComponent);
            }
            this.targetComponents = targetComponents;
        }
    }
}


//public void update(EntityEventCallback createEntityEventCallback,
//                   EntityEventCallback deleteEntityEventCallback,
//                   ComponentEventCallback addComponentEventCallback,
//                   ComponentEventCallback deleteComponentEventCallback
//) {
//    if(!hasChanges) {
//        return;
//    }
//
//    int addedSize = addedEntities.size();
//    for (int i = 0; i < addedSize; i++) {
//        IEntity entity = addedEntities.get(i);
//        entities.put(entity.getId(), entity);
//        createEntityEventCallback.call(entity);
//    }
//
//    int deleteSize = deletedEntities.size();
//    for (int i = 0; i < deleteSize; i++) {
//        int id = deletedEntities.get(i);
//        IEntity entity = entities.get(id);
//        entities.remove(id);
//        deleteEntityEventCallback.call(entity);
//    }
//
////
//
//
//    int addedComponentsSize = addedComponents.size;
//    for (int i = 0; i < addedComponentsSize; i++) {
//        ComponentChangeEvent componentChangeEvent = addedComponents.get(i);
//        IEntity ecsEntity = componentChangeEvent.ecsEntity;
//        for (IComponent component : componentChangeEvent.targetComponents.values()) {
//            ecsEntity.addComponent(component);
//        }
//        addComponentEventCallback.call(componentChangeEvent);
//    }
//
//    int deletedComponentsSize = deletedComponents.size;
//    for (int i = 0; i < deletedComponentsSize; i++) {
//        ComponentChangeEvent componentChangeEvent = deletedComponents.get(i);
//        IEntity ecsEntity = componentChangeEvent.ecsEntity;
//        for (IComponent component : componentChangeEvent.targetComponents.values()) {
//            ecsEntity.deleteComponent(component.getClass());
//        }
//        deleteComponentEventCallback.call(componentChangeEvent);
//    }
//
//    addedEntities.clear();
//    deletedEntities.clear();
//
//    addedComponents.clear();
//    deletedComponents.clear();
//
//    hasChanges = false;
//
//
//
////        Optional<K> optionalKey = map.entrySet().stream()
////                .filter(entry -> Objects.equals(entry.getValue(), value))
////                .map(Map.Entry::getKey)
////                .findFirst(); // Finds the first matching key
//}
