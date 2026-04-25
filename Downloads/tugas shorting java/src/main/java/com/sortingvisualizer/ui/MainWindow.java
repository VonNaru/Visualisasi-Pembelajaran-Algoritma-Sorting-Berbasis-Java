package com.sortingvisualizer.ui;

import com.sortingvisualizer.database.DatabaseManager;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;

/**
 * Main application window for the Sorting Visualizer
 * Extends Application to create the JavaFX main stage
 */
public class MainWindow extends Application {
    private static final Logger logger = LoggerFactory.getLogger(MainWindow.class);
    
    private SortingVisualizer sortingVisualizer;
    private ControlPanel controlPanel;
    private HistoryPanel historyPanel;
    private SortingController sortingController;
    private DatabaseManager dbManager;

    @Override
    public void start(Stage primaryStage) {
        try {
            setupUI(primaryStage);
            initializeDatabase();
            logger.info("Application started successfully");
        } catch (Exception e) {
            logger.error("Failed to start application", e);
            System.exit(1);
        }
    }

    private void setupUI(Stage primaryStage) {
        // Create UI components
        sortingVisualizer = new SortingVisualizer();
        controlPanel = new ControlPanel();
        historyPanel = new HistoryPanel();
        
        // Create main layout
        BorderPane root = new BorderPane();
        root.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 12;");
        
        // Top: Title
        Label titleLabel = new Label("Sorting Visualizer");
        titleLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        titleLabel.setPadding(new Insets(15));
        root.setTop(titleLabel);
        
        // Left: Control Panel
        controlPanel.setPadding(new Insets(10));
        controlPanel.setStyle("-fx-border-right: 1 solid #bdc3c7; -fx-spacing: 10;");
        root.setLeft(controlPanel);
        
        // Center: Visualization
        sortingVisualizer.setPrefSize(600, 400);
        sortingVisualizer.setStyle("-fx-border-color: #ecf0f1; -fx-border-width: 1;");
        root.setCenter(sortingVisualizer);
        
        // Bottom: History Panel
        historyPanel.setPrefHeight(200);
        historyPanel.setStyle("-fx-border-top: 1 solid #bdc3c7;");
        root.setBottom(historyPanel);
        
        // Create scene and show stage
        Scene scene = new Scene(root, 1200, 800);
        primaryStage.setTitle("Sorting Algorithm Visualizer");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        // Create controller
        sortingController = new SortingController(sortingVisualizer, controlPanel, historyPanel);
        
        // Set up clear button
        historyPanel.setClearButtonListener(() -> historyPanel.clearAllHistory());
    }

    private void initializeDatabase() {
        try {
            dbManager = DatabaseManager.getInstance();
            dbManager.initializeDatabase();
            
            // Load history into panel
            historyPanel.loadHistoryFromDatabase();
            logger.info("Database initialized successfully");
        } catch (SQLException e) {
            logger.error("Failed to initialize database", e);
        }
    }

    @Override
    public void stop() {
        try {
            if (dbManager != null) {
                dbManager.closeDatabase();
                logger.info("Database connection closed");
            }
        } catch (Exception e) {
            logger.error("Error closing database", e);
        }
    }

    public static void main(String[] args) {
        Application.launch(MainWindow.class, args);
    }
}
