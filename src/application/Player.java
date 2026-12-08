package application;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * The player character: where it is on the maze grid and the circle drawn for it.
 *
 * Grid coordinates (gridX, gridY) are tile positions, not pixels.
 * gridX = column, gridY = row, matching the team convention maze[y][x].
 *
 * Owner: William Duran
 */
public class Player {

    private final int tileSize;   // pixels per tile
    private int gridX;            // current column
    private int gridY;            // current row
    private Circle shape;         // what gets drawn on screen

    public Player(int startX, int startY, int tileSize) {
        this.gridX = startX;
        this.gridY = startY;
        this.tileSize = tileSize;
        createPlayer();
    }

    /** Creates the visual character (a blue circle) and places it on its start tile. */
    public Circle createPlayer() {
        shape = new Circle(tileSize * 0.35);
        shape.setFill(Color.web("#2563EB"));
        updatePlayerPosition();
        return shape;
    }

    /** Moves the circle on screen to match gridX / gridY, centred in its tile. */
    public void updatePlayerPosition() {
        shape.setCenterX(gridX * tileSize + tileSize / 2.0);
        shape.setCenterY(gridY * tileSize + tileSize / 2.0);
    }

    /** Puts the player on a tile and redraws it there. */
    public void setPosition(int x, int y) {
        this.gridX = x;
        this.gridY = y;
        updatePlayerPosition();
    }

    public int getGridX() { return gridX; }

    public int getGridY() { return gridY; }

    /** The circle to add to the game Pane. */
    public Circle getShape() { return shape; }
}