package components;

public class CameraComponent implements IComponent {
    public final int screenX;
    public final int screenY;

    public CameraComponent(int screenX, int screenY) {
        this.screenX = screenX;
        this.screenY = screenY;
    }
}