package com.sortingvisualizer.ui;

import com.sortingvisualizer.factory.AlgorithmType;
import com.sortingvisualizer.util.Constants;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/**
 * Control Panel component for user input
 */
public class ControlPanel extends VBox {
    private Spinner<Integer> arraySizeSpinner;
    private ComboBox<AlgorithmType> algorithmCombo;
    private Slider animationSpeedSlider;
    private Button startButton;
    private Button resetButton;
    private Label statusLabel;

    public ControlPanel() {
        this.setPadding(new Insets(10));
        this.setSpacing(10);
        this.setStyle("-fx-border-color: #bdc3c7; -fx-border-width: 1; -fx-background-color: #f8f9fa;");
        this.setPrefWidth(200);

        initializeComponents();
    }

    private void initializeComponents() {
        // Array size label and spinner
        Label arraySizeLabel = new Label("Jumlah Data:");
        arraySizeLabel.setStyle("-fx-font-weight: bold;");
        
        arraySizeSpinner = new Spinner<>(
            Constants.MIN_ARRAY_SIZE,
            Constants.MAX_ARRAY_SIZE,
            Constants.DEFAULT_ARRAY_SIZE,
            1
        );
        arraySizeSpinner.setPrefWidth(150);

        // Algorithm label and combo box
        Label algorithmLabel = new Label("Algoritma:");
        algorithmLabel.setStyle("-fx-font-weight: bold;");
        
        algorithmCombo = new ComboBox<>();
        algorithmCombo.getItems().addAll(AlgorithmType.values());
        algorithmCombo.setValue(AlgorithmType.BUBBLE_SORT);
        algorithmCombo.setPrefWidth(150);

        // Animation speed label and slider
        Label speedLabel = new Label("Kecepatan Animasi (ms):");
        speedLabel.setStyle("-fx-font-weight: bold;");
        
        animationSpeedSlider = new Slider(Constants.MIN_DELAY_MS, Constants.MAX_DELAY_MS, Constants.DEFAULT_DELAY_MS);
        animationSpeedSlider.setShowTickLabels(true);
        animationSpeedSlider.setShowTickMarks(true);
        animationSpeedSlider.setMajorTickUnit(100);
        animationSpeedSlider.setBlockIncrement(50);

        // Buttons
        startButton = new Button("Mulai");
        startButton.setPrefWidth(150);
        startButton.setStyle("-fx-font-size: 12px; -fx-padding: 8px;");

        resetButton = new Button("Reset");
        resetButton.setPrefWidth(150);
        resetButton.setStyle("-fx-font-size: 12px; -fx-padding: 8px;");

        // Status label
        statusLabel = new Label("Siap untuk dimulai");
        statusLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 11px;");

        // Add all components to VBox
        this.getChildren().addAll(
            arraySizeLabel,
            arraySizeSpinner,
            new Separator(),
            algorithmLabel,
            algorithmCombo,
            new Separator(),
            speedLabel,
            animationSpeedSlider,
            new Separator(),
            startButton,
            resetButton,
            new Separator(),
            statusLabel
        );
    }

    // Getters
    public int getArraySize() {
        return arraySizeSpinner.getValue();
    }

    public AlgorithmType getSelectedAlgorithm() {
        return algorithmCombo.getValue();
    }

    public int getAnimationDelay() {
        return (int) animationSpeedSlider.getValue();
    }

    // Event listeners
    public void setStartButtonListener(EventHandler<ActionEvent> handler) {
        startButton.setOnAction(handler);
    }

    public void setResetButtonListener(EventHandler<ActionEvent> handler) {
        resetButton.setOnAction(handler);
    }

    // Status management
    public void setStatusText(String text) {
        statusLabel.setText(text);
    }

    public void disableControls() {
        arraySizeSpinner.setDisable(true);
        algorithmCombo.setDisable(true);
        animationSpeedSlider.setDisable(true);
        startButton.setDisable(true);
        resetButton.setDisable(true);
    }

    public void enableControls() {
        arraySizeSpinner.setDisable(false);
        algorithmCombo.setDisable(false);
        animationSpeedSlider.setDisable(false);
        startButton.setDisable(false);
        resetButton.setDisable(false);
    }
}
