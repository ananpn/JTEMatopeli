package Screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.Game;

import java.util.HashMap;

public class ScreenManager {

    private final Game game;
    private static final HashMap<String, Screen> screens = new HashMap<>();

    public ScreenManager(Game game) {
        this.game = game;
    }

    public void addScreen(String name, Screen screen) {
        screens.put(name, screen);
    }

    public void setScreen(String name) {
        Screen current = game.getScreen();
        if(current != null) current.dispose();

        Screen next = screens.get(name);
        if(next != null) game.setScreen(next);
    }

    public Screen getScreen(String name) {
        return screens.get(name);
    }
}