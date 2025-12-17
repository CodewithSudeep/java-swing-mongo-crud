package com.app.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MongoDB Connection Utility Class
 * Manages database connection using Singleton pattern
 */
public class MongoDBConnection {
    private static final Logger logger = LoggerFactory.getLogger(MongoDBConnection.class);
    private static MongoDBConnection instance;
    private MongoClient mongoClient;
    private MongoDatabase database;

    // MongoDB Configuration
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "studentdb";

    /**
     * Private constructor to implement Singleton pattern
     */
    private MongoDBConnection() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            logger.info("Successfully connected to MongoDB database: {}", DATABASE_NAME);
        } catch (Exception e) {
            logger.error("Failed to connect to MongoDB: {}", e.getMessage());
            throw new RuntimeException("Database connection failed", e);
        }
    }

    /**
     * Get singleton instance of MongoDBConnection
     */
    public static synchronized MongoDBConnection getInstance() {
        if (instance == null) {
            instance = new MongoDBConnection();
        }
        return instance;
    }

    /**
     * Get the database instance
     */
    public MongoDatabase getDatabase() {
        return database;
    }

    /**
     * Close the database connection
     */
    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
            logger.info("MongoDB connection closed");
        }
    }
}

