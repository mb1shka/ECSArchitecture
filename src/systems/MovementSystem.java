package systems;

import components.CameraComponent;
import components.Direction;
import components.PositionComponent;
import components.VelocityComponent;
import entity.IEntity;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MovementSystem extends ISystem implements KeyListener {

    private MovementSystem() {
        super(VelocityComponent.class, PositionComponent.class, CameraComponent.class);
    }

    private static final MovementSystem system = new MovementSystem();

    public static MovementSystem getSystem() {
        return system;
    }

    public static MovementSystem getKeyHandler() {
        return system;
    }

    private class Vector {
        public int moveX;
        public int moveY;
    }

    private final Vector vector = new Vector();

    @Override
    public void update() {
        for (IEntity entity : getEntities().values()) {

            VelocityComponent velocity = entity.getComponent(VelocityComponent.class);
            /// if player
            VelocityComponent velocityComponent = entity.getComponent(VelocityComponent.class);
            velocityComponent.isMoving = true;

            /// CHECK KEY INPUT
            double dx = vector.moveX;
            double dy = vector.moveY;

            velocity.isMoving = (dx != 0f || dy != 0f);

            if (!velocity.isMoving) {
                return;
            }

            /// FACING
            setFacing(velocity);
        }
    }

    private void setFacing(VelocityComponent component) {
        boolean wantsToMove = vector.moveX != 0 || vector.moveY != 0;
        if (!wantsToMove) {
            return;
        }
        if (Math.abs(vector.moveX) > Math.abs(vector.moveY)) {
            component.facing = vector.moveX > 0 ? Direction.RIGHT : Direction.LEFT;
        } else {
            component.facing = vector.moveY > 0 ? Direction.DOWN : Direction.UP;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        //do nothing
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        switch (code) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> vector.moveX = -1;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> vector.moveX = 1;
            case KeyEvent.VK_W, KeyEvent.VK_UP -> vector.moveY = -1;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> vector.moveY = 1;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        switch (code) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT, KeyEvent.VK_D, KeyEvent.VK_RIGHT -> vector.moveX = 0;
            case KeyEvent.VK_W, KeyEvent.VK_UP, KeyEvent.VK_S, KeyEvent.VK_DOWN -> vector.moveY = 0;
        };
    }
}
