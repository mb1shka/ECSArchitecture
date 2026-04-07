package ecs.component;

import java.awt.image.BufferedImage;

public class SpriteComponent implements Component {
    public BufferedImage current;

    // idle
    public BufferedImage front, back, left, right;

    // walk
    public BufferedImage frontRL, frontLL;
    public BufferedImage backRL, backLL;
    public BufferedImage rightRL, rightLL;
    public BufferedImage leftRL, leftLL;

    public Direction facing = Direction.DOWN;
    public LeadingLeg leadingLeg;
    public boolean isMoving = false;
    public int spriteCounter = 0;
}

