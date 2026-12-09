

package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class Main extends Application {

    private int currentLevel = 1;

    private Pane gamePane;
    private Label levelLabel;
    private PlayerController controller;
    private Stage primaryStage;
    private Scene gameScene;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        showMainMenu(primaryStage);
        primaryStage.show();
    }

    // Main Menu
    public void showMainMenu(Stage primaryStage) {

        primaryStage.setTitle("Maze Game");

        Label title = new Label("M A Z E");
        title.setStyle(
            "-fx-font-size: 48px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label subtitle = new Label("Find your way out.");
        subtitle.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-text-fill: #94a3b8;"
        );

        Button startGame = new Button("START GAME");
        styleButton(startGame);

        Label instructions =
            new Label("Use arrow keys to navigate");

        instructions.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #64748b;"
        );

        VBox root = new VBox();

        root.getChildren().addAll(
            title, subtitle, startGame, instructions
        );

        root.setAlignment(Pos.CENTER);
        root.setSpacing(25);
        root.setStyle("-fx-background-color: #10141e;");

        Scene scene = new Scene(root, 600, 600);
        primaryStage.setScene(scene);

        startGame.setOnAction(e -> {
            startGame(primaryStage);
        });
    }

    // Gameplay Screen
    public void startGame(Stage primaryStage) {

        currentLevel = 1;

        // Create the game area
        gamePane = new Pane();

        gamePane.setPrefSize(
            Maze.SIZE * Maze.TILE_SIZE,
            Maze.SIZE * Maze.TILE_SIZE
        );

        gamePane.setMinSize(
            Maze.SIZE * Maze.TILE_SIZE,
            Maze.SIZE * Maze.TILE_SIZE
        );

        gamePane.setMaxSize(
            Maze.SIZE * Maze.TILE_SIZE,
            Maze.SIZE * Maze.TILE_SIZE
        );

        gamePane.setFocusTraversable(true);

        // Level label
        levelLabel = new Label("LEVEL 1");

        levelLabel.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        // Layout
        VBox root = new VBox();

        root.getChildren().addAll(levelLabel, gamePane);

        root.setAlignment(Pos.CENTER);
        root.setSpacing(15);
        root.setStyle("-fx-background-color: #10141e;");

        gameScene = new Scene(root, 600, 600);

        // Keyboard controls
        gameScene.setOnKeyPressed(event -> {
            if (controller != null) {
                controller.handleKeyPress(event);
            }
        });

        primaryStage.setTitle("Maze Game");
        primaryStage.setScene(gameScene);

        // Load first level
        loadLevel();

        gamePane.requestFocus();
    }

    // Generate and load a level
    private void loadLevel() {

        // Update level label
        levelLabel.setText("LEVEL " + currentLevel);

        // Clear previous maze
        gamePane.getChildren().clear();

        // Generate a random maze
        Maze maze = new Maze(currentLevel);

        maze.drawMaze(gamePane);

        // Create player
        Player player = new Player(
            maze.getStartX(),
            maze.getStartY(),
            Maze.TILE_SIZE
        );

        gamePane.getChildren().add(player.getShape());

        // Create player controller
        controller = new PlayerController(
            maze,
            player,
            () -> {

                if (currentLevel < 3) {

                    currentLevel++;

                    loadLevel();

                } else {

                    showWinScreen(primaryStage);

                }
            }
        );

        // Return keyboard focus to game
        gamePane.requestFocus();
    }

    // Winning Screen
    public void showWinScreen(Stage primaryStage) {

        Label title = new Label("YOU WIN!");

        title.setStyle(
            "-fx-font-size: 48px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #34d399;"
        );

        Label subtitle = new Label(
            "You escaped all three mazes!"
        );

        subtitle.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-text-fill: #94a3b8;"
        );

        Button playAgain = new Button("PLAY AGAIN");
        Button mainMenu = new Button("MAIN MENU");

        styleButton(playAgain);
        styleButton(mainMenu);

        VBox root = new VBox();

        root.getChildren().addAll(
            title, subtitle, playAgain, mainMenu
        );

        root.setAlignment(Pos.CENTER);
        root.setSpacing(25);
        root.setStyle("-fx-background-color: #10141e;");

        Scene scene = new Scene(root, 600, 600);

        primaryStage.setTitle("Maze Game - Victory");
        primaryStage.setScene(scene);

        playAgain.setOnAction(e -> {
            startGame(primaryStage);
        });

        mainMenu.setOnAction(e -> {
            showMainMenu(primaryStage);
        });
    }

    // Shared Button Styling
    public void styleButton(Button button) {

        String normalStyle =
            "-fx-background-color: #2563eb;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;";

        String hoverStyle =
            "-fx-background-color: #1d4ed8;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;";

        button.setPrefSize(220, 50);
        button.setStyle(normalStyle);

        button.setOnMouseEntered(e -> {
            button.setStyle(hoverStyle);
        });

        button.setOnMouseExited(e -> {
            button.setStyle(normalStyle);
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}

    }
}
