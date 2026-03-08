package Screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.*;

import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.List;

import Game.MainGame;
import Game.HighScoresManager;
import Game.ScoreSerialized;

import static DataLogic.Constants.SCREEN_HEIGHT;
import static DataLogic.Constants.SCREEN_WIDTH;
import static DataLogic.StringConstants.HIGHSCORE_SCREEN;
import static DataLogic.StringConstants.MENU_SCREEN;

public class HighScoreScreen implements Screen {

    MainGame game;
    Stage stage;

    public HighScoreScreen(MainGame game) {
        this.game = game;
    }

    List<ScoreSerialized> scores = HighScoresManager.highScores;

    @Override
    public void show() {
        stage = new Stage(new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT));
        Gdx.input.setInputProcessor(stage);

        Skin skin = new Skin(Gdx.files.internal("uiskin.json"));

        // Fetch high scores
        HighScoresManager.readHighScores(); // make sure the list is loaded
        scores = HighScoresManager.highScores;

        // Title
        Label title = new Label("High Scores", skin);
        title.setFontScale(2f); // bigger font

        // Back button
        TextButton backButton = new TextButton("Back", skin);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.screenManager.setScreen(MENU_SCREEN);
            }
        });

        // Clear button
        TextButton clearButton = new TextButton("Clear High Scores", skin);
        clearButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                HighScoresManager.clearHighScores();
                HighScoresManager.readHighScores();
                game.screenManager.setScreen(HIGHSCORE_SCREEN);
            }
        });

        // Table to hold everything
        Table table = new Table();
        table.setFillParent(true);

        // Add title
        table.add(title).pad(20).row();


        if (scores.isEmpty()) {
            Label emptyLabel = new Label("No high scores", skin);
            table.add(emptyLabel).pad(5).row();
        } else {
            for (int i = 0; i < scores.size(); i++) {
                ScoreSerialized entry = scores.get(i);
                String text = String.format("%d. %s - %d pts (%s)",
                    i + 1,
                    entry.getPlayerName(),
                    entry.getScore(),
                    entry.dateToDisplayString()
                );
                Label scoreLabel = new Label(text, skin);
                table.add(scoreLabel).pad(5).row();
            }
        }

        // Add back button at the bottom
        table.add(backButton).padTop(20).row();
        table.add(clearButton).padTop(20).row();

        // Add table to stage
        stage.addActor(table);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0,0,0,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int width, int height) {
        stage.getViewport().update(width,height,true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override public void dispose() {
        stage.dispose();
    }
}