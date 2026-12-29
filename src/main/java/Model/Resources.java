package Model;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Objects;

/** Files of the game are read from the classpath, so it starts from any folder and from the jar. */
public final class Resources {

    private Resources() {
    }

    public static ImageIcon icon(String name) {
        return new ImageIcon(url("/images/" + name));
    }

    public static BufferedImage image(String name) throws IOException {
        return ImageIO.read(url("/images/" + name));
    }

    public static InputStream level(String name) {
        return Objects.requireNonNull(Resources.class.getResourceAsStream("/constructor/" + name), name);
    }

    private static URL url(String path) {
        return Objects.requireNonNull(Resources.class.getResource(path), path);
    }
}
