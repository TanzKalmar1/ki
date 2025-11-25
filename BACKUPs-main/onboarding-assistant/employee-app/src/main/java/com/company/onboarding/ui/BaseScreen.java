package com.company.onboarding.ui;

import com.company.onboarding.App;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.*;

public abstract class BaseScreen {
    protected App app;
    protected VBox contentArea;
    
    public BaseScreen(App app) {
        this.app = app;
        this.contentArea = new VBox(20);
        this.contentArea.setPadding(new Insets(0));
        VBox.setVgrow(this.contentArea, Priority.ALWAYS);
    }
    
    protected abstract void createContent();
    
    public VBox getContentArea() {
        return contentArea;
    }
    
    public Scene getScene() {
        return new Scene(contentArea, 1200, 800);
    }
}
