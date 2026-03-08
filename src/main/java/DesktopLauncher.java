import Game.MainGame;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

import static DataLogic.Constants.*;

public class DesktopLauncher {

    public static void main(String[] args) {

        Lwjgl3ApplicationConfiguration config =
            new Lwjgl3ApplicationConfiguration();

        config.setTitle("Game");
        config.setWindowedMode(GRID_WIDTH*GRID_SIZE, GRID_HEIGHT*GRID_SIZE);

        new Lwjgl3Application(new MainGame(), config);
    }

}