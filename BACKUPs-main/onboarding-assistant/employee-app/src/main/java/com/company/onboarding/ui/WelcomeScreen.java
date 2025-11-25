package com.company.onboarding.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import com.company.onboarding.App;
import java.io.InputStream;

public class WelcomeScreen {
    
    // Brand colors
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    private static final String ACCENT_COLOR = "#FDA295";
    
    private Scene scene;
    private App app;
    
    public WelcomeScreen(App app) {
        this.app = app;
        createScene();
    }
    
    private void createScene() {
        // Main container
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ffffff;");
        
        // Logo
        VBox logoContainer = new VBox();
        logoContainer.setAlignment(Pos.CENTER);
        
        try {
            String logoPath = "/images/company-logo.png";
            InputStream logoStream = getClass().getResourceAsStream(logoPath);
            
            if (logoStream != null) {
                Image logoImage = new Image(logoStream);
                ImageView logo = new ImageView(logoImage);
                logo.setFitHeight(100);
                logo.setFitWidth(100);
                logo.setPreserveRatio(true);
                logoContainer.getChildren().add(logo);
                System.out.println("✓ Logo loaded successfully!");
            } else {
                // Fallback if logo not found
                Label logoText = new Label("YOUR COMPANY");
                logoText.setFont(Font.font("Arial", FontWeight.BOLD, 28));
                logoText.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
                logoContainer.getChildren().add(logoText);
                System.out.println("⚠ Logo file not found, using text fallback");
            }
        } catch (Exception e) {
            System.out.println("⚠ Error loading logo: " + e.getMessage());
            // Fallback
            Label logoText = new Label("YOUR COMPANY");
            logoText.setFont(Font.font("Arial", FontWeight.BOLD, 28));
            logoText.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
            logoContainer.getChildren().add(logoText);
        }
        
        // Title
        Label titleLabel = new Label("Welcome to IT Onboarding");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titleLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        
        // Subtitle
        Label subtitleLabel = new Label("Let's get you set up with everything you need");
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        subtitleLabel.setStyle("-fx-text-fill: #555555;");
        
        // Description box
        VBox descriptionBox = new VBox(10);
        descriptionBox.setAlignment(Pos.CENTER_LEFT);
        descriptionBox.setMaxWidth(600);
        descriptionBox.setPadding(new Insets(20));
        descriptionBox.setStyle(
            "-fx-background-color: " + ACCENT_COLOR + ";" +
            "-fx-background-radius: 10;"
        );
        
        Label descriptionTitle = new Label("This guide will help you:");
        descriptionTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        descriptionTitle.setStyle("-fx-text-fill: #333333;");
        
        Label bullet1 = new Label("✓ Set up your work laptop and phone");
        Label bullet2 = new Label("✓ Access important company resources");
        Label bullet3 = new Label("✓ Learn about IT policies and procedures");
        Label bullet4 = new Label("✓ Get answers to common questions");
        
        bullet1.setFont(Font.font("Arial", 14));
        bullet2.setFont(Font.font("Arial", 14));
        bullet3.setFont(Font.font("Arial", 14));
        bullet4.setFont(Font.font("Arial", 14));
        
        bullet1.setStyle("-fx-text-fill: #333333;");
        bullet2.setStyle("-fx-text-fill: #333333;");
        bullet3.setStyle("-fx-text-fill: #333333;");
        bullet4.setStyle("-fx-text-fill: #333333;");
        
        descriptionBox.getChildren().addAll(
            descriptionTitle, bullet1, bullet2, bullet3, bullet4
        );
        
        // Start button
        Button startButton = new Button("Get Started");
        startButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        startButton.setPrefSize(220, 55);
        startButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);"
        );
        
        // Button hover effect
        startButton.setOnMouseEntered(e -> 
            startButton.setStyle(
                "-fx-background-color: " + SECONDARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 3);"
            )
        );
        startButton.setOnMouseExited(e -> 
            startButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 2);"
            )
        );
        
        // Button action - go to name input screen
        startButton.setOnAction(e -> app.showNameInputScreen());
        
        // Footer text
        Label footerLabel = new Label("Estimated time: 10-15 minutes");
        footerLabel.setFont(Font.font("Arial", FontWeight.LIGHT, 12));
        footerLabel.setStyle("-fx-text-fill: #999999;");
        
        // Add all elements to container
        root.getChildren().addAll(
            logoContainer,
            titleLabel,
            subtitleLabel,
            descriptionBox,
            startButton,
            footerLabel
        );
        
        // Create scene
        scene = new Scene(root, 1000, 700);
    }
    
    public Scene getScene() {
        return scene;
    }
}
