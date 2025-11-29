package view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class StartUpView {

    private final VBox root = new VBox(15);
    private final Button startButton = new Button("Старт");

    public StartUpView() {
        Label title = new Label("Добро пожаловать в чат-бот \"Бутерброд\"");

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(title, startButton);
    }

    public VBox getRoot() {
        return root;
    }

    public Button getStartButton() {
        return startButton;
    }
}
