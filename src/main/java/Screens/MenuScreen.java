package Screens;

import Game.MainGame;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

import static DataLogic.Constants.SCREEN_HEIGHT;
import static DataLogic.Constants.SCREEN_WIDTH;
import static DataLogic.StringConstants.*;

public class MenuScreen implements Screen {

    TextButton startButton;
    TextButton highScoreButton;
    TextButton exitButton;

    MainGame game;
    Stage stage;

    public MenuScreen(MainGame game) {
        this.game = game;
    }

    @Override
    public void show() {

        stage = new Stage(new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT));
        Gdx.input.setInputProcessor(stage);

        Skin skin = new Skin(Gdx.files.internal("uiskin.json"));

        startButton = new TextButton("Start Game", skin);
        highScoreButton = new TextButton("High Scores", skin);
        exitButton = new TextButton("Exit", skin);

        Table table = new Table();
        table.setFillParent(true);

        table.add(startButton).pad(10).row();
        table.add(highScoreButton).pad(10).row();
        table.add(exitButton).pad(10).row();

        stage.addActor(table);


        startButton.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.startGame();
                //startGame();
            }
        });

        highScoreButton.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                goToHighScore();
            }
        });

        exitButton.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                exitApplication();
            }
        });
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0,0,0,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override public void dispose() {
        stage.dispose();
    }

    public void startGame(){
        game.screenManager.setScreen(GAME_SCREEN);
    }

    public void goToHighScore(){
        game.screenManager.setScreen(HIGHSCORE_SCREEN);
    }

    public void exitApplication(){
        Gdx.app.exit();
    }
}