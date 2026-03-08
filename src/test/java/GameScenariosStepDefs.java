import Game.GameState;
import Game.Snake;
import com.badlogic.gdx.math.Vector2;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Before;


import static org.junit.jupiter.api.Assertions.*;
import static DataLogic.Constants.*;
import static DataLogic.Constants.Direction.*;

public class GameScenariosStepDefs {
    GameState gameState;

    Vector2 originalSnakePos;

    @Before
    public void setup(){
        gameState = new GameState();
        originalSnakePos = gameState.getSnake().getHeadPosition();
    }

    @Given("Snake is moving to right")
    public void snakeIsMovingToRight() {
        assertEquals(RIGHT, gameState.getSnake().getDirection());
    }

    @When("Game updates one step")
    public void gameUpdatesOneStep() {
        gameState.update(originalTimeStep+0.01f);
    }

    @Then("Snake moves one tile to right")
    public void snakeMovesOneTileToRight() {
        assertEquals(
            originalSnakePos,
            gameState.getSnake().getHeadPosition().add(-1,0)
        );
    }

    @And("Apple is right of snake head")
    public void appleIsRightOfSnakeHead() {
        gameState.moveFoodTo(
            gameState.getSnake().getHeadPosition().add(1,0)
        );
        Vector2 applePos = gameState.getFood();
        assertEquals(
            gameState.getSnake().getHeadPosition().add(1,0),
            applePos
        );
    }

    @And("Snake length is {int}")
    public void snakeLengthIs(int arg0) {
        assertEquals(arg0, gameState.getSnake().getLength());
    }

    @And("Score is {int}")
    public void scoreIs(int arg0) {
        assertEquals(arg0, gameState.getScore());
    }

    @And("Apple disappears")
    public void appleDisappears() {
        assertNotEquals(gameState.getFood(), gameState.getSnake().getHeadPosition());
    }

    @And("Apple should spawn in a random position on an empty tile")
    public void appleShouldSpawnInARandomPositionOnAnEmptyTile() {
        assertNotEquals(gameState.getFood(), gameState.getSnake().getHeadPosition());
        assertFalse(gameState.getSnake().getBody().contains(gameState.getFood()));
    }

    @And("Score becomes {int}")
    public void scoreBecomes(int arg0) {
        assertEquals(arg0, gameState.getScore());
    }

    @Given("Wall is in front of snake")
    public void wallIsInFrontOfSnake() {
        gameState = new GameState(GRID_WIDTH-WALL_THICKNESS-1, GRID_HEIGHT / 2);
        originalSnakePos = gameState.getSnake().getHeadPosition();
        Vector2 newHeadPos = gameState.getSnake().getNewHeadPosition();
        assertTrue(gameState.isWall(newHeadPos));
    }

    @Given("Snake body is in front of snake")
    public void snakeBodyIsInFrontOfSnake() {
        // originally snake is length 3 moving right, we just loop around from to back to front
        Snake snake = gameState.getSnake();
        snake.move(true);
        snake.changeDirection(UP);
        snake.move(true);
        snake.changeDirection(LEFT);
        snake.move(true);
        snake.changeDirection(DOWN);
        assertTrue(gameState.getSnake().getBody().contains(gameState.getSnake().getNewHeadPosition()));
    }


    @Then("The game ends")
    public void theGameEnds() {
        assertTrue(gameState.isGameOver());
    }






}
