package application;

import javafx.scene.input.KeyEvent;

/**
 * Handles keyboard input, moves the player one tile at a time,
 * blocks moves into walls or off the grid, and detects reaching the exit.
 *
 * Depends on Pedro's Maze class only through:
 *   isWall(x, y), getStartX(), getStartY(), getExitX(), getExitY()
 * Depends on Mohamed's code only through the onWin callback passed in.
 *
 * Owner: William Duran
 */
public class PlayerController {

    /** Maze is 21 x 21 tiles. Replace with maze.getWidth()/getHeight() if Pedro adds them. */
    public static final int MAZE_SIZE = 21;

    private final Maze maze;
    private final Player player;
    private final Runnable onWin;   // what to do when the player wins (e.g. show win screen)
    private boolean gameOver = false;

    /**
     * @param maze   Pedro's maze object
     * @param player the player created for this game
     * @param onWin  code to run once when the exit is reached,
     *               e.g. () -> showWinScreen(primaryStage)
     */
    public PlayerController(Maze maze, Player player, Runnable onWin) {
        this.maze = maze;
        this.player = player;
        this.onWin = onWin;
    }

    /**
     * Processes keyboard input. Attach it to the game scene:
     *   scene.setOnKeyPressed(controller::handleKeyPress);
     * Supports arrow keys and WASD.
     */
    public void handleKeyPress(KeyEvent event) {
        if (gameOver) {
            return;
        }

        switch (event.getCode()) {
            case UP:
            case W:
                movePlayer(0, -1);
                break;
            case DOWN:
            case S:
                movePlayer(0, 1);
                break;
            case LEFT:
            case A:
                movePlayer(-1, 0);
                break;
            case RIGHT:
            case D:
                movePlayer(1, 0);
                break;
            default:
                return;            // not a movement key: leave it for other handlers
        }
        event.consume();           // stop buttons from also reacting to the arrow key
    }

    /**
     * Tries to move the player by (dx, dy) tiles. Only moves if the target tile is valid.
     * dx: -1 left, +1 right.  dy: -1 up, +1 down.
     */
    public void movePlayer(int dx, int dy) {
        int newX = player.getGridX() + dx;
        int newY = player.getGridY() + dy;

        if (isValidMove(newX, newY)) {
            player.setPosition(newX, newY);   // also calls updatePlayerPosition()
            if (checkWin()) {
                gameOver = true;
                if (onWin != null) {
                    onWin.run();
                }
            }
        }
    }

    /**
     * Collision detection: a tile is valid if it is inside the grid and not a wall.
     * The bounds check comes first so we never ask the maze for a tile outside the array.
     */
    public boolean isValidMove(int x, int y) {
        if (x < 0 || y < 0 || x >= MAZE_SIZE || y >= MAZE_SIZE) {
            return false;
        }
        return !maze.isWall(x, y);
    }

    /** True if the player is standing on the exit tile. */
    public boolean checkWin() {
        return player.getGridX() == maze.getExitX()
            && player.getGridY() == maze.getExitY();
    }

    /** Puts the player back on the start tile. Mohamed's restartGame() can call this. */
    public void resetPlayer() {
        player.setPosition(maze.getStartX(), maze.getStartY());
        gameOver = false;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}