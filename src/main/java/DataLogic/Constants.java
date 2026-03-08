package DataLogic;

public class Constants {
    public static final int GRID_WIDTH = 20;
    public static final int GRID_HEIGHT = 15;
    public static final int GRID_SIZE = 40;

    public static final int SCREEN_WIDTH = Constants.GRID_WIDTH*Constants.GRID_SIZE;
    public static final int SCREEN_HEIGHT = Constants.GRID_HEIGHT*Constants.GRID_SIZE;

    public static final float originalTimeStep = 0.15f;

    public static final int WALL_THICKNESS = 1;

    public static enum Direction { UP, DOWN, LEFT, RIGHT }

    /**
     * Maximum number of high scores
     */
    public static final int MAX_HIGH_SCORES = 10;

    public static final String HIGH_SCORE_FILE = "highscores.dat";

    public static final String HIGH_SCORE_FILE_TESTING = "highscores_test.dat";
}
