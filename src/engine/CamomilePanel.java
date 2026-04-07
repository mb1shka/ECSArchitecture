package engine;

import components.IComponent;
import components.SpriteComponent;
import entity.IEntity;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;

public class CamomilePanel extends JPanel {

    GameSettingsConstants gameSettings = new GameSettingsConstants();

    IEntity currentEntity = null;

    private CamomilePanel() {
        this.setPreferredSize(new Dimension(gameSettings.screenWidth, gameSettings.screenHeight));
        this.setBackground(Color.DARK_GRAY);
        /// По идее эта настройка может улучшить производительность при рендере
        this.setDoubleBuffered(true);

        //TODO: подключить систему keyHandler? нет, мы просто JPanel заставим слушать клавиатуру.
        // систему мы будем подключать, но не для этого
        //this.addKeyListener(keyHandler);
    }

    private static final CamomilePanel camomilePanel = new CamomilePanel();

    public static CamomilePanel getCamomilePanel() {
        return camomilePanel;
    }

    public void update(IEntity entity) {
        //TODO: update
        System.out.println("Происходит апдейт" + LocalDateTime.now().getMinute() + " " + LocalDateTime.now().getSecond());

        /// Записываем текущую изменяемую ентити в переменную
        currentEntity = entity;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;

        if (this.currentEntity == null) {
            return;
        }

        IComponent component = currentEntity.getComponent(SpriteComponent.class);
        boolean isSpriteComponent = component instanceof SpriteComponent;

        if (!isSpriteComponent) {
            return;
        }

        g2.drawImage(((SpriteComponent) component).current, 25, 25, this.gameSettings.tileSize,
                this.gameSettings.tileSize, null);

        /// Обнуляем текущую изменяемую ентити
        currentEntity = null;


        g2.dispose();
    }
}