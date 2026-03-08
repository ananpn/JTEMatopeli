package Game;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

import DataLogic.Constants.*;

import static DataLogic.Constants.Direction.*;

public class Snake {



    private ArrayList<Vector2> body;
    private Direction currentDirection = RIGHT;
    private Direction previousDirection = RIGHT;

    public Snake(int startX, int startY) {
        body = new ArrayList<>();
        body.add(new Vector2(startX, startY));
        body.add(new Vector2(startX-1, startY));
        body.add(new Vector2(startX-2, startY));

    }

    public ArrayList<Vector2> getBody() {
        return body;
    }

    public void changeDirection(Direction newDir) {
        // prevent reversing
        if ((previousDirection == Direction.UP && newDir == Direction.DOWN) ||
            (previousDirection == Direction.DOWN && newDir == Direction.UP) ||
            (previousDirection == Direction.LEFT && newDir == RIGHT) ||
            (previousDirection == RIGHT && newDir == Direction.LEFT)) {
            return;
        }
        currentDirection = newDir;
    }

    public void move(boolean grow) {
        Vector2 newHead = getNewHeadPosition();
        previousDirection = currentDirection;
        body.addFirst(newHead);

        if(!grow) {
            body.removeLast();
        }
    }

    public Vector2 getHeadPosition() {
        return body.getFirst().cpy();
    }

    public boolean contains(Vector2 pos) {
        return body.contains(pos);
    }

    public Vector2 getNewHeadPosition() {
        Vector2 newHead = getHeadPosition();
        switch(currentDirection) {
            case UP -> newHead.y += 1;
            case RIGHT -> newHead.x += 1;
            case DOWN -> newHead.y -= 1;
            case LEFT -> newHead.x -= 1;
        }
        return newHead;
    }


    public int getLength(){
        return body.size();
    }

    public Direction getDirection() {
        return currentDirection;
    }
}
