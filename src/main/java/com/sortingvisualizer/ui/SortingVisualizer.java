package com.sortingvisualizer.ui;

import com.sortingvisualizer.util.ColorPalette;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Visualization component for displaying sorting arrays as bar chart
 */
public class SortingVisualizer extends Pane {
    private List<Rectangle> bars;
    private HBox barContainer;
    private int arraySize;
    private int[] currentArray;
    private int animationDelay;

    public SortingVisualizer() {
        this.bars = new ArrayList<>();
        this.animationDelay = 500;
        this.barContainer = new HBox();
        this.barContainer.setSpacing(2);
        this.barContainer.setPadding(new Insets(10));
        this.getChildren().add(barContainer);
        this.setStyle("-fx-border-color: #bdc3c7; -fx-border-width: 1;");
    }

    /**
     * Initializes the visualization with an array
     * @param array the array to visualize
     */
    public void initialize(int[] array) {
        this.currentArray = array.clone();
        this.arraySize = array.length;
        bars.clear();
        barContainer.getChildren().clear();

        double containerWidth = getWidth() > 0 ? getWidth() : 1000;
        double barWidth = Math.max((containerWidth - 20) / arraySize - 2, 1);
        double maxValue = arraySize;

        for (int i = 0; i < arraySize; i++) {
            double height = (array[i] / maxValue) * 600;
            Rectangle bar = new Rectangle(barWidth, height);
            bar.setFill(ColorPalette.NORMAL_COLOR);
            bar.setStroke(ColorPalette.TEXT_COLOR);
            bar.setStrokeWidth(0.5);
            bars.add(bar);
            barContainer.getChildren().add(bar);
        }
    }

    /**
     * Updates a single bar's height
     * @param index the index of the bar
     * @param value the new value
     */
    public void updateBar(int index, int value) {
        if (index >= 0 && index < bars.size()) {
            Rectangle bar = bars.get(index);
            double maxValue = arraySize;
            double height = (value / maxValue) * 600;
            bar.setHeight(height);
            currentArray[index] = value;
        }
    }

    /**
     * Sets the color of a bar
     * @param index the index of the bar
     * @param color the new color
     */
    public void setBarColor(int index, javafx.scene.paint.Color color) {
        if (index >= 0 && index < bars.size()) {
            bars.get(index).setFill(color);
        }
    }

    /**
     * Animates a swap between two bars
     * @param index1 first index
     * @param index2 second index
     */
    public void animateSwap(int index1, int index2) {
        if (index1 >= 0 && index1 < bars.size() && index2 >= 0 && index2 < bars.size()) {
            // Swap heights based on values
            int tempValue = currentArray[index1];
            currentArray[index1] = currentArray[index2];
            currentArray[index2] = tempValue;
            
            // Update visual heights
            updateBarHeights(index1, index2);
        }
    }
    
    /**
     * Updates bar heights to match the values
     */
    private void updateBarHeights(int... indices) {
        double maxValue = arraySize;
        for (int index : indices) {
            if (index >= 0 && index < bars.size()) {
                Rectangle bar = bars.get(index);
                double height = (currentArray[index] / (double) maxValue) * 600;
                bar.setHeight(height);
            }
        }
    }
    
    /**
     * Updates all bars to match current array
     */
    public void updateAllBars() {
        double maxValue = arraySize;
        for (int i = 0; i < bars.size(); i++) {
            Rectangle bar = bars.get(i);
            double height = (currentArray[i] / (double) maxValue) * 600;
            bar.setHeight(height);
        }
    }

    /**
     * Resets visualization to initial state
     */
    public void resetVisualization() {
        for (Rectangle bar : bars) {
            bar.setFill(ColorPalette.NORMAL_COLOR);
        }
    }

    /**
     * Gets a bar at specific index
     * @param index the index
     * @return the Rectangle bar
     */
    public Rectangle getBar(int index) {
        if (index >= 0 && index < bars.size()) {
            return bars.get(index);
        }
        return null;
    }

    /**
     * Sets the animation delay
     * @param delayMs delay in milliseconds
     */
    public void setAnimationDelay(int delayMs) {
        this.animationDelay = delayMs;
    }

    /**
     * Highlights all bars as sorted (green)
     */
    public void highlightAsSorted() {
        for (Rectangle bar : bars) {
            bar.setFill(ColorPalette.SORTED_COLOR);
        }
    }

    public int getArraySize() {
        return arraySize;
    }

    public int[] getCurrentArray() {
        return currentArray;
    }
}
