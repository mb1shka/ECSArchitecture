package components;

public class SoundComponent implements IComponent {
    public final String fileSoundPath;
    public final boolean loop;

    public SoundComponent(String fileSoundPath, boolean loop) {
        this.fileSoundPath = fileSoundPath;
        this.loop = loop;
    }
}
