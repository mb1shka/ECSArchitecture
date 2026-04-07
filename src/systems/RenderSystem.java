package systems;

import components.CameraComponent;
import components.PositionComponent;
import components.SpriteComponent;
import engine.CamomilePanel;
import entity.IEntity;

import javax.swing.*;
import java.util.Map;

public class RenderSystem extends ISystem {

    private RenderSystem() {
        super(SpriteComponent.class, PositionComponent.class, CameraComponent.class);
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
            panel.update(entity);
            panel.repaint();
        }
    }

}
