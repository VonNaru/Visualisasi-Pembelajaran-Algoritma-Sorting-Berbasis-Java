package com.sortingvisualizer.ui;

import com.sortingvisualizer.algorithm.SortAlgorithm;
import com.sortingvisualizer.database.DatabaseManager;
import com.sortingvisualizer.decorator.SortLoggerDecorator;
import com.sortingvisualizer.factory.AlgorithmType;
import com.sortingvisualizer.factory.SortFactory;
import com.sortingvisualizer.model.SimulationHistory;
import com.sortingvisualizer.util.ArrayGenerator;
import com.sortingvisualizer.util.ColorPalette;
import javafx.application.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 * Controller that orchestrates the entire sorting visualization flow
 * Coordinates between UI components and sorting algorithms
 */
public class SortingController {
    private static final Logger logger = LoggerFactory.getLogger(SortingController.class);
    
    private SortingVisualizer visualizer;
    private ControlPanel controlPanel;
    private HistoryPanel historyPanel;
    private DatabaseManager dbManager;
    
    private volatile boolean isSorting = false;
    private Thread sortingThread;
    private int[] currentArray;

    public SortingController(SortingVisualizer visualizer, ControlPanel controlPanel, HistoryPanel historyPanel) {
        this.visualizer = visualizer;
        this.controlPanel = controlPanel;
        this.historyPanel = historyPanel;
        this.dbManager = DatabaseManager.getInstance();
        
        setupEventHandlers();
    }

    private void setupEventHandlers() {
        // Set up start button listener
        controlPanel.setStartButtonListener(event -> startSorting());
        
        // Set up reset button listener
        controlPanel.setResetButtonListener(event -> resetSorting());
    }

    public void startSorting() {
        if (isSorting) {
            controlPanel.setStatusText("Already sorting...");
            return;
        }

        try {
            isSorting = true;
            controlPanel.disableControls();
            controlPanel.setStatusText("Generating array...");

            // Get parameters from control panel
            int arraySize = controlPanel.getArraySize();
            AlgorithmType algorithmType = controlPanel.getSelectedAlgorithm();
            int animationDelay = controlPanel.getAnimationDelay();

            // Generate random array
            currentArray = ArrayGenerator.generateRandomArray(arraySize);
            
            // Initialize visualization
            visualizer.initialize(currentArray);
            
            // Reset all bar colors to normal blue
            for (int i = 0; i < arraySize; i++) {
                visualizer.setBarColor(i, ColorPalette.NORMAL_COLOR);
            }
            
            controlPanel.setStatusText("Sorting started with " + algorithmType + "...");

            // Run sorting on separate thread with smaller default delay
            sortingThread = new Thread(() -> {
                try {
                    performSort(arraySize, algorithmType, Math.max(animationDelay, 10));
                } catch (Exception e) {
                    logger.error("Error during sorting", e);
                    Platform.runLater(() -> controlPanel.setStatusText("Error during sorting: " + e.getMessage()));
                }
            });
            sortingThread.setDaemon(true);
            sortingThread.start();

        } catch (Exception e) {
            logger.error("Failed to start sorting", e);
            controlPanel.setStatusText("Error: " + e.getMessage());
            isSorting = false;
            controlPanel.enableControls();
        }
    }

    private void performSort(int arraySize, AlgorithmType algorithmType, int animationDelay) {
        try {
            // Create swap callback for UI updates
            com.sortingvisualizer.algorithm.SwapCallback swapCallback = 
                    (i, j, isComparing) -> handleSwap(i, j, isComparing);
            
            // Create algorithm instance with callback and delay
            SortAlgorithm algorithm = SortFactory.createSorter(algorithmType, animationDelay, swapCallback);
            
            // Wrap with decorator to measure execution time
            SortLoggerDecorator decorator = new SortLoggerDecorator(algorithm, algorithmType.toString());
            
            // Perform the sort
            decorator.sort(currentArray);

            // Handle sort completion
            Platform.runLater(this::handleSortComplete);
            
            // Save to database
            LocalDateTime now = LocalDateTime.now();
            SimulationHistory history = new SimulationHistory(
                    algorithmType.toString(),
                    arraySize,
                    decorator.getExecutionTimeMs(),
                    now.toString()
            );
            
            try {
                dbManager.saveSimulation(history);
                logger.info("Simulation saved: {}", history);
                
                // Update history panel on UI thread
                Platform.runLater(() -> {
                    historyPanel.addHistoryRecord(history);
                    controlPanel.setStatusText("Sorting completed! Time: " + 
                            decorator.getExecutionTimeMs() + "ms");
                });
            } catch (SQLException e) {
                logger.error("Failed to save simulation to database", e);
                Platform.runLater(() -> controlPanel.setStatusText("Sorting completed but failed to save to database"));
            }

        } catch (Exception e) {
            logger.error("Error during sort operation", e);
            Platform.runLater(() -> controlPanel.setStatusText("Error: " + e.getMessage()));
        } finally {
            isSorting = false;
            Platform.runLater(() -> controlPanel.enableControls());
        }
    }

    public void handleSwap(int i, int j, boolean isComparing) {
        try {
            if (isComparing) {
                // Yellow for comparing
                Platform.runLater(() -> {
                    visualizer.setBarColor(i, ColorPalette.COMPARING_COLOR);
                    visualizer.setBarColor(j, ColorPalette.COMPARING_COLOR);
                });
            } else {
                // Red for swapping
                Platform.runLater(() -> {
                    visualizer.setBarColor(i, ColorPalette.SORTED_COLOR);
                    visualizer.setBarColor(j, ColorPalette.SORTED_COLOR);
                });
                
                // Wait for UI to update
                Thread.sleep(50);
                
                // Swap the elements in visualization
                Platform.runLater(() -> {
                    visualizer.animateSwap(i, j);
                    // Reset colors after swap
                    visualizer.setBarColor(i, ColorPalette.NORMAL_COLOR);
                    visualizer.setBarColor(j, ColorPalette.NORMAL_COLOR);
                });
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void handleSortComplete() {
        // Color all bars green to indicate sorting is complete
        int size = currentArray.length;
        for (int i = 0; i < size; i++) {
            visualizer.setBarColor(i, ColorPalette.SORTED_COLOR);
        }
        logger.info("Sorting completed");
    }

    public void resetSorting() {
        if (isSorting) {
            controlPanel.setStatusText("Cannot reset while sorting...");
            return;
        }

        try {
            isSorting = true;
            controlPanel.setStatusText("Resetting...");
            
            // Generate new random array
            int arraySize = controlPanel.getArraySize();
            currentArray = ArrayGenerator.generateRandomArray(arraySize);
            
            // Reset visualization
            visualizer.initialize(currentArray);
            controlPanel.setStatusText("Ready to sort");
            
            isSorting = false;
        } catch (Exception e) {
            logger.error("Failed to reset", e);
            controlPanel.setStatusText("Error during reset: " + e.getMessage());
            isSorting = false;
        }
    }
}
