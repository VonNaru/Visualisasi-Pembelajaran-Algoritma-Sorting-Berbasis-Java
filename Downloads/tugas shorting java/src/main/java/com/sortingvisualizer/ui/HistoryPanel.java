package com.sortingvisualizer.ui;

import com.sortingvisualizer.database.DatabaseManager;
import com.sortingvisualizer.model.SimulationHistory;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import java.util.List;

/**
 * History Panel component for displaying simulation history in a table
 */
public class HistoryPanel extends BorderPane {
    private static final Logger logger = LoggerFactory.getLogger(HistoryPanel.class);
    
    private TableView<SimulationHistory> historyTable;
    private Button clearButton;
    private Label titleLabel;

    public HistoryPanel() {
        this.setPadding(new Insets(10));
        this.setStyle("-fx-border-color: #bdc3c7; -fx-border-width: 1;");

        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        titleLabel = new Label("Riwayat Simulasi");
        titleLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        // Create TableView
        historyTable = new TableView<>();
        historyTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Define columns
        TableColumn<SimulationHistory, Long> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId()));
        idColumn.setPrefWidth(50);

        TableColumn<SimulationHistory, String> algorithmColumn = new TableColumn<>("Algoritma");
        algorithmColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getAlgorithmName()));
        algorithmColumn.setPrefWidth(120);

        TableColumn<SimulationHistory, Integer> arraySizeColumn = new TableColumn<>("Jumlah Data");
        arraySizeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getArraySize()));
        arraySizeColumn.setPrefWidth(100);

        TableColumn<SimulationHistory, Long> executionTimeColumn = new TableColumn<>("Waktu Eksekusi (ms)");
        executionTimeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getExecutionTimeMs()));
        executionTimeColumn.setPrefWidth(150);

        TableColumn<SimulationHistory, String> timestampColumn = new TableColumn<>("Waktu");
        timestampColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getTimestamp()));
        timestampColumn.setPrefWidth(150);

        historyTable.getColumns().addAll(
            idColumn,
            algorithmColumn,
            arraySizeColumn,
            executionTimeColumn,
            timestampColumn
        );

        // Clear button
        clearButton = new Button("Hapus Semua");
        clearButton.setPrefWidth(100);
        clearButton.setStyle("-fx-font-size: 11px;");

        // Layout
        VBox topBox = new VBox(5);
        topBox.getChildren().addAll(titleLabel, clearButton);
        topBox.setPadding(new Insets(5));

        this.setTop(topBox);
        this.setCenter(historyTable);
    }

    /**
     * Loads history from database and displays in table
     */
    public void loadHistoryFromDatabase() {
        new Thread(() -> {
            try {
                DatabaseManager dbManager = DatabaseManager.getInstance();
                List<SimulationHistory> histories = dbManager.getAllSimulations();
                
                Platform.runLater(() -> {
                    historyTable.getItems().clear();
                    historyTable.getItems().addAll(histories);
                });
            } catch (SQLException e) {
                logger.error("Failed to load history from database", e);
                Platform.runLater(() -> {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Database Error");
                    alert.setContentText("Failed to load history: " + e.getMessage());
                    alert.showAndWait();
                });
            }
        }).start();
    }

    /**
     * Adds a history record to the table
     * @param record the simulation history to add
     */
    public void addHistoryRecord(SimulationHistory record) {
        Platform.runLater(() -> historyTable.getItems().add(0, record));
    }

    /**
     * Refreshes the table from database
     */
    public void refreshTable() {
        loadHistoryFromDatabase();
    }

    /**
     * Clears all history from database and table
     */
    public void clearAllHistory() {
        Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
        confirmDialog.setTitle("Confirm");
        confirmDialog.setHeaderText("Clear History");
        confirmDialog.setContentText("Are you sure you want to delete all history records?");
        
        if (confirmDialog.showAndWait().isPresent() && confirmDialog.getResult() == ButtonType.OK) {
            new Thread(() -> {
                try {
                    DatabaseManager dbManager = DatabaseManager.getInstance();
                    dbManager.deleteAllSimulations();
                    Platform.runLater(this::refreshTable);
                } catch (SQLException e) {
                    logger.error("Failed to delete all simulations", e);
                }
            }).start();
        }
    }

    /**
     * Sets the clear button listener
     * @param handler the event handler
     */
    public void setClearButtonListener(Runnable handler) {
        clearButton.setOnAction(event -> handler.run());
    }

    public TableView<SimulationHistory> getHistoryTable() {
        return historyTable;
    }
}
