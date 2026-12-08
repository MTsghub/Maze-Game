package application;

import javafx.scene.input.KeyEvent;

/**
 * Handles keyboard input, moves the player one tile at a time,
 * blocks moves into walls or off the grid, and detects reaching the exit.
 */
public class PlayerController {

    public static final int MAZE_SIZE = 21;

    private final Maze maze;
    private final Player player;
    private final Runnable onWin;  
    private boolean gameOver = false;

    public PlayerController(Maze maze, Player player, Runnable onWin) {
        this.maze = maze;
        this.player = player;
        this.onWin = onWin;
    }

    /** Processes keyboard input. Attach it to the game scene:*/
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
                return;            
        }
        event.consume();         
    }

    public void movePlayer(int dx, int dy) {
        int newX = player.getGridX() + dx;
        int newY = player.getGridY() + dy;

        if (isValidMove(newX, newY)) {
            player.setPosition(newX, newY);  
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