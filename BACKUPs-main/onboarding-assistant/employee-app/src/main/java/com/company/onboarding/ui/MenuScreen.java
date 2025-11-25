package com.company.onboarding.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import com.company.onboarding.App;

public class MenuScreen {
    
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    
    private Scene scene;
    private App app;
    
    public MenuScreen(App app, String userName) {
        this.app = app;
        createScene(userName);
    }
    
    private void createScene(String userName) {
        VBox root = new VBox(30);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(50, 50, 50, 50));
        root.setStyle("-fx-background-color: white;");
        
        // Personalized greeting
        Label greetingLabel = new Label("Welcome, " + userName + "! 👋");
        greetingLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        greetingLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        
        Label subtitleLabel = new Label("What would you like to set up today?");
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        subtitleLabel.setStyle("-fx-text-fill: #666666;");
        
        // Main setup options
        HBox setupOptions = new HBox(30);
        setupOptions.setAlignment(Pos.CENTER);
        
        // Laptop setup card
        VBox laptopCard = createSetupCard(
            "💻", 
            "Laptop Setup", 
            "Configure your work laptop\n(Windows, Mac, or Linux)",
            e -> app.showOSSelection("laptop")
        );
        
        // Phone setup card
        VBox phoneCard = createSetupCard(
            "📱", 
            "Phone Setup", 
            "Set up your company phone\n(iPhone or Android)",
            e -> app.showOSSelection("phone")
        );
        
        setupOptions.getChildren().addAll(laptopCard, phoneCard);
        
        // Additional resources section
        Label resourcesLabel = new Label("Additional Resources");
        resourcesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        resourcesLabel.setStyle("-fx-text-fill: #333333;");
        resourcesLabel.setPadding(new Insets(30, 0, 10, 0));
        
        HBox resourceButtons = new HBox(20);
        resourceButtons.setAlignment(Pos.CENTER);
        
        Button faqButton = createSmallButton("❓ FAQ", e -> showPlaceholder("FAQ"));
        Button resourcesButton = createSmallButton("📚 Resources", e -> showPlaceholder("Resources"));
        Button supportButton = createSmallButton("🆘 IT Support", e -> showPlaceholder("IT Support"));
        
        resourceButtons.getChildren().addAll(faqButton, resourcesButton, supportButton);
        
        root.getChildren().addAll(
            greetingLabel, 
            subtitleLabel, 
            setupOptions,
            resourcesLabel,
            resourceButtons
        );
        
        scene = new Scene(root, 1000, 700);
    }
    
    private VBox createSetupCard(String icon, String title, String description, javafx.event.EventHandler<javafx.event.ActionEvent> action) {
        VBox card = new VBox(20);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40));
        card.setPrefSize(350, 280);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #e0e0e0;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 15;" +
            "-fx-background-radius: 15;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);"
        );
        
        // Icon
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 60));
        
        // Title
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #333333;");
        
        // Description
        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        descLabel.setStyle("-fx-text-fill: #666666;");
        descLabel.setAlignment(Pos.CENTER);
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(300);
        
        // Setup button
        Button setupButton = new Button("Start Setup");
        setupButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        setupButton.setPrefSize(200, 50);
        setupButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 25;" +
            "-fx-cursor: hand;"
        );
        
        setupButton.setOnMouseEntered(e -> 
            setupButton.setStyle(
                "-fx-background-color: " + SECONDARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 25;" +
                "-fx-cursor: hand;"
            )
        );
        
        setupButton.setOnMouseExited(e -> 
            setupButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 25;" +
                "-fx-cursor: hand;"
            )
        );
        
        setupButton.setOnAction(action);
        
        card.getChildren().addAll(iconLabel, titleLabel, descLabel, setupButton);
        
        // Hover effect for card
        card.setOnMouseEntered(e -> 
            card.setStyle(
                "-fx-background-color: #f9f9f9;" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;" +
                "-fx-effect: dropshadow(gaussian, rgba(251,86,62,0.3), 15, 0, 0, 5);"
            )
        );
        
        card.setOnMouseExited(e -> 
            card.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #e0e0e0;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);"
            )
        );
        
        return card;
    }
    
    private Button createSmallButton(String text, javafx.event.EventHandler<javafx.event.ActionEvent> action) {
        Button button = new Button(text);
        button.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        button.setPrefSize(160, 40);
        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: " + PRIMARY_COLOR + ";" +
            "-fx-border-width: 2;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> 
            button.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: white;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;" +
                "-fx-cursor: hand;"
            )
        );
        
        button.setOnMouseExited(e -> 
            button.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: " + PRIMARY_COLOR + ";" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;" +
                "-fx-cursor: hand;"
            )
        );
        
        button.setOnAction(action);
        
        return button;
    }
    
    private void showPlaceholder(String feature) {
        System.out.println("Opening " + feature + " (feature coming soon)");
        // TODO: Implement these features in future updates
    }
    
    public Scene getScene() {
        return scene;
    }
}
