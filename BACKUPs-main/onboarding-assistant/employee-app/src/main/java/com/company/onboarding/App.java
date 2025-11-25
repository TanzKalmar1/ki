package com.company.onboarding;

import javafx.application.Application;
import javafx.stage.Stage;
import com.company.onboarding.ui.*;
import com.company.onboarding.model.SetupGuide;
import com.company.onboarding.model.SubStep;
import com.company.onboarding.util.ContentLoader;

public class App extends Application {
    
    private Stage primaryStage;
    private String userName;
    
    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("IT Onboarding Assistant");
        primaryStage.setResizable(false);
        
        showWelcomeScreen();
        
        primaryStage.show();
    }
    
    // Getter for primaryStage (needed by StepWizardScreen and SubStepScreen)
    public Stage getPrimaryStage() {
        return primaryStage;
    }
    
    // Setter for userName (needed by NameInputScreen)
    public void setUserName(String name) {
        this.userName = name;
    }
    
    public void showWelcomeScreen() {
        WelcomeScreen welcomeScreen = new WelcomeScreen(this);
        primaryStage.setScene(welcomeScreen.getScene());
    }
    
    // Called by WelcomeScreen
    public void showNameInputScreen() {
        NameInputScreen nameInputScreen = new NameInputScreen(this);
        primaryStage.setScene(nameInputScreen.getScene());
    }
    
    // Alias for showNameInputScreen (same thing)
    public void showNameInput() {
        showNameInputScreen();
    }
    
    // Called by NameInputScreen, CompletionScreen, OSSelectionScreen
    public void showMenuScreen() {
        MenuScreen menuScreen = new MenuScreen(this, userName != null ? userName : "User");
        primaryStage.setScene(menuScreen.getScene());
    }
    
    // Alias for showMenuScreen with parameter (called by some screens)
    public void showMenu(String name) {
        this.userName = name;
        showMenuScreen();
    }
    
    public void showOSSelection(String setupType) {
        OSSelectionScreen osScreen = new OSSelectionScreen(this, setupType);
        primaryStage.setScene(osScreen.getScene());
    }
    
    public void showStepWizard(String jsonFileName, String setupType) {
        System.out.println("Loading setup guide from: " + jsonFileName);
        SetupGuide guide = ContentLoader.loadSetupGuide(jsonFileName);
        
        if (guide != null) {
            System.out.println("Successfully loaded: " + guide.getTitle());
            System.out.println("Total steps: " + guide.getTotalSteps());
            StepWizardScreen wizardScreen = new StepWizardScreen(this, guide, setupType);
            primaryStage.setScene(wizardScreen.getScene());
        } else {
            System.err.println("ERROR: Failed to load setup guide from " + jsonFileName);
            System.err.println("Please check:");
            System.err.println("1. File exists at: src/main/resources/content/" + jsonFileName);
            System.err.println("2. JSON is valid");
            System.err.println("3. Run 'mvn clean install' to rebuild");
            
            // Show error to user
            showError("Failed to load setup guide. Please contact IT support.");
        }
    }
    
   public void showSubStep(SubStep subStep, StepWizardScreen parentWizard) {
    SubStepScreen subStepScreen = new SubStepScreen(this, subStep);
    primaryStage.setScene(subStepScreen.getScene());
}

    
    // Updated signature - only 2 String parameters (called by StepWizardScreen)
    public void showCompletion(String completedSetup, String setupType) {
        CompletionScreen completionScreen = new CompletionScreen(this, completedSetup, setupType);
        primaryStage.setScene(completionScreen.getScene());
    }
    public void goBack() {
        showMenu(userName);
    }
    private void showError(String message) {
        // Simple error display - goes back to menu
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Setup Error");
        alert.setContentText(message);
        alert.showAndWait();
        
        // Go back to menu
        showMenuScreen();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
