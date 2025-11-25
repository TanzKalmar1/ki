package com.company.onboarding.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import com.company.onboarding.App;

public class CompletionScreen {
    
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    
    private Scene scene;
    private App app;
    private String completedSetup;
    private String setupType;
    
    public CompletionScreen(App app, String completedSetup, String setupType) {
        this.app = app;
        this.completedSetup = completedSetup;
        this.setupType = setupType;
        createScene();
    }
    
    private void createScene() {
        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: white;");
        
        // Success icon
        Label iconLabel = new Label("✅");
        iconLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 80));
        
        // Congratulations message
        Label congratsLabel = new Label("Congratulations!");
        congratsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 42));
        congratsLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        
        // Setup complete message
        Label completeLabel = new Label(completedSetup + " Complete!");
        completeLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 24));
        completeLabel.setStyle("-fx-text-fill: #666666;");
        
        // Message
        Label messageLabel = new Label(
            "You've successfully completed the setup process.\n" +
            "Your device is now ready to use!"
        );
        messageLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        messageLabel.setStyle("-fx-text-fill: #888888;");
        messageLabel.setTextAlignment(TextAlignment.CENTER);
        messageLabel.setWrapText(true);
        
        // Checkmarks summary
        VBox checkmarksBox = new VBox(10);
        checkmarksBox.setAlignment(Pos.CENTER_LEFT);
        checkmarksBox.setPadding(new Insets(20));
        checkmarksBox.setStyle(
            "-fx-background-color: #f0f0f0;" +
            "-fx-background-radius: 10;"
        );
        checkmarksBox.setMaxWidth(500);
        
        String[] completedSteps = getCompletedSteps();
        for (String step : completedSteps) {
            Label checkLabel = new Label("✓ " + step);
            checkLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
            checkLabel.setStyle("-fx-text-fill: #4caf50;");
            checkmarksBox.getChildren().add(checkLabel);
        }
        
        // Action buttons
        VBox buttonsBox = new VBox(15);
        buttonsBox.setAlignment(Pos.CENTER);
        buttonsBox.setPadding(new Insets(20, 0, 0, 0));
        
        // Download certificate button (placeholder)
        Button certificateButton = new Button("📄 Download Completion Certificate");
        certificateButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        certificateButton.setPrefSize(320, 50);
        certificateButton.setStyle(
            "-fx-background-color: " + SECONDARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );
        certificateButton.setOnAction(e -> {
            System.out.println("Downloading certificate (feature coming soon)");
            // TODO: Generate PDF certificate
        });
        
        // Quick reference button (placeholder)
        Button quickRefButton = new Button("📋 Download Quick Reference Card");
        quickRefButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        quickRefButton.setPrefSize(320, 45);
        quickRefButton.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: " + SECONDARY_COLOR + ";" +
            "-fx-border-width: 2;" +
            "-fx-text-fill: " + SECONDARY_COLOR + ";" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );
        quickRefButton.setOnAction(e -> {
            System.out.println("Downloading quick reference (feature coming soon)");
            // TODO: Generate PDF quick reference
        });
        
        buttonsBox.getChildren().addAll(certificateButton, quickRefButton);
        
        // What's next section
        Label whatsNextLabel = new Label("What's next?");
        whatsNextLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        whatsNextLabel.setStyle("-fx-text-fill: #333333;");
        whatsNextLabel.setPadding(new Insets(20, 0, 10, 0));
        
        VBox nextActionsBox = new VBox(12);
        nextActionsBox.setAlignment(Pos.CENTER);
        
        // Button: Setup other device
        String otherSetup = setupType.equals("laptop") ? "phone" : "laptop";
        Button otherSetupButton = new Button(
            setupType.equals("laptop") ? 
                "📱 Set up your Phone" : 
                "💻 Set up your Laptop"
        );
        otherSetupButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        otherSetupButton.setPrefSize(250, 40);
        otherSetupButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );
        otherSetupButton.setOnAction(e -> app.showOSSelection(otherSetup));
        
        // Button: View all resources
        Button resourcesButton = new Button("📚 View All Resources");
        resourcesButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        resourcesButton.setPrefSize(250, 40);
        resourcesButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-cursor: hand;"
        );
        resourcesButton.setOnAction(e -> {
            System.out.println("Opening resources (feature coming soon)");
            // TODO: Navigate to resources section
        });
        
        // Button: Back to menu
        Button menuButton = new Button("🏠 Back to Main Menu");
        menuButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        menuButton.setPrefSize(250, 40);
        menuButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #666666;" +
            "-fx-cursor: hand;"
        );
        menuButton.setOnAction(e -> app.showMenuScreen());
        
        nextActionsBox.getChildren().addAll(otherSetupButton, resourcesButton, menuButton);
        
        root.getChildren().addAll(
            iconLabel,
            congratsLabel,
            completeLabel,
            messageLabel,
            checkmarksBox,
            buttonsBox,
            whatsNextLabel,
            nextActionsBox
        );
        
        scene = new Scene(root, 1000, 700);
    }
    
    private String[] getCompletedSteps() {
        if (setupType.equals("laptop")) {
            return new String[] {
                "Password setup complete",
                "Connected to network",
                "Multi-factor authentication enabled",
                "VPN/Security configured",
                "Microsoft apps ready to use",
                "Device privacy settings reviewed"
            };
        } else {
            return new String[] {
                "Phone activated",
                "iCloud configured",
                "Company portal enrolled",
                "Multi-factor authentication enabled",
                "Essential apps installed",
                "Privacy settings reviewed"
            };
        }
    }
    
    public Scene getScene() {
        return scene;
    }
}
