package com.company.onboarding.ui;

import com.company.onboarding.App;
import com.company.onboarding.model.SubStep;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

public class SubStepScreen extends BaseScreen {
    private static final String PRIMARY_COLOR = "#0066cc";
    private static final String SECONDARY_COLOR = "#0052a3";
    private static final String SUCCESS_COLOR = "#28a745";
    private static final String GRAY_COLOR = "#95a5a6";
    
    private SubStep subStep;
    private VBox mainContainer;
    private VBox stepsContainer;
    private int currentStepIndex = 0;
    private List<VBox> stepCards = new ArrayList<>();
    private ProgressBar overallProgress;
    private ProgressBar substepProgress;
    private Label progressLabel;
    private Label substepProgressLabel;
    private int totalSteps;
    
    public SubStepScreen(App app, SubStep subStep) {
        super(app);
        this.subStep = subStep;
        this.totalSteps = subStep.getBasicSteps() != null ? subStep.getBasicSteps().size() : 0;
        createContent();
    }
    
    @Override
    protected void createContent() {
        mainContainer = new VBox(0);
        mainContainer.setStyle("-fx-background-color: #f8f9fa;");
        
        VBox header = createHeader();
        
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: #f8f9fa; -fx-background-color: #f8f9fa;");
        
        stepsContainer = new VBox(15);
        stepsContainer.setPadding(new Insets(30, 100, 30, 100));
        stepsContainer.setAlignment(Pos.TOP_CENTER);
        
        createStepCards();
        
        scrollPane.setContent(stepsContainer);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        
        HBox footer = createFooter();
        
        mainContainer.getChildren().addAll(header, scrollPane, footer);
        contentArea.getChildren().add(mainContainer);
    }
    
    private VBox createHeader() {
        VBox header = new VBox(15);
        header.setPadding(new Insets(30, 100, 20, 100));
        header.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 0 0 1 0;");
        
        HBox topRow = new HBox(15);
        topRow.setAlignment(Pos.CENTER_LEFT);
        
        Button backButton = new Button("← Back to Overview");
        backButton.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + PRIMARY_COLOR + ";" +
            "-fx-cursor: hand;"
        );
        backButton.setOnAction(e -> app.goBack());
        
        Label titleLabel = new Label(subStep.getTitle());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");
        
        topRow.getChildren().addAll(backButton);
        
        VBox overallProgressBox = new VBox(8);
        
        HBox progressHeader = new HBox();
        progressHeader.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(progressHeader, Priority.ALWAYS);
        
        progressLabel = new Label("Overall Progress: 0/" + totalSteps + " steps");
        progressLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        progressLabel.setStyle("-fx-text-fill: #555;");
        
        progressHeader.getChildren().add(progressLabel);
        
        overallProgress = new ProgressBar(0);
        overallProgress.setPrefHeight(12);
        overallProgress.setMaxWidth(Double.MAX_VALUE);
        overallProgress.setStyle("-fx-accent: " + SUCCESS_COLOR + ";");
        
        overallProgressBox.getChildren().addAll(progressHeader, overallProgress);
        
        VBox substepProgressBox = new VBox(8);
        
        substepProgressLabel = new Label("Current Step: 1/" + totalSteps);
        substepProgressLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
        substepProgressLabel.setStyle("-fx-text-fill: #666;");
        
        substepProgress = new ProgressBar(0);
        substepProgress.setPrefHeight(8);
        substepProgress.setMaxWidth(Double.MAX_VALUE);
        substepProgress.setStyle("-fx-accent: " + PRIMARY_COLOR + ";");
        
        substepProgressBox.getChildren().addAll(substepProgressLabel, substepProgress);
        
        header.getChildren().addAll(topRow, titleLabel, overallProgressBox, substepProgressBox);
        
