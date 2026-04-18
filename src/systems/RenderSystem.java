package systems;

import components.*;
import engine.CamomilePanel;
import entity.IEntity;

import javax.swing.*;
import java.awt.image.BufferedImage;

public class RenderSystem extends ISystem {

    private RenderSystem() {
        super(SpriteComponent.class, PositionComponent.class, CameraComponent.class, VelocityComponent.class);
    }

    private static final RenderSystem system = new RenderSystem();

    public static RenderSystem getSystem() {
        return system;
    }

    final CamomilePanel panel = CamomilePanel.getCamomilePanel();

    @Override
    public void update() {
        for (int i = 0; i < super.getEntities().size(); i++) {
            var entity = super.getEntities().get(i);

            VelocityComponent velocity = entity.getComponent(VelocityComponent.class);
            SpriteComponent sprite = entity.getComponent(SpriteComponent.class);

            final boolean isMoving = velocity.isMoving;

            if (isMoving) {
                incrementSpriteCounter(sprite);
            }

            sprite.current = isMoving
                    ? getWalkingSprite(velocity.facing, sprite)
                    : getIdleSprite(velocity.facing, sprite);

            panel.update(entity);
            panel.repaint();
        }
    }

    private void incrementSpriteCounter(SpriteComponent component) {
        component.spriteCounter++;
        if (component.spriteCounter > 14) {
            component.leadingLeg = component.leadingLeg == LeadingLeg.RIGHT ? LeadingLeg.LEFT : LeadingLeg.RIGHT;
            component.spriteCounter = 0;
        }
    }

    private BufferedImage getIdleSprite(Direction facing, SpriteComponent sprite) {
        return switch (facing) {
            case UP -> sprite.back;
            case DOWN -> sprite.front;
            case LEFT -> sprite.left;
            case RIGHT -> sprite.right;
        };
    }

    private BufferedImage getWalkingSprite(Direction facing, SpriteComponent sprite) {
        LeadingLeg leadingLeg = sprite.leadingLeg;
        return switch (facing) {
            case UP -> leadingLeg == LeadingLeg.RIGHT ? sprite.backRightLeg : sprite.backLeftLeg;
            case DOWN -> leadingLeg == LeadingLeg.RIGHT ? sprite.frontRightLeg : sprite.frontLeftLeg;
            case LEFT -> leadingLeg == LeadingLeg.RIGHT ? sprite.leftRightLeg : sprite.leftLeftLeg;
            case RIGHT -> leadingLeg == LeadingLeg.RIGHT ? sprite.rightRightLeg : sprite.rightLeftLeg;
        };
    }

}
