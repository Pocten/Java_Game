package View;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
//import java.util.logging.Logger;


public class GameFrame extends JFrame {
    Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
    GamePanel gamePanel;

    public GameFrame() throws IOException {
        gamePanel = new GamePanel(screen);
        this.add(gamePanel);
        this.setTitle("Aspon E");
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        gamePanel.setPreferredSize(new Dimension(800, 800)); // the size of the map picture
        this.pack();
        this.setLocation((screen.width - this.getWidth())/2, (screen.height - this.getHeight())/2); //centering the window
        this.setVisible(true);
        //this.setExtendedState(MAXIMIZED_BOTH);

    }
}
