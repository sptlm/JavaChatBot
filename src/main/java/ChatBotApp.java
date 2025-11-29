import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import service.ChatBot;
import view.ChatView;
import view.StartUpView;

public class ChatBotApp extends Application {

    private final ChatBot chatBot = new ChatBot();
    private Scene scene;

    @Override
    public void start(Stage stage) {
        StartUpView startUpView = new StartUpView();
        scene = new Scene(startUpView.getRoot(), 600, 400);

        startUpView.getStartButton().setOnAction(e -> showChatView());

        stage.setTitle("Чат-бот \"Бутерброд\"");
        stage.setScene(scene);
        stage.show();
    }

    private void showChatView() {
        ChatView chatView = new ChatView();
        scene.setRoot(chatView.getRoot());

        appendBotMessage(chatView, "Привет! Введите 'list' для списка команд.");

        chatView.getSendButton().setOnAction(e -> handleSend(chatView));
        chatView.getInputField().setOnAction(e -> handleSend(chatView));
    }

    private void handleSend(ChatView chatView) {
        String text = chatView.getInputField().getText().trim();
        if (text.isEmpty()) {
            return;
        }

        appendUserMessage(chatView, text);
        String response = chatBot.processMessage(text);

        if ("__QUIT__".equals(response)) {
            StartUpView startUpView = new StartUpView();
            scene.setRoot(startUpView.getRoot());
            startUpView.getStartButton().setOnAction(e -> showChatView());
            return;
        }

        appendBotMessage(chatView, response);
        chatView.getInputField().clear();
    }

    private void appendUserMessage(ChatView chatView, String message) {
        chatView.getChatArea().appendText("Вы: " + message + "\n");
    }

    private void appendBotMessage(ChatView chatView, String message) {
        chatView.getChatArea().appendText("Бот: " + message + "\n");
    }

    public static void main(String[] args) {
        launch(args);
    }
}