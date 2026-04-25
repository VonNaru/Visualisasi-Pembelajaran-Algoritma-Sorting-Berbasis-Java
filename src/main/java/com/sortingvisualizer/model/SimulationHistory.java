package com.sortingvisualizer.model;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import java.time.LocalDateTime;

/**
 * ORM Entity for storing simulation history
 * Persists sorting simulation data to database
 */
@DatabaseTable(tableName = "simulation_history")
public class SimulationHistory {

    @DatabaseField(generatedId = true)
    private Long id;

    @DatabaseField(columnName = "algorithm_name", canBeNull = false)
    private String algorithmName;

    @DatabaseField(columnName = "array_size", canBeNull = false)
    private int arraySize;

    @DatabaseField(columnName = "execution_time_ms", canBeNull = false)
    private long executionTimeMs;

    @DatabaseField(columnName = "timestamp", canBeNull = false)
    private String timestamp;

    // Default constructor required by ORM
    public SimulationHistory() {
    }

    /**
     * Full constructor
     * @param algorithmName name of the sorting algorithm
     * @param arraySize size of the array sorted
     * @param executionTimeMs execution time in milliseconds
     * @param timestamp time when sorting was performed
     */
    public SimulationHistory(String algorithmName, int arraySize, long executionTimeMs, String timestamp) {
        this.algorithmName = algorithmName;
        this.arraySize = arraySize;
        this.executionTimeMs = executionTimeMs;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public void setAlgorithmName(String algorithmName) {
        this.algorithmName = algorithmName;
    }

    public int getArraySize() {
        return arraySize;
    }

    public void setArraySize(int arraySize) {
        this.arraySize = arraySize;
    }

    public long getExecutionTimeMs() {
        return executionTimeMs;
    }

    public void setExecutionTimeMs(long executionTimeMs) {
        this.executionTimeMs = executionTimeMs;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "SimulationHistory{" +
                "id=" + id +
                ", algorithmName='" + algorithmName + '\'' +
                ", arraySize=" + arraySize +
                ", executionTimeMs=" + executionTimeMs +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }
}
