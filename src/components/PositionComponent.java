package components;

public class PositionComponent implements IComponent {
    public int worldX;
    public int worldY;

    public PositionComponent(int worldX, int worldY) {
        this.worldX = worldX;
        this.worldY = worldY;
    }
}