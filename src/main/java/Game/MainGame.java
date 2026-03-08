package Game;

import Screens.*;
import Screens.ScreenManager;
import com.badlogic.gdx.Game;

import static DataLogic.StringConstants.*;

public class MainGame extends Game {

    public ScreenManager screenManager;

    public MainGame() {
        screenManager = new ScreenManager(this);
    }

    @Override
    public void create() {
        screenManager = new ScreenManager(this);
        screenManager.addScreen(MENU_SCREEN, new MenuScreen(this));
        screenManager.addScreen(GAME_SCREEN, new GameScreen(this));
        screenManager.addScreen(HIGHSCORE_SCREEN, new HighScoreScreen(this));
        screenManager.addScreen(GAME_OVER_SCREEN, new GameOverScreen(this));

        screenManager.setScreen(MENU_SCREEN);
    }


    public void startGame() {
        screenManager.setScreen(GAME_SCREEN);
    }

    public void endGame(int finalScore){
        GameOverScreen gameOverScreen = (GameOverScreen) screenManager.getScreen(GAME_OVER_SCREEN);
        gameOverScreen.setFinalScore(finalScore);
        screenManager.setScreen(GAME_OVER_SCREEN);
    }
}