package Game;

import com.badlogic.gdx.math.Vector2;

import static DataLogic.Constants.*;

public class GameState {

    private Snake snake;
    private Vector2 food;
    private int score = 0;
    private boolean isGameOver = false;

    private float moveTimer = 0f;
    private final float moveInterval = originalTimeStep;

    public GameState() {
        snake = new Snake(GRID_WIDTH / 2, GRID_HEIGHT / 2);
        spawnFood();
        isGameOver = false;
    }

    public GameState(int startX, int startY) {
        snake = new Snake(startX, startY);
        spawnFood();
        isGameOver = false;
    }


    public void update(float deltaTime) {
        if(isGameOver) return;

        moveTimer += deltaTime;
        if(moveTimer >= moveInterval) {
            updateSnake();
            moveTimer = 0f;
        }
    }

    private void updateSnake() {
        Vector2 nextHead = getNextHeadPosition();

        if(isWall(nextHead) || snake.contains(nextHead)
            /*
            nextHead.x < 0
                || nextHead.y < 0
                || nextHead.x >= gridWidth
                || nextHead.y >= gridHeight
                || snake.contains(nextHead)*/
        ) {
            isGameOver = true;
            return;
        }

        boolean grow = nextHead.epsilonEquals(food, 0.01f);
        snake.move(grow);

        if(grow) {
            score += 1;
            spawnFood();
        }
    }

    private Vector2 getNextHeadPosition() {
        return snake.getNewHeadPosition();
    }

    private void spawnFood() {
        do {
            int x = (int)(Math.random() * GRID_WIDTH);
            int y = (int)(Math.random() * GRID_HEIGHT);
            food = new Vector2(x, y);
        } while(snake.contains(food) || isWall(food));
    }

    // Getters for rendering
    public Snake getSnake() { return snake; }
    public Vector2 getFood() { return food; }
    public int getScore() { return score; }
    public boolean isGameOver() { return isGameOver; }

    // Allow Screens.GameScreen to change snake direction
    public void changeSnakeDirection(Direction newDirection) {
        snake.changeDirection(newDirection);
    }

    public void moveFoodTo(Vector2 newFood) {
        food = newFood;
    }

    public boolean isWall(Vector2 pos) {
        return pos.x < WALL_THICKNESS ||
            pos.y < WALL_THICKNESS ||
            pos.x >= GRID_WIDTH - WALL_THICKNESS ||
            pos.y >= GRID_HEIGHT - WALL_THICKNESS;
    }

}