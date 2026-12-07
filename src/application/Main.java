package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        showMainMenu(primaryStage);
        primaryStage.show();
    }

    // Main Menu
    public void showMainMenu(Stage primaryStage) {
        primaryStage.setTitle("Maze Game");

        // Title Formatting
        Label title = new Label("M A Z E");
        title.setStyle(
                "-fx-font-size: 48px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        // subtitle formatting
        Label subtitle = new Label("Find your way out.");
        subtitle.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-text-fill: #94a3b8;"
        );

        // Buttons
        Button startGame = new Button("START GAME");
        styleButton(startGame);

        // Instructions:
        Label instructions = new Label("Use arrow keys to navigate");
        instructions.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #64748b;"
        );

        // add all to the VBox container
        VBox root = new VBox();
        root.getChildren().addAll(
                title, subtitle, startGame, instructions
        );

        // Make everything be aligned and formated
        root.setAlignment(Pos.CENTER);
        root.setSpacing(25);
        root.setStyle("-fx-background-color: #10141e;");

        // Size and display
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setScene(scene);

        // When button pressed
        startGame.setOnAction(e -> {
            startGame(primaryStage);
        });
    }

    // Gameplay Screen
    public void startGame(Stage primaryStage) {
        primaryStage.setTitle("Maze Game - Playing");

        // create a new label
        Label label = new Label("Game Started");
        label.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-text-fill: white;"
        );

        VBox root = new VBox();
        root.getChildren().add(label);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setStyle("-fx-background-color: #10141e;");

        Scene scene = new Scene(root, 600, 600);
        primaryStage.setScene(scene);

        // Maze and player will be integrated here.
    }

    // Winning Screen
    public void showWinScreen(Stage primaryStage) {
        primaryStage.setTitle("Maze Game - Victory");

        Label title = new Label("YOU WIN!");
        title.setStyle(
                "-fx-font-size: 48px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #34d399;"
        );

        Label subtitle = new Label("You escaped the maze.");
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