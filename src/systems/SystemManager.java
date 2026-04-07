package systems;

import entity.IEntity;

import java.util.ArrayList;

public class SystemManager {

    private ArrayList<ISystem> systems = new ArrayList<>();

    public ArrayList<ISystem> getSystems() {
        return systems;
    }

    public void initSystems() {
        systems.add(RenderSystem.getSystem());
        systems.add(MovementSystem.getSystem());
    }

    public void addEntity(IEntity entity) {
        for (ISystem system : systems) {
            if (system.isApplySystem(entity)) {
                system.addEntity(entity);
            }
        }
    }
}
