# Student Management System - Java Swing + MongoDB

A full-stack desktop application built with Java Swing for the frontend and MongoDB for the database. This application provides a modern, user-friendly interface to manage student records with complete CRUD (Create, Read, Update, Delete) operations.

## Features

✨ **Complete CRUD Operations**
- Add new students with validation
- View all students in a sortable table
- Update student information
- Delete students with confirmation
- Search students by name

🎨 **Modern UI/UX**
- Clean and intuitive interface
- Color-coded action buttons
- Responsive table layout
- Form validation with helpful error messages
- Hover effects and visual feedback

🗄️ **MongoDB Integration**
- Singleton database connection pattern
- Efficient data operations with DAO pattern
- Full MongoDB query support
- Automatic connection management

## 📸 Screenshots

### Application Interface
![Student Management System UI](ss/app.png)
*Modern Java Swing interface with form-based input, interactive table, and color-coded action buttons*

### MongoDB Compass - Database View
![MongoDB Compass](ss/db.png)
*Student data stored in MongoDB - viewable and manageable through MongoDB Compass*

## Technology Stack

- **Frontend**: Java Swing
- **Backend**: Java 11+
- **Database**: MongoDB
- **Build Tool**: Maven
- **Driver**: MongoDB Java Driver 4.11.1
- **Logging**: SLF4J

## Prerequisites

Before running this application, make sure you have:

1. **Java Development Kit (JDK) 11 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Maven**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **MongoDB**
   - Download from: https://www.mongodb.com/try/download/community
   - MongoDB should be running on `localhost:27017` (default)
   - Verify MongoDB is running: `mongosh` or `mongo`

## Installation & Setup

### 1. Clone or Download the Project

If you have the project folder, navigate to it:

```bash
cd javaproject
```

### 2. Start MongoDB

Make sure MongoDB is running on your system:

**Windows:**
```bash
# If MongoDB is installed as a service, it should already be running
# Otherwise, start it manually:
"C:\Program Files\MongoDB\Server\7.0\bin\mongod.exe"
```

**Linux/Mac:**
```bash
# Start MongoDB service
sudo systemctl start mongod

# Or run MongoDB directly
mongod --dbpath /path/to/data/directory
```

To verify MongoDB is running, open a new terminal and connect:
```bash
mongosh
# or for older versions:
mongo
```

### 3. Build the Project

Clean and compile the project using Maven:

```bash
mvn clean compile
```

### 4. Run the Application

Execute the main class:

```bash
mvn exec:java -Dexec.mainClass="com.app.Main"
```

Or build a JAR file and run it:

```bash
mvn clean package
java -jar target/student-management-1.0-SNAPSHOT.jar
```

## Project Structure

```
javaproject/
├── pom.xml                                 # Maven configuration
├── README.md                               # This file
└── src/
    └── main/
        └── java/
            └── com/
                └── app/
                    ├── Main.java           # Application entry point
                    ├── config/
                    │   └── MongoDBConnection.java  # Database connection
                    ├── model/
                    │   └── Student.java    # Student entity
                    ├── dao/
                    │   └── StudentDAO.java # Data Access Object
                    └── ui/
                        └── StudentManagementUI.java  # Swing GUI
```

## Database Configuration

The application connects to MongoDB using these default settings:

- **Connection String**: `mongodb://localhost:27017`
- **Database Name**: `studentdb`
- **Collection Name**: `students`

To change these settings, edit `src/main/java/com/app/config/MongoDBConnection.java`:

```java
private static final String CONNECTION_STRING = "mongodb://localhost:27017";
private static final String DATABASE_NAME = "studentdb";
```

## Usage Guide

### Adding a Student

1. Fill in all the form fields (Name, Email, Age, Course)
2. Click the **Add** button (green)
3. The student will be added to the database and appear in the table

### Viewing Students

- All students are displayed in the table when the application starts
- Click **Refresh** to reload all students from the database

### Updating a Student

1. Click on a row in the table to select a student
2. The form will populate with the student's information
3. Modify the fields as needed
4. Click the **Update** button (blue)

### Deleting a Student

1. Click on a row in the table to select a student
2. Click the **Delete** button (red)
3. Confirm the deletion in the dialog

### Searching for Students

1. Enter a name (or part of a name) in the search field
2. Click the **Search** button (orange)
3. The table will show only matching students
4. Click **Refresh** to show all students again

### Clearing the Form

- Click the **Clear** button (gray) to reset all form fields

## Troubleshooting

### MongoDB Connection Error

**Error**: "Failed to connect to MongoDB"

**Solution**:
1. Verify MongoDB is running: `mongosh` or check Task Manager (Windows)
2. Check if MongoDB is listening on port 27017
3. Ensure no firewall is blocking the connection

### Maven Build Errors

**Error**: "mvn: command not found"

**Solution**:
1. Verify Maven is installed: `mvn -version`
2. Add Maven to your PATH environment variable
3. Restart your terminal/command prompt

### Java Version Issues

**Error**: "Unsupported class file version"

**Solution**:
1. Ensure you're using JDK 11 or higher: `java -version`
2. Update your Java installation if needed
3. Set JAVA_HOME environment variable correctly

## MongoDB Shell Commands

To view data in MongoDB directly:

```bash
# Connect to MongoDB
mongosh

# Switch to the database
use studentdb

# View all students
db.students.find().pretty()

# Count students
db.students.countDocuments()

# Delete all students (if needed)
db.students.deleteMany({})

# Drop the entire database (if needed)
db.dropDatabase()
```

## Development

### Adding New Features

1. **Model Layer**: Add new fields to `Student.java`
2. **DAO Layer**: Implement new queries in `StudentDAO.java`
3. **UI Layer**: Add new components to `StudentManagementUI.java`

### Testing Database Operations

You can test the DAO layer independently:

```java
public static void main(String[] args) {
    StudentDAO dao = new StudentDAO();
    
    // Test create
    Student student = new Student("John Doe", "john@example.com", 20, "Computer Science");
    dao.createStudent(student);
    
    // Test read
    List<Student> students = dao.getAllStudents();
    students.forEach(System.out::println);
}
```

## Features to Add (Future Enhancements)

- [ ] Export student data to CSV/Excel
- [ ] Import students from file
- [ ] Advanced search with filters (age range, course)
- [ ] Student profile pictures
- [ ] Authentication and user management
- [ ] Print student reports
- [ ] Dark mode theme

## License

This project is open source and available for educational purposes.

## Contact & Support

For issues or questions:
- Check the troubleshooting section above
- Review MongoDB documentation: https://www.mongodb.com/docs/
- Java Swing tutorial: https://docs.oracle.com/javase/tutorial/uiswing/

---

**Built with ❤️ using Java Swing and MongoDB**