        return header;
    }
    
    private void createStepCards() {
        if (subStep.getBasicSteps() == null) return;
        
        for (int i = 0; i < subStep.getBasicSteps().size(); i++) {
            String stepText = subStep.getBasicSteps().get(i);
            VBox stepCard = createStepCard(i + 1, stepText, i);
            stepCards.add(stepCard);
            stepsContainer.getChildren().add(stepCard);
        }
        
        updateStepVisibility();
    }
    
    private VBox createStepCard(int stepNumber, String stepText, int index) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(30));
        card.setMaxWidth(800);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #e0e0e0;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"
        );
        
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);
        
        Label numberBadge = new Label(String.valueOf(stepNumber));
        numberBadge.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        numberBadge.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 25;" +
            "-fx-min-width: 50;" +
            "-fx-min-height: 50;" +
            "-fx-alignment: center;"
        );
        
        Label stepTitle = new Label("Step " + stepNumber);
        stepTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        stepTitle.setStyle("-fx-text-fill: #2c3e50;");
        
        header.getChildren().addAll(numberBadge, stepTitle);
        
        Label contentLabel = new Label(stepText);
        contentLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        contentLabel.setStyle("-fx-text-fill: #444;");
        contentLabel.setWrapText(true);
        
        VBox detailsBox = new VBox(10);
        if (subStep.getDetailedGuide() != null && !subStep.getDetailedGuide().isEmpty()) {
            Label detailsLabel = new Label(subStep.getDetailedGuide());
            detailsLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
            detailsLabel.setStyle("-fx-text-fill: #666;");
            detailsLabel.setWrapText(true);
            detailsBox.getChildren().add(detailsLabel);
        }
        
        if (subStep.getWarning() != null && !subStep.getWarning().isEmpty()) {
            VBox warningBox = new VBox(10);
            warningBox.setPadding(new Insets(15));
            warningBox.setStyle(
                "-fx-background-color: #fff3cd;" +
                "-fx-border-color: #ffc107;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
            );
            
            Label warningLabel = new Label("⚠️ " + subStep.getWarning());
            warningLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            warningLabel.setStyle("-fx-text-fill: #856404;");
            warningLabel.setWrapText(true);
            
            warningBox.getChildren().add(warningLabel);
            detailsBox.getChildren().add(warningBox);
        }
        
        card.getChildren().addAll(header, contentLabel, detailsBox);
        card.setUserData(index);
        
        return card;
    }
    
    private void updateStepVisibility() {
        for (int i = 0; i < stepCards.size(); i++) {
            VBox card = stepCards.get(i);
            
            if (i < currentStepIndex) {
                card.setOpacity(0.5);
                card.setStyle(
                    "-fx-background-color: #f5f5f5;" +
                    "-fx-border-color: #d0d0d0;" +
                    "-fx-border-width: 1;" +
                    "-fx-border-radius: 12;" +
                    "-fx-background-radius: 12;"
                );
                card.setPrefHeight(80);
                card.setMaxHeight(80);
                
                if (card.getChildren().size() > 2) {
                    for (int j = 2; j < card.getChildren().size(); j++) {
                        card.getChildren().get(j).setVisible(false);
                        card.getChildren().get(j).setManaged(false);
                    }
                }
                
            } else if (i == currentStepIndex) {
                card.setOpacity(1.0);
                card.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-border-color: " + PRIMARY_COLOR + ";" +
                    "-fx-border-width: 3;" +
                    "-fx-border-radius: 12;" +
                    "-fx-background-radius: 12;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,102,204,0.3), 15, 0, 0, 3);"
                );
                card.setPrefHeight(Region.USE_COMPUTED_SIZE);
                card.setMaxHeight(Region.USE_COMPUTED_SIZE);
                
                for (int j = 0; j < card.getChildren().size(); j++) {
                    card.getChildren().get(j).setVisible(true);
                    card.getChildren().get(j).setManaged(true);
                }
                
            } else {
                card.setVisible(false);
                card.setManaged(false);
            }
        }
        
        updateProgress();
    }
    
    private void updateProgress() {
        double overallProg = (double) currentStepIndex / totalSteps;
        double substepProg = (double) (currentStepIndex + 1) / totalSteps;
        
        overallProgress.setProgress(overallProg);
        substepProgress.setProgress(substepProg);
        
        progressLabel.setText("Overall Progress: " + currentStepIndex + "/" + totalSteps + " steps");
        substepProgressLabel.setText("Current Step: " + (currentStepIndex + 1) + "/" + totalSteps);
    }
    
    private HBox createFooter() {
        HBox footer = new HBox(20);
        footer.setPadding(new Insets(20, 100, 30, 100));
        footer.setAlignment(Pos.CENTER);
        footer.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 1 0 0 0;");
        
        Button prevButton = new Button("← Previous");
        prevButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        prevButton.setPrefSize(150, 45);
        prevButton.setStyle(
            "-fx-background-color: " + GRAY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 25;" +
            "-fx-cursor: hand;"
        );
        prevButton.setDisable(currentStepIndex == 0);
        
        Button nextButton = new Button("Next →");
        nextButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nextButton.setPrefSize(150, 45);
        nextButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 25;" +
            "-fx-cursor: hand;"
        );
        
        prevButton.setOnMouseEntered(e -> {
            if (!prevButton.isDisabled()) {
                prevButton.setStyle(
                    "-fx-background-color: #7f8c8d;" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 25;" +
                    "-fx-cursor: hand;"
                );
            }
        });
        prevButton.setOnMouseExited(e -> {
            if (!prevButton.isDisabled()) {
                prevButton.setStyle(
                    "-fx-background-color: " + GRAY_COLOR + ";" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 25;" +
                    "-fx-cursor: hand;"
                );
            }
        });
        
        nextButton.setOnMouseEntered(e -> 
            nextButton.setStyle(
                "-fx-background-color: " + SECONDARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 25;" +
                "-fx-cursor: hand;"
            )
        );
        nextButton.setOnMouseExited(e -> 
            nextButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 25;" +
                "-fx-cursor: hand;"
            )
        );
        
        prevButton.setOnAction(e -> {
            if (currentStepIndex > 0) {
                currentStepIndex--;
                updateStepVisibility();
                prevButton.setDisable(currentStepIndex == 0);
                nextButton.setText("Next →");
            }
        });
        
        nextButton.setOnAction(e -> {
            if (currentStepIndex < totalSteps - 1) {
                currentStepIndex++;
                updateStepVisibility();
                prevButton.setDisable(false);
                
                if (currentStepIndex == totalSteps - 1) {
                    nextButton.setText("Complete ✓");
                }
            } else {
                app.goBack();
            }
        });
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        footer.getChildren().addAll(prevButton, spacer, nextButton);
        
        return footer;
    }
}
