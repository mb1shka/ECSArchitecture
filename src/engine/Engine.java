package engine;
import components.*;
import entity.EntityManager;
import entity.EntityType;
import entity.IEntity;
import systems.ISystem;
import systems.MovementSystem;
import systems.RenderSystem;
import systems.SystemManager;

import javax.swing.*;

public class Engine {
    GameSettingsConstants gameSettings = new GameSettingsConstants();

    final GameThread gameThread = new GameThread(this);

    private final EntityManager entityManager = new EntityManager();
    public final SystemManager systemManager = new SystemManager();

    public void setupGame() {
        systemManager.initSystems();
        createPlayer();
        //interactionElementSetter.setMapElements();
        //playMusic(3);
    }

    public void startGame() {
        gameThread.startGameThread();
    }

    public void stopGame() {
        //TODO: остановить системы?
        gameThread.stopGameThread();
    }

    private void createPlayer() {
        final IEntity entity = entityManager.createEntity(
                EntityType.player,
                SpriteComponent.loadPlayerSprites(),
                new PositionComponent(gameSettings.tileSize * 24, gameSettings.tileSize * 38),
                new VelocityComponent(4),
                new CameraComponent(
                        gameSettings.screenWidth / 2 - (gameSettings.tileSize / 2),
                        gameSettings.screenHeight / 2- (gameSettings.tileSize / 2)
                ),
                CollisionComponent.createPlayerSolidArea(gameSettings.tileSize)
        );
        systemManager.addEntity(entity);
    }




}
