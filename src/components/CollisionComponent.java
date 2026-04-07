package components;

import java.awt.*;
import java.awt.Component;

public class CollisionComponent implements IComponent {
    public Rectangle solidArea;
    public int defaultX;
    public int defaultY;
    public boolean collisionOn = false;

    public CollisionComponent(Rectangle solidArea) {
        this.solidArea = solidArea;
        this.defaultX = solidArea.x;
        this.defaultY = solidArea.y;
    }

    public static CollisionComponent createPlayerSolidArea(int tileSize) {
        final int playerImageWidth = tileSize;
        final int playerImageHeight = tileSize;

        final int x = playerImageWidth / 4;
        final int width = playerImageWidth - x * 2;
        final int y = playerImageHeight / 3;
        final int height = playerImageHeight - y;

        return new CollisionComponent(new Rectangle(x, y, width, height));
    }
}