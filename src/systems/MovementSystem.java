package systems;

import components.CameraComponent;
import components.PositionComponent;
import components.VelocityComponent;

public class MovementSystem extends ISystem {

    private MovementSystem() {
        super(VelocityComponent.class, PositionComponent.class, CameraComponent.class);
    }

    private static final MovementSystem system = new MovementSystem();

    public static MovementSystem getSystem() {
        return system;
    }

    @Override
    public void update() {

    }
}
