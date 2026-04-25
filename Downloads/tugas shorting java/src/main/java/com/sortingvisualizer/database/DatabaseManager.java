package com.sortingvisualizer.database;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.sortingvisualizer.model.SimulationHistory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.List;

/**
 * Singleton pattern for database management
 * Handles all database operations using ORMLite ORM
 */
public class DatabaseManager {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseManager.class);
    private static DatabaseManager instance;

    private Dao<SimulationHistory, Long> dao;
    private ConnectionSource connectionSource;

    private DatabaseManager() {
        // Private constructor for singleton pattern
    }

    /**
     * Gets or creates the singleton instance
     * @return DatabaseManager instance
     */
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Initializes the database connection
     * @throws SQLException if database connection fails
     */
    public void initializeDatabase() throws SQLException {
        try {
            // Create directory if it doesn't exist
            Files.createDirectories(Paths.get(DatabaseConfig.DATABASE_PATH));

            // Create connection source
            connectionSource = new JdbcConnectionSource(DatabaseConfig.DATABASE_URL);

            // Create DAO
            dao = DaoManager.createDao(connectionSource, SimulationHistory.class);

            // Create table if it doesn't exist
            TableUtils.createTableIfNotExists(connectionSource, SimulationHistory.class);

            logger.info("Database initialized successfully at: {}", DatabaseConfig.DATABASE_URL);
        } catch (SQLException e) {
            logger.error("Failed to initialize database", e);
            throw e;
        } catch (IOException e) {
            logger.error("Failed to create database directory", e);
            throw new SQLException("Failed to create database directory", e);
        }
    }

    /**
     * Saves a simulation to the database
     * @param history the simulation history to save
     * @throws SQLException if save operation fails
     */
    public void saveSimulation(SimulationHistory history) throws SQLException {
        try {
            dao.create(history);
            logger.info("Simulation saved: {}", history);
        } catch (SQLException e) {
            logger.error("Failed to save simulation", e);
            throw e;
        }
    }

    /**
     * Retrieves all simulations from the database
     * @return list of all simulation histories
     * @throws SQLException if query fails
     */
    public List<SimulationHistory> getAllSimulations() throws SQLException {
        try {
            List<SimulationHistory> results = dao.queryForAll();
            logger.info("Retrieved {} simulations from database", results.size());
            return results;
        } catch (SQLException e) {
            logger.error("Failed to retrieve simulations", e);
            throw e;
        }
    }

    /**
     * Deletes all simulations from the database
     * @throws SQLException if delete operation fails
     */
    public void deleteAllSimulations() throws SQLException {
        try {
            dao.deleteBuilder().delete();
            logger.info("All simulations deleted");
        } catch (SQLException e) {
            logger.error("Failed to delete all simulations", e);
            throw e;
        }
    }

    /**
     * Closes the database connection
     * @throws IOException if close operation fails
     */
    public void closeDatabase() throws IOException {
        try {
            if (connectionSource != null) {
                connectionSource.close();
                logger.info("Database connection closed");
            }
        } catch (IOException e) {
            logger.error("Failed to close database connection", e);
            throw e;
        } catch (Exception e) {
            logger.error("Failed to close database connection", e);
            throw new IOException("Failed to close database connection", e);
        }
    }
}
