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

public class OSSelectionScreen {
    
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    private static final String ACCENT_COLOR = "#FDA295";
    
    private Scene scene;
    private App app;
    private String setupType; // "laptop" or "phone"
    
    public OSSelectionScreen(App app, String setupType) {
        this.app = app;
        this.setupType = setupType;
        createScene();
    }
    
    private void createScene() {
        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ffffff;");
        
        // Back button
        Button backButton = createBackButton();
        VBox topBar = new VBox(backButton);
        topBar.setAlignment(Pos.TOP_LEFT);
        topBar.setPadding(new Insets(0, 0, 20, 0));
        
        // Title
        Label titleLabel = new Label(
            setupType.equals("laptop") ? "Laptop Setup" : "Phone Setup"
        );
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titleLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        
        // Question
        Label questionLabel = new Label(
            setupType.equals("laptop") ? 
                "What operating system are you setting up?" :
                "What type of phone do you have?"
        );
        questionLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        questionLabel.setStyle("-fx-text-fill: #555555;");
        
        // OS/Device buttons
        HBox buttonBox = new HBox(30);
        buttonBox.setAlignment(Pos.CENTER);
        
        if (setupType.equals("laptop")) {
            Button windowsButton = createOSButton("🪟 Windows", "windows");
            Button macButton = createOSButton("🍎 macOS", "mac");
            Button linuxButton = createOSButton("🐧 Linux", "linux");
            buttonBox.getChildren().addAll(windowsButton, macButton, linuxButton);
        } else {
            Button iphoneButton = createOSButton("📱 iPhone", "iphone");
            // Android button disabled for now since you only have iPhones
            Button androidButton = createOSButton("🤖 Android", "android");
            androidButton.setDisable(true);
            androidButton.setOpacity(0.4);
            buttonBox.getChildren().addAll(iphoneButton, androidButton);
        }
        
        // Info text
        Label infoLabel = new Label(
            setupType.equals("laptop") ?
                "Don't worry, you can always come back and view other guides" :
                "Currently only iPhone setup is available"
        );
        infoLabel.setFont(Font.font("Arial", FontWeight.LIGHT, 14));
        infoLabel.setStyle("-fx-text-fill: #999999;");
        
        VBox content = new VBox(30);
        content.setAlignment(Pos.CENTER);
        content.getChildren().addAll(titleLabel, questionLabel, buttonBox, infoLabel);
        
        root.getChildren().addAll(topBar, content);
        
        scene = new Scene(root, 1000, 700);
    }
    
    private Button createOSButton(String text, String os) {
        Button button = new Button(text);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        button.setPrefSize(200, 150);
        button.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: " + ACCENT_COLOR + ";" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);"
        );
        
        button.setOnMouseEntered(e ->
            button.setStyle(
                "-fx-background-color: " + ACCENT_COLOR + ";" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 3;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 12, 0, 0, 4);"
            )
        );
        
        button.setOnMouseExited(e ->
            button.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: " + ACCENT_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 2);"
            )
        );
        
        button.setOnAction(e -> {
            String fileName = setupType.equals("laptop") ? 
                "laptop-" + os + ".json" : 
                "phone-" + os + ".json";
            app.showStepWizard(fileName, setupType);
        });
        
        return button;
    }
    
    private Button createBackButton() {
        Button backButton = new Button("← Back to Menu");
        backButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-cursor: hand;" +
            "-fx-underline: false;"
        );
        
        backButton.setOnMouseEntered(e -> backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + SECONDARY_COLOR + ";" +
            "-fx-cursor: hand;" +
            "-fx-underline: true;"
        ));
        
        backButton.setOnMouseExited(e -> backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-cursor: hand;" +
            "-fx-underline: false;"
        ));
        
        backButton.setOnAction(e -> app.showMenuScreen());
        
        return backButton;
    }
    
    public Scene getScene() {
        return scene;
    }
}
