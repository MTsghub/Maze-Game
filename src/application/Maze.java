package application;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Maze {

    public static final int TILE_SIZE = 25;
    public static final int SIZE = 21;

    // 1 = Wall, 0 = Path

	private int[][] maze = {
	    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
	    {1,0,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,1,3,1},
	    {1,0,1,0,1,0,1,1,1,0,1,0,1,0,1,0,1,0,1,0,1},
	    {1,0,0,0,1,0,0,0,1,0,0,0,1,0,1,0,0,0,1,0,1},
	    {1,0,1,1,1,1,1,0,1,1,1,0,1,0,1,1,1,0,1,0,1},
	    {1,0,0,0,0,0,1,0,0,0,1,0,0,0,0,0,1,0,1,0,1},
	    {1,0,1,1,1,0,1,1,1,0,1,1,1,1,1,0,1,0,0,0,1},
	    {1,0,0,0,1,0,0,0,1,0,0,0,0,0,1,0,0,0,1,1,1},
	    {1,0,1,0,1,1,1,0,1,0,1,1,1,0,1,1,1,1,1,1,1},
	    {1,0,1,0,0,0,1,0,0,0,0,0,1,0,0,0,0,0,0,0,1},
	    {1,0,1,1,1,0,1,1,1,0,1,0,1,1,1,0,1,1,1,0,1},
	    {1,0,0,0,1,0,0,0,0,0,1,0,0,0,1,0,0,0,1,0,1},
	    {1,1,1,0,1,1,1,1,1,0,1,1,1,0,1,1,1,0,1,0,1},
	    {1,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,1},
	    {1,0,1,1,1,1,1,0,1,1,1,0,1,1,1,0,1,1,1,0,1},
	    {1,0,0,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,1,0,1},
	    {1,1,1,0,1,0,1,1,1,0,1,1,1,0,1,1,1,0,1,0,1},
	    {1,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,1},
	    {1,0,1,0,1,1,1,0,1,1,1,0,1,1,1,0,1,1,1,0,1},
	    {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
	    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
	};

    private int startX = 1;
    private int startY = 19;

    private int exitX = 19;
    private int exitY = 1;

    public void drawMaze(Pane pane) {

        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {

                Rectangle tile = new Rectangle(
                    x * TILE_SIZE,
                    y * TILE_SIZE,
                    TILE_SIZE,
                    TILE_SIZE
                );

                if (maze[y][x] == 1) {
                    tile.setFill(Color.DARKSLATEGRAY);
                } else {
                    tile.setFill(Color.WHITE);
                }

                tile.setStroke(Color.LIGHTGRAY);

                pane.getChildren().add(tile);
            }
        }

        // Draw the exit
        Rectangle exit = new Rectangle(
            exitX * TILE_SIZE,
            exitY * TILE_SIZE,
            TILE_SIZE,
            TILE_SIZE
        );

        exit.setFill(Color.LIMEGREEN);
        pane.getChildren().add(exit);
    }

    public boolean isWall(int x, int y) {
        return maze[y][x] == 1;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public int getExitX() {
        return exitX;
    }

    public int getExitY() {
        return exitY;
    }
}
