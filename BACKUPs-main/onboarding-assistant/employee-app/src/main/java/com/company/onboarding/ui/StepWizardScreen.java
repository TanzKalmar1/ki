package com.company.onboarding.ui;

import java.util.Map;

import com.company.onboarding.App;
import com.company.onboarding.model.SetupGuide;
import com.company.onboarding.model.Step;
import com.company.onboarding.model.SubStep;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class StepWizardScreen {
    
    private static final String PRIMARY_COLOR = "#FB563E";
    private static final String SECONDARY_COLOR = "#FC8270";
    private static final String ACCENT_COLOR = "#FDA295";
    
    private Scene scene;
    private App app;
    private SetupGuide guide;
    private int currentStepIndex = 0;
    private String setupType;
    
    // FIXED CONSTRUCTOR - accepts SetupGuide object, not String
    public StepWizardScreen(App app, SetupGuide guide, String setupType) {
        this.app = app;
        this.guide = guide;
        this.setupType = setupType;
        createScene();
    }
    
    private void createScene() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Header with progress
        VBox header = createHeader();
        
        // Step content area
        VBox stepContent = createStepContent();
        
        // Navigation buttons
        HBox navigation = createNavigation();
        
        root.getChildren().addAll(header, stepContent, navigation);
        
        scene = new Scene(root, 1000, 700);
    }
    
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(0, 0, 20, 0));
        
        // Title
        Label titleLabel = new Label(guide.getTitle());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
        
        // Progress info
        Label progressLabel = new Label("Step " + (currentStepIndex + 1) + " of " + guide.getTotalSteps());
        progressLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        progressLabel.setStyle("-fx-text-fill: #666666;");
        
        // Progress bar
        VBox progressBar = createProgressBar();
        
        header.getChildren().addAll(titleLabel, progressLabel, progressBar);
        
        return header;
    }
    
    private VBox createProgressBar() {
        VBox progressContainer = new VBox(5);
        
        HBox progressBar = new HBox(5);
        progressBar.setPrefHeight(8);
        
        for (int i = 0; i < guide.getTotalSteps(); i++) {
            VBox segment = new VBox();
            segment.setPrefHeight(8);
            segment.setPrefWidth(800.0 / guide.getTotalSteps());
            
            if (i <= currentStepIndex) {
                segment.setStyle(
                    "-fx-background-color: " + PRIMARY_COLOR + ";" +
                    "-fx-background-radius: 4;"
                );
            } else {
                segment.setStyle(
                    "-fx-background-color: #e0e0e0;" +
                    "-fx-background-radius: 4;"
                );
            }
            
            progressBar.getChildren().add(segment);
        }
        
        progressContainer.getChildren().add(progressBar);
        
        return progressContainer;
    }
    
    private VBox createStepContent() {
        Step currentStep = guide.getSteps().get(currentStepIndex);
        
        VBox contentContainer = new VBox(15);
        contentContainer.setPadding(new Insets(20));
        contentContainer.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"
        );
        
        // Step number and title
        Label stepNumberLabel = new Label("Step " + currentStep.getNumber());
        stepNumberLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        stepNumberLabel.setStyle("-fx-text-fill: " + SECONDARY_COLOR + ";");
        
        Label stepTitleLabel = new Label(currentStep.getTitle());
        stepTitleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        stepTitleLabel.setStyle("-fx-text-fill: #333333;");
        
        // Content
        Label contentLabel = new Label(currentStep.getContent());
        contentLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        contentLabel.setStyle("-fx-text-fill: #555555;");
        contentLabel.setWrapText(true);
        contentLabel.setMaxWidth(900);
        
        contentContainer.getChildren().addAll(stepNumberLabel, stepTitleLabel, contentLabel);
        
        // Bullet points
        if (currentStep.getBulletPoints() != null && !currentStep.getBulletPoints().isEmpty()) {
            VBox bulletContainer = new VBox(8);
            bulletContainer.setPadding(new Insets(10, 0, 10, 20));
            
            for (String bullet : currentStep.getBulletPoints()) {
                HBox bulletRow = new HBox(10);
                
                Label bulletPoint = new Label("•");
                bulletPoint.setFont(Font.font("Arial", FontWeight.BOLD, 16));
                bulletPoint.setStyle("-fx-text-fill: " + PRIMARY_COLOR + ";");
                
                Label bulletText = new Label(bullet);
                bulletText.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
                bulletText.setStyle("-fx-text-fill: #555555;");
                bulletText.setWrapText(true);
                bulletText.setMaxWidth(850);
                
                bulletRow.getChildren().addAll(bulletPoint, bulletText);
                bulletContainer.getChildren().add(bulletRow);
            }
            
            contentContainer.getChildren().add(bulletContainer);
        }
        
        // Warning box
        if (currentStep.getWarningBox() != null) {
            VBox warningBox = createWarningBox(currentStep.getWarningBox());
            contentContainer.getChildren().add(warningBox);
        }
        
        // Tips
        if (currentStep.getTips() != null && !currentStep.getTips().isEmpty()) {
            VBox tipsBox = createTipsBox(currentStep.getTips());
            contentContainer.getChildren().add(tipsBox);
        }
        
        // SubSteps (for Microsoft 365 Applications step)
        if (currentStep.getSubSteps() != null && !currentStep.getSubSteps().isEmpty()) {
            VBox subStepsContainer = createSubStepsContainer(currentStep.getSubSteps());
            contentContainer.getChildren().add(subStepsContainer);
        }
        
        // Links
        if (currentStep.getLinks() != null && !currentStep.getLinks().isEmpty()) {
            VBox linksBox = createLinksBox(currentStep.getLinks());
            contentContainer.getChildren().add(linksBox);
        }
        
        // Wrap in ScrollPane
        ScrollPane scrollPane = new ScrollPane(contentContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(450);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        
        VBox wrapper = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        
        return wrapper;
    }
    
    private VBox createWarningBox(Map<String, Object> warningData) {
    VBox warningBox = new VBox(10);
    warningBox.setPadding(new Insets(15));
    warningBox.setStyle(
        "-fx-background-color: #fff3cd;" +
        "-fx-border-color: #ffc107;" +
        "-fx-border-width: 2;" +
        "-fx-border-radius: 8;" +
        "-fx-background-radius: 8;"
    );
    
    String icon = String.valueOf(warningData.getOrDefault("icon", "⚠️"));
    String title = String.valueOf(warningData.getOrDefault("title", "Warning"));
    String message = String.valueOf(warningData.getOrDefault("message", ""));
    String explanation = String.valueOf(warningData.getOrDefault("explanation", ""));
    
    HBox titleRow = new HBox(10);
    Label iconLabel = new Label(icon);
    iconLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 20));
    
    Label titleLabel = new Label(title);
    titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
    titleLabel.setStyle("-fx-text-fill: #856404;");
    
    titleRow.getChildren().addAll(iconLabel, titleLabel);
    
    Label messageLabel = new Label(message);
    messageLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    messageLabel.setStyle("-fx-text-fill: #856404;");
    messageLabel.setWrapText(true);
    
    warningBox.getChildren().addAll(titleRow, messageLabel);
    
    if (!explanation.isEmpty()) {
        Label explanationLabel = new Label(explanation);
        explanationLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
        explanationLabel.setStyle("-fx-text-fill: #856404;");
        explanationLabel.setWrapText(true);
        warningBox.getChildren().add(explanationLabel);
    }
    
    return warningBox;
}

    
    private VBox createTipsBox(java.util.List<String> tips) {
        VBox tipsBox = new VBox(8);
        tipsBox.setPadding(new Insets(15));
        tipsBox.setStyle(
            "-fx-background-color: #e7f3ff;" +
            "-fx-border-color: #2196F3;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );
        
        Label titleLabel = new Label("💡 Pro Tips");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setStyle("-fx-text-fill: #0d47a1;");
        
        tipsBox.getChildren().add(titleLabel);
        
        for (String tip : tips) {
            Label tipLabel = new Label("• " + tip);
            tipLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
            tipLabel.setStyle("-fx-text-fill: #0d47a1;");
            tipLabel.setWrapText(true);
            tipsBox.getChildren().add(tipLabel);
        }
        
        return tipsBox;
    }
    
    private VBox createSubStepsContainer(java.util.List<SubStep> subSteps) {
        VBox container = new VBox(15);
        container.setPadding(new Insets(15, 0, 0, 0));
        
        Label subStepsLabel = new Label("📱 Available Applications");
        subStepsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        subStepsLabel.setStyle("-fx-text-fill: #333333;");
        
        container.getChildren().add(subStepsLabel);
        
        for (SubStep subStep : subSteps) {
            HBox subStepCard = createSubStepCard(subStep);
            container.getChildren().add(subStepCard);
        }
        
        return container;
    }
    
    private HBox createSubStepCard(SubStep subStep) {
    HBox card = new HBox(15);
    card.setPadding(new Insets(15));
    card.setAlignment(Pos.CENTER_LEFT);
    card.setStyle(
        "-fx-background-color: #f9f9f9;" +
        "-fx-border-color: #e0e0e0;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 8;" +
        "-fx-background-radius: 8;"
    );
    
    // Icon - use a default icon since SubStep doesn't have one
    Label iconLabel = new Label("📱");
    iconLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 30));
    
    // Info
    VBox info = new VBox(5);
    
    Label titleLabel = new Label(subStep.getTitle());
    titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
    titleLabel.setStyle("-fx-text-fill: #333333;");
    
    // Use detailedGuide as description since there's no description field
    String description = subStep.getDetailedGuide() != null ? 
        subStep.getDetailedGuide() : 
        "Click to view setup steps";
    
    Label descLabel = new Label(description);
    descLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
    descLabel.setStyle("-fx-text-fill: #666666;");
    descLabel.setWrapText(true);
    descLabel.setMaxWidth(600);
    
    info.getChildren().addAll(titleLabel, descLabel);
    HBox.setHgrow(info, Priority.ALWAYS);
    
    // Setup button
    Button setupButton = new Button("View Setup");
    setupButton.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    setupButton.setPrefSize(120, 35);
    setupButton.setStyle(
        "-fx-background-color: " + PRIMARY_COLOR + ";" +
        "-fx-text-fill: white;" +
        "-fx-background-radius: 18;" +
        "-fx-cursor: hand;"
    );
    
    setupButton.setOnMouseEntered(e -> 
        setupButton.setStyle(
            "-fx-background-color: " + SECONDARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 18;" +
            "-fx-cursor: hand;"
        )
    );
    
    setupButton.setOnMouseExited(e -> 
        setupButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 18;" +
            "-fx-cursor: hand;"
        )
    );
    
    setupButton.setOnAction(e -> app.showSubStep(subStep, this));
    
    card.getChildren().addAll(iconLabel, info, setupButton);
    
    return card;
}

    
    private VBox createLinksBox(java.util.List<Map<String, String>> links) {
        VBox linksBox = new VBox(8);
        linksBox.setPadding(new Insets(15));
        linksBox.setStyle(
            "-fx-background-color: #f5f5f5;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );
        
        Label titleLabel = new Label("🔗 Helpful Links");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleLabel.setStyle("-fx-text-fill: #333333;");
        
        linksBox.getChildren().add(titleLabel);
        
        for (Map<String, String> link : links) {
            Label linkLabel = new Label("• " + link.get("text"));
            linkLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
            linkLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + "; -fx-cursor: hand;");
            linkLabel.setOnMouseEntered(e -> linkLabel.setStyle("-fx-text-fill: " + SECONDARY_COLOR + "; -fx-cursor: hand; -fx-underline: true;"));
            linkLabel.setOnMouseExited(e -> linkLabel.setStyle("-fx-text-fill: " + PRIMARY_COLOR + "; -fx-cursor: hand;"));
            
            // In a real app, you'd open the URL
            linkLabel.setOnMouseClicked(e -> System.out.println("Opening: " + link.get("url")));
            
            linksBox.getChildren().add(linkLabel);
        }
        
        return linksBox;
    }
    
    private HBox createNavigation() {
        HBox navigation = new HBox(20);
        navigation.setAlignment(Pos.CENTER);
        navigation.setPadding(new Insets(20, 0, 0, 0));
        
        // Back/Previous button
        Button backButton = new Button(currentStepIndex == 0 ? "← Back to Menu" : "← Previous");
        backButton.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        backButton.setPrefSize(150, 45);
        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: " + PRIMARY_COLOR + ";" +
            "-fx-border-width: 2;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-border-radius: 22;" +
            "-fx-background-radius: 22;" +
            "-fx-cursor: hand;"
        );
        
        backButton.setOnMouseEntered(e -> 
            backButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: white;" +
                "-fx-border-radius: 22;" +
                "-fx-background-radius: 22;" +
                "-fx-cursor: hand;"
            )
        );
        
        backButton.setOnMouseExited(e -> 
            backButton.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: " + PRIMARY_COLOR + ";" +
                "-fx-border-width: 2;" +
                "-fx-text-fill: " + PRIMARY_COLOR + ";" +
                "-fx-border-radius: 22;" +
                "-fx-background-radius: 22;" +
                "-fx-cursor: hand;"
            )
        );
        
        backButton.setOnAction(e -> {
            if (currentStepIndex == 0) {
                app.getPrimaryStage().setScene(new MenuScreen(app, "User").getScene());
            } else {
                currentStepIndex--;
                createScene();
                app.getPrimaryStage().setScene(scene);
            }
        });
        
        // Next/Complete button
        Button nextButton = new Button(currentStepIndex == guide.getTotalSteps() - 1 ? "Complete Setup ✓" : "Next →");
        nextButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nextButton.setPrefSize(170, 45);
        nextButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-border-radius: 22;" +
            "-fx-background-radius: 22;" +
            "-fx-cursor: hand;"
        );
        
        nextButton.setOnMouseEntered(e -> 
            nextButton.setStyle(
                "-fx-background-color: " + SECONDARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-border-radius: 22;" +
                "-fx-background-radius: 22;" +
                "-fx-cursor: hand;"
            )
        );
        
        nextButton.setOnMouseExited(e -> 
            nextButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-border-radius: 22;" +
                "-fx-background-radius: 22;" +
                "-fx-cursor: hand;"
            )
        );
        
        nextButton.setOnAction(e -> {
            if (currentStepIndex == guide.getTotalSteps() - 1) {
                // Completed!
                app.showCompletion(guide.getTitle(), setupType);
            } else {
                currentStepIndex++;
                createScene();
                app.getPrimaryStage().setScene(scene);
            }
        });
        
        navigation.getChildren().addAll(backButton, nextButton);
        
        return navigation;
    }
    
    public Scene getScene() {
        return scene;
    }
}
