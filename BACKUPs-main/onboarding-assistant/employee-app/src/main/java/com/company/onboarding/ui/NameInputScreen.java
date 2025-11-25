package com.company.onboarding.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import com.company.onboarding.App;
import java.io.InputStream;

public class NameInputScreen {
    
    // Brand colors
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    private static final String ACCENT_COLOR = "#FDA295";
    
    private Scene scene;
    private App app;
    private TextField nameField;
    
    public NameInputScreen(App app) {
        this.app = app;
        createScene();
    }
    
    private void createScene() {
        // Main container
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ffffff;");
        
        // Logo
        VBox logoContainer = new VBox();
        logoContainer.setAlignment(Pos.CENTER);
        
        try {
            InputStream logoStream = getClass().getResourceAsStream("/images/company-logo.png");
            if (logoStream != null) {
                Image logoImage = new Image(logoStream);
                ImageView logo = new ImageView(logoImage);
                logo.setFitHeight(80);
                logo.setPreserveRatio(true);
                logoContainer.getChildren().add(logo);
            }
        } catch (Exception e) {
            // Fallback to text
            Label logoText = new Label("YOUR COMPANY");
            logoText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
            logoText.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
            logoContainer.getChildren().add(logoText);
        }
        
        // Title
        Label titleLabel = new Label("Welcome!");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");
        
        // Subtitle
        Label subtitleLabel = new Label("Let's get started with your onboarding");
        subtitleLabel.setFont(Font.font("Arial", 16));
        subtitleLabel.setStyle("-fx-text-fill: #7f8c8d;");
        
        // Question label
        Label questionLabel = new Label("What's your name?");
        questionLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 18));
        questionLabel.setStyle("-fx-text-fill: #34495e;");
        
        // Name input field
        nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setMaxWidth(400);
        nameField.setPrefHeight(45);
        nameField.setFont(Font.font("Arial", 16));
        nameField.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: " + ACCENT_COLOR + ";" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-padding: 10;"
        );
        
        // Focus effect
        nameField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused) {
                nameField.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-border-color: " + PRIMARY_COLOR + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-border-radius: 5;" +
                    "-fx-background-radius: 5;" +
                    "-fx-padding: 10;"
                );
            } else {
                nameField.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-border-color: " + ACCENT_COLOR + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-border-radius: 5;" +
                    "-fx-background-radius: 5;" +
                    "-fx-padding: 10;"
                );
            }
        });
        
        // Error label (hidden by default)
        Label errorLabel = new Label("Please enter your name");
        errorLabel.setFont(Font.font("Arial", 12));
        errorLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        errorLabel.setVisible(false);
        
        // Continue button
        Button continueButton = new Button("Continue");
        continueButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        continueButton.setPrefSize(200, 50);
        continueButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);"
        );
        
        // Button hover effect
        continueButton.setOnMouseEntered(e -> 
            continueButton.setStyle(
                "-fx-background-color: " + SECONDARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 3);"
            )
        );
        continueButton.setOnMouseExited(e -> 
            continueButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);"
            )
        );
        
        // Button action
        continueButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                errorLabel.setVisible(true);
                nameField.requestFocus();
            } else {
                app.setUserName(name);
                app.showMenuScreen();
            }
        });
        
        // Enter key also submits
        nameField.setOnAction(e -> continueButton.fire());
        
        // Back button
        Button backButton = new Button("← Back");
        backButton.setFont(Font.font("Arial", 14));
        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #7f8c8d;" +
            "-fx-cursor: hand;"
        );
        backButton.setOnMouseEntered(e -> 
            backButton.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: " + PRIMARY_COLOR + ";" +
                "-fx-cursor: hand;"
            )
        );
        backButton.setOnMouseExited(e -> 
            backButton.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #7f8c8d;" +
                "-fx-cursor: hand;"
            )
        );
        backButton.setOnAction(e -> app.showWelcomeScreen());
        
        // Add spacing
        VBox.setMargin(questionLabel, new Insets(20, 0, 0, 0));
        
        // Add all elements
        root.getChildren().addAll(
            logoContainer,
            titleLabel,
            subtitleLabel,
            questionLabel,
            nameField,
            errorLabel,
            continueButton,
            backButton
        );
        
        // Create scene
        scene = new Scene(root, 1000, 700);
        
        // Focus on name field when screen loads
        nameField.requestFocus();
    }
    
    public Scene getScene() {
        return scene;
    }
}
