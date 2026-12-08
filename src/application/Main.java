

package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create maze
        Maze maze = new Maze();

        Pane gamePane = new Pane();

        maze.drawMaze(gamePane);

        // Create player
        Player player = new Player(
            maze.getStartX(),
            maze.getStartY(),
            Maze.TILE_SIZE
        );

        // Add player
        gamePane.getChildren().add(player.getShape());

        // Handle player control
        PlayerController controller =
            new PlayerController(maze, player, () -> {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Maze Game");
                alert.setHeaderText("You Win!");
                alert.setContentText("Congratulations! You completed the maze!");
                alert.show();

            });

        // Keyboard controls
        Scene scene = new Scene(gamePane, 600, 600);

        scene.setOnKeyPressed(event -> {
            controller.handleKeyPress(event);
        });

        primaryStage.setTitle("Maze Game");
        primaryStage.setScene(scene);
        primaryStage.show();

        gamePane.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
