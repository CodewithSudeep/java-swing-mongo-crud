package com.app.dao;

import com.app.config.MongoDBConnection;
import com.app.model.Student;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student operations
 * Handles all CRUD operations with MongoDB
 */
public class StudentDAO {
    private static final Logger logger = LoggerFactory.getLogger(StudentDAO.class);
    private final MongoCollection<Document> collection;

    public StudentDAO() {
        MongoDBConnection dbConnection = MongoDBConnection.getInstance();
        this.collection = dbConnection.getDatabase().getCollection("students");
    }

    /**
     * Create a new student
     */
    public boolean createStudent(Student student) {
        try {
            Document doc = student.toDocument();
            collection.insertOne(doc);
            student.setId(doc.getObjectId("_id"));
            logger.info("Student created successfully: {}", student.getName());
            return true;
        } catch (Exception e) {
            logger.error("Error creating student: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try (MongoCursor<Document> cursor = collection.find().iterator()) {
            while (cursor.hasNext()) {
                Student student = Student.fromDocument(cursor.next());
                if (student != null) {
                    students.add(student);
                }
            }
            logger.info("Retrieved {} students", students.size());
        } catch (Exception e) {
            logger.error("Error retrieving students: {}", e.getMessage());
        }
        return students;
    }

    /**
     * Get student by ID
     */
    public Student getStudentById(ObjectId id) {
        try {
            Document doc = collection.find(new Document("_id", id)).first();
            return Student.fromDocument(doc);
        } catch (Exception e) {
            logger.error("Error retrieving student by ID: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Search students by name
     */
    public List<Student> searchStudentsByName(String name) {
        List<Student> students = new ArrayList<>();
        try {
            Document query = new Document("name", new Document("$regex", name).append("$options", "i"));
            try (MongoCursor<Document> cursor = collection.find(query).iterator()) {
                while (cursor.hasNext()) {
                    Student student = Student.fromDocument(cursor.next());
                    if (student != null) {
                        students.add(student);
                    }
                }
            }
            logger.info("Found {} students matching '{}'", students.size(), name);
        } catch (Exception e) {
            logger.error("Error searching students: {}", e.getMessage());
        }
        return students;
    }

    /**
     * Update a student
     */
    public boolean updateStudent(Student student) {
        try {
            Document query = new Document("_id", student.getId());
            Document update = new Document("$set", new Document()
                    .append("name", student.getName())
                    .append("email", student.getEmail())
                    .append("age", student.getAge())
                    .append("course", student.getCourse()));
            
            UpdateResult result = collection.updateOne(query, update);
            boolean success = result.getModifiedCount() > 0;
            if (success) {
                logger.info("Student updated successfully: {}", student.getName());
            }
            return success;
        } catch (Exception e) {
            logger.error("Error updating student: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Delete a student
     */
    public boolean deleteStudent(ObjectId id) {
        try {
            Document query = new Document("_id", id);
            DeleteResult result = collection.deleteOne(query);
            boolean success = result.getDeletedCount() > 0;
            if (success) {
                logger.info("Student deleted successfully");
            }
            return success;
        } catch (Exception e) {
            logger.error("Error deleting student: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Get total student count
     */
    public long getStudentCount() {
        try {
            return collection.countDocuments();
        } catch (Exception e) {
            logger.error("Error getting student count: {}", e.getMessage());
            return 0;
        }
    }
}

