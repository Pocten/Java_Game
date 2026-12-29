import View.GameFrame;
import lombok.Data;

import java.io.IOException;
import java.util.logging.Logger;


public class Main {
    private static final Logger logger = Logger.getGlobal();

    //start the game
    public static void main(String[] args) throws IOException {
        logger.info("The game has begun");
        GameFrame frame = new GameFrame();
    }
}
