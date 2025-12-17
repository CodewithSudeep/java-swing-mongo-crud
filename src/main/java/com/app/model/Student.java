package com.app.model;

import org.bson.Document;
import org.bson.types.ObjectId;

/**
 * Student Entity Class
 * Represents a student in the system
 */
public class Student {
    private ObjectId id;
    private String name;
    private String email;
    private int age;
    private String course;

    // Constructors
    public Student() {
    }

    public Student(String name, String email, int age, String course) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public Student(ObjectId id, String name, String email, int age, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    // Getters and Setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    /**
     * Convert Student object to MongoDB Document
     */
    public Document toDocument() {
        Document doc = new Document();
        if (id != null) {
            doc.append("_id", id);
        }
        doc.append("name", name)
           .append("email", email)
           .append("age", age)
           .append("course", course);
        return doc;
    }

    /**
     * Create Student object from MongoDB Document
     */
    public static Student fromDocument(Document doc) {
        if (doc == null) {
            return null;
        }
        
        Student student = new Student();
        student.setId(doc.getObjectId("_id"));
        student.setName(doc.getString("name"));
        student.setEmail(doc.getString("email"));
        student.setAge(doc.getInteger("age", 0));
        student.setCourse(doc.getString("course"));
        return student;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", course='" + course + '\'' +
                '}';
    }
}

