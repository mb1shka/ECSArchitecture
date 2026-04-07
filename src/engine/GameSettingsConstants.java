package engine;

public class GameSettingsConstants {
    // SCREEN SETTINGS
    public final int originalTileSize = 16;
    final int scale = 3;
    final public int tileSize = originalTileSize * scale;

    public final int maxScreenRow = 12;
    public final int maxScreenColumn = 16;
    public final int screenWidth = maxScreenColumn * tileSize;
    public final int screenHeight = maxScreenRow * tileSize;

    //WORLD SETTINGS
    public final int maxWorldRow = 50;
    public final int maxWorldCol = 50;
    public final int worldWidth = maxWorldCol * tileSize;
    public final int worldHeight = maxWorldRow * tileSize;
}
