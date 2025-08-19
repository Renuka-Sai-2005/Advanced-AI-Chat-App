import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalTime;

public class AdvancedAIChatApp extends Application {

    private TextArea chatArea;

    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label(getTimeBasedGreeting());
        titleLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: darkblue;");

        TextField inputField = new TextField();
        inputField.setPromptText("Type your question here...");

        Button askButton = new Button("Ask");
        Button clearButton = new Button("Clear Chat");

        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);

        askButton.setOnAction(e -> {
            String question = inputField.getText();
            if (!question.trim().isEmpty()) {
                String answer = getSmartAIResponse(question);
                chatArea.appendText("You: " + question + "\nAI: " + answer + "\n\n");
                inputField.clear();
            }
        });

        clearButton.setOnAction(e -> chatArea.clear());

        HBox buttonBox = new HBox(10, askButton, clearButton);
        buttonBox.setAlignment(Pos.CENTER);

        VBox layout = new VBox(10, titleLabel, inputField, buttonBox, chatArea);
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #f0f8ff;");

        Scene scene = new Scene(layout, 550, 450);
        primaryStage.setTitle("JavaFX AI Chat - Advanced");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Time-based greeting
    private String getTimeBasedGreeting() {
        LocalTime now = LocalTime.now();
        if (now.isBefore(LocalTime.NOON)) {
            return "Good morning! Ask me anything.";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            return "Good afternoon! I'm here to help.";
        } else {
            return "Good evening! Let's chat.";
        }
    }

    // Enhanced simulated AI response
    private String getSmartAIResponse(String prompt) {
        prompt = prompt.toLowerCase();

        // Sentiment detection
        if (prompt.contains("sad") || prompt.contains("upset") || prompt.contains("depressed")) {
            return "I'm sorry you're feeling that way. Want to talk about it?";
        } else if (prompt.contains("happy") || prompt.contains("excited") || prompt.contains("great")) {
            return "That's wonderful to hear! Keep the good vibes going.";
        }

        // Keyword-based responses
        if (prompt.contains("hello")) {
            return "Hi there! How can I assist you today?";
        } else if (prompt.contains("weather")) {
            return "I'm not connected to live data, but I hope it's sunny where you are!";
        } else if (prompt.contains("your name")) {
            return "I'm your friendly AI assistant, built with JavaFX.";
        } else if (prompt.contains("time")) {
            return "It's currently " + LocalTime.now().withNano(0).toString();
        }

        // Default fallback
        return "That's an interesting question. Let's explore it together.";
    }

    public static void main(String[] args) {
        launch(args);
    }
}
