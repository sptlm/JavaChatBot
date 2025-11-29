package view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class ChatView {
    private final BorderPane root = new BorderPane();
    private final TextArea chatArea = new TextArea();
    private final TextField inputField = new TextField();
    private final Button sendButton = new Button("Отправить");

    public ChatView() {
        chatArea.setEditable(false);
        chatArea.setWrapText(true);

        inputField.setPromptText("Введите команду (list, weather <город>, exchange <валюта>, quit)...");

        HBox inputBox = new HBox(5, inputField, sendButton);
        HBox.setHgrow(inputBox, Priority.ALWAYS);
        inputField.setMaxWidth(200);
        inputBox.setPadding(new Insets(5));

        root.setCenter(chatArea);
        root.setBottom(inputBox);
    }

    public BorderPane getRoot() {
        return root;
    }

    public TextArea getChatArea() {
        return chatArea;
    }

    public TextField getInputField() {
        return inputField;
    }

    public Button getSendButton() {
        return sendButton;
    }
}
