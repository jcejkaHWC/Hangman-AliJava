package hangman;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Hello from Gradle + Git!");
        Button button = new Button("Click me");

        button.setOnAction(e -> label.setText("Works perfectly!"));

        VBox root = new VBox(10, label, button);
        Scene scene = new Scene(root, 400, 300);

        primaryStage.setTitle("Proper Setup");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}