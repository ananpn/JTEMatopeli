package Screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;

import static DataLogic.Constants.Direction.*;
import static DataLogic.Constants.*;
import Game.MainGame;
import Game.GameState;

public class GameScreen implements Screen {

    private final MainGame game;
    private GameState gameState;
    private ShapeRenderer renderer;
    private FitViewport viewport;

    public GameScreen(MainGame game) {
        this.game = game;
        this.gameState = new GameState(); // initial grid
    }

    @Override
    public void show() {
        renderer = new ShapeRenderer();

        // Viewport matches game grid size
        viewport = new FitViewport(GRID_WIDTH * GRID_SIZE, GRID_HEIGHT * GRID_SIZE);

        // Keyboard input
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                switch (keycode) {
                    case Input.Keys.UP -> gameState.changeSnakeDirection(UP);
                    case Input.Keys.DOWN -> gameState.changeSnakeDirection(DOWN);
                    case Input.Keys.LEFT -> gameState.changeSnakeDirection(LEFT);
                    case Input.Keys.RIGHT -> gameState.changeSnakeDirection(RIGHT);
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        // Clear screen
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Update game logic
        gameState.update(delta);

        // Apply viewport & camera
        viewport.apply();
        renderer.setProjectionMatrix(viewport.getCamera().combined);

        // Draw everything
        renderer.begin(ShapeRenderer.ShapeType.Filled);
        drawWalls();
        drawSnake();
        drawFood();
        renderer.end();

        // Check game over
        if (gameState.isGameOver()) endGame();
    }

    private void drawWalls() {
        renderer.setColor(0.35f, 0.25f, 0.05f, 1);
        // bottom
        renderer.rect(0, 0, GRID_WIDTH * GRID_SIZE, WALL_THICKNESS * GRID_SIZE);
        // top
        renderer.rect(0, (GRID_HEIGHT - WALL_THICKNESS) * GRID_SIZE,
            GRID_WIDTH * GRID_SIZE, WALL_THICKNESS * GRID_SIZE);
        // left
        renderer.rect(0, 0, WALL_THICKNESS * GRID_SIZE, GRID_HEIGHT * GRID_SIZE);
        // right
        renderer.rect((GRID_WIDTH - WALL_THICKNESS) * GRID_SIZE, 0,
            WALL_THICKNESS * GRID_SIZE, GRID_HEIGHT * GRID_SIZE);
    }

    private void drawSnake() {
        int padding = GRID_SIZE / 10;
        int index = 0;
        for (Vector2 block : gameState.getSnake().getBody()) {
            if (index == 0) renderer.setColor(0, 1, 0, 1);
            else renderer.setColor(0.05f, 0.8f, 0.15f, 1);

            renderer.rect(
                block.x * GRID_SIZE + (index == 0 ? 0 : padding / 2),
                block.y * GRID_SIZE + (index == 0 ? 0 : padding / 2),
                GRID_SIZE - (index == 0 ? 0 : padding),
                GRID_SIZE - (index == 0 ? 0 : padding)
            );
            index++;
        }
    }

    private void drawFood() {
        renderer.setColor(1, 0, 0, 1);
        Vector2 food = gameState.getFood();
        renderer.rect(food.x * GRID_SIZE, food.y * GRID_SIZE, GRID_SIZE, GRID_SIZE);
    }

    private void endGame() {
        game.endGame(gameState.getScore());
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override
    public void dispose() {
        renderer.dispose();
        gameState = new GameState();
    }
}