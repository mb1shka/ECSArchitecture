package components;

public class VelocityComponent implements IComponent {
    public double dx;
    public double dy;
    public int speed;

    public boolean isMoving = false;
    public Direction facing = Direction.DOWN;

    public VelocityComponent(int speed) {
        this.speed = speed;
    }
}