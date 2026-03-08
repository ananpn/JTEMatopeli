package Screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.Date;
import Game.*;

import static DataLogic.Constants.SCREEN_HEIGHT;
import static DataLogic.Constants.SCREEN_WIDTH;
import static DataLogic.StringConstants.MENU_SCREEN;

public class GameOverScreen implements Screen {

    private MainGame game;
    private Stage stage;
    private int finalScore; // store score dynamically

    private TextField nameField;
    private TextButton saveButton;

    public GameOverScreen(MainGame game) {
        this.game = game;
    }

    public void setFinalScore(int score) {
        this.finalScore = score;
        if(stage != null) {
            updateUI();
        }
    }

    private void updateUI() {
        stage.clear();

        Skin skin = new Skin(Gdx.files.internal("uiskin.json"));
        Table table = new Table();
        table.setFillParent(true);

        // Labels
        Label title = new Label("Game Over", skin);
        Label scoreLabel = new Label("Score: " + finalScore, skin);

        // Buttons
        TextButton backButton = new TextButton("Back to Menu", skin);
        backButton.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.screenManager.setScreen(MENU_SCREEN);
            }
        });

        table.add(title).pad(20).row();
        table.add(scoreLabel).pad(10).row();

        // Check if player can enter high score
        HighScoresManager.readHighScores();
        if(HighScoresManager.checkNewScore(finalScore)) {

            Label newScoreLabel = new Label("New High Score! Enter your name:", skin);
            nameField = new TextField("", skin);
            saveButton = new TextButton("Save", skin);

            // Save action
            saveButton.addListener(new ClickListener(){
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    saveScoreAndReturn();
                }
            });

            // Optional: Enter key also saves
            stage.setKeyboardFocus(nameField);
            stage.addListener(new InputListener(){
                @Override
                public boolean keyTyped(InputEvent event, char character) {
                    if(character == '\r' || character == '\n'){
                        saveScoreAndReturn();
                        return true;
                    }
                    return false;
                }
            });

            table.add(newScoreLabel).pad(10).row();
            table.add(nameField).pad(10).row();
            table.add(saveButton).pad(10).row();
        }

        table.add(backButton).pad(20).row();
        stage.addActor(table);
    }

    private void saveScoreAndReturn() {
        String playerName = nameField.getText().trim();
        if(playerName.isEmpty()) playerName = "Anonymous";

        HighScoresManager.saveNewScore(new ScoreSerialized(
            finalScore,
            playerName,
            new Date()
        ));

        game.screenManager.setScreen(MENU_SCREEN);
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT));
        Gdx.input.setInputProcessor(stage);
        updateUI();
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
}