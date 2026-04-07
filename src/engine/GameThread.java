package engine;

public class GameThread implements Runnable {
    private final Engine engine;
    private Thread gameThread;

    /// FPS
    final int FPS = 60;

    public GameThread(Engine engine) {
        this.engine = engine;
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void stopGameThread() {
        gameThread.interrupt();
    }

    @Override
    public void run() {

        double drawInterval = (double) 1000000000 / FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (gameThread != null) {

            updateSystems();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();

                /// convert to milliseconds from nano
                remainingTime = remainingTime/1000000;

                if (remainingTime < 0) {
                    remainingTime = 0;
                }
                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void updateSystems() {
        for (int i = 0; i < engine.systemManager.getSystems().size(); i++) {
            engine.systemManager.getSystems().get(i).update();
        }
    }
}
