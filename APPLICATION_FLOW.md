# Application Flow Diagrams

## 🔄 System Flow

### Application Startup Flow

```
1. User starts application
   ↓
2. Main.java executes
   ↓
3. Sets system Look & Feel
   ↓
4. Creates StudentManagementUI on EDT
   ↓
5. MongoDBConnection.getInstance()
   ├─ Connects to MongoDB (localhost:27017)
   └─ Gets database (studentdb)
   ↓
6. StudentDAO initialized with collection (students)
   ↓
7. GUI window displays
   ↓
8. loadStudents() - Fetches all students from DB
   ↓
9. Populates table with student data
   ↓
10. Application ready for user interaction
```

---

## 📝 CRUD Operations Flow

### CREATE Operation (Add Student)

```
User fills form
   ↓
User clicks "Add" button
   ↓
addStudent() triggered
   ↓
validateForm()
   ├─ Check name not empty
   ├─ Check email not empty
   ├─ Check age is valid (1-150)
   └─ Check course not empty
   ↓
Create Student object
   ↓
StudentDAO.createStudent()
   ├─ Convert Student to Document
   ├─ Insert into MongoDB collection
   └─ Capture generated ObjectId
   ↓
Show success message
   ↓
loadStudents() - Refresh table
   ↓
clearForm() - Clear input fields
```

### READ Operation (View Students)

```
Application loads OR User clicks "Refresh"
   ↓
loadStudents() triggered
   ↓
StudentDAO.getAllStudents()
   ├─ Query MongoDB: db.students.find()
   ├─ Iterate through cursor
   └─ Convert Documents to Student objects
   ↓
Clear table model
   ↓
Add each student as table row
   ↓
Display updated table
```

### UPDATE Operation (Edit Student)

```
User clicks table row
   ↓
Table selection listener triggered
   ↓
populateFormFromTable()
   ├─ Get ObjectId from selected row
   ├─ StudentDAO.getStudentById()
   └─ Populate form fields with student data
   ↓
User modifies form fields
   ↓
User clicks "Update" button
   ↓
updateStudent() triggered
   ↓
Check if student is selected
   ↓
validateForm()
   ↓
Update selectedStudent object
   ↓
StudentDAO.updateStudent()
   ├─ Create query: { _id: ObjectId }
   ├─ Create update: { $set: {...fields} }
   └─ Execute updateOne()
   ↓
Show success message
   ↓
loadStudents() - Refresh table
```

### DELETE Operation (Remove Student)

```
User clicks table row
   ↓
Student selected
   ↓
User clicks "Delete" button
   ↓
deleteStudent() triggered
   ↓
Check if student is selected
   ↓
Show confirmation dialog
   ├─ User clicks "Yes" → Continue
   └─ User clicks "No" → Cancel operation
   ↓
StudentDAO.deleteStudent(ObjectId)
   ├─ Create query: { _id: ObjectId }
   └─ Execute deleteOne()
   ↓
Show success message
   ↓
loadStudents() - Refresh table
   ↓
clearForm() - Clear selection
```

---

## 🔍 Search Operation Flow

```
User enters name in search field
   ↓
User clicks "Search" button
   ↓
searchStudents() triggered
   ↓
Validate search text not empty
   ↓
StudentDAO.searchStudentsByName()
   ├─ Create regex query: { name: { $regex: "...", $options: "i" } }
   ├─ Execute find()
   └─ Convert results to Student objects
   ↓
Clear table
   ↓
Populate table with search results
   ↓
If no results, show "No students found" message
```

---

## 🗄️ Database Connection Pattern

### Singleton Pattern Implementation

```
First Access:
   MongoDBConnection.getInstance()
      ↓
   Check if instance == null
      ↓ YES
   Create new MongoDBConnection()
      ↓
   MongoClients.create(CONNECTION_STRING)
      ↓
   Get database reference
      ↓
   Store in singleton instance
      ↓
   Return instance

Subsequent Access:
   MongoDBConnection.getInstance()
      ↓
   Check if instance == null
      ↓ NO
   Return existing instance
```

---

## 🎯 User Interaction Flow

### Typical User Session

```
START
   ↓
Open Application
   ↓
┌─────────────────────────────┐
│  View All Students (Auto)   │
└─────────────────────────────┘
   ↓
┌─────────────────────────────┐
│  Choose Action:             │
│  1. Add new student         │
│  2. Search for student      │
│  3. Edit student            │
│  4. Delete student          │
│  5. Exit                    │
└─────────────────────────────┘
   ↓
ACTION 1: Add Student
   ├─ Fill form
   ├─ Click "Add"
   ├─ See confirmation
   └─ View updated table
   ↓
ACTION 2: Search
   ├─ Type name
   ├─ Click "Search"
   ├─ View results
   └─ Click "Refresh" to see all
   ↓
ACTION 3: Edit
   ├─ Click row
   ├─ Modify form
   ├─ Click "Update"
   ├─ See confirmation
   └─ View updated table
   ↓
ACTION 4: Delete
   ├─ Click row
   ├─ Click "Delete"
   ├─ Confirm
   ├─ See confirmation
   └─ View updated table
   ↓
Close Application
   ↓
END
```

---

## ⚡ Event Handling Flow

### Button Click Events

```
USER ACTION                    EVENT HANDLER              DATABASE OPERATION
─────────────────────────────────────────────────────────────────────────────

[Add Button]         →        addStudent()        →      DAO.createStudent()
                                                             ↓
                                                      MongoDB: insertOne()

[Update Button]      →        updateStudent()     →      DAO.updateStudent()
                                                             ↓
                                                      MongoDB: updateOne()

[Delete Button]      →        deleteStudent()     →      DAO.deleteStudent()
                                                             ↓
                                                      MongoDB: deleteOne()

[Search Button]      →        searchStudents()    →      DAO.searchByName()
                                                             ↓
                                                      MongoDB: find({regex})

[Refresh Button]     →        loadStudents()      →      DAO.getAllStudents()
                                                             ↓
                                                      MongoDB: find()

[Clear Button]       →        clearForm()         →      (No DB operation)

[Table Row Click]    →        populateForm()      →      DAO.getStudentById()
                                                             ↓
                                                      MongoDB: findOne()
```

---

## 🔐 Data Validation Flow

```
User submits form
   ↓
┌─────────────────────────────┐
│  validateForm()             │
└─────────────────────────────┘
   ↓
Check: Name not empty?
   ├─ NO → Show error "Please enter student name"
   └─ YES → Continue
   ↓
Check: Email not empty?
   ├─ NO → Show error "Please enter email"
   └─ YES → Continue
   ↓
Check: Age is valid number (1-150)?
   ├─ NO → Show error "Please enter valid age"
   └─ YES → Continue
   ↓
Check: Course not empty?
   ├─ NO → Show error "Please enter course name"
   └─ YES → Continue
   ↓
All validations passed
   ↓
Proceed with database operation
```

---

## 🔄 MongoDB Document Conversion

### Java Object ↔ MongoDB Document

```
JAVA → MONGODB (Save)

Student object
   ↓
student.toDocument()
   ↓
Document {
   "_id": ObjectId,
   "name": String,
   "email": String,
   "age": Integer,
   "course": String
}
   ↓
collection.insertOne(doc)


MONGODB → JAVA (Retrieve)

collection.find()
   ↓
Document from MongoDB
   ↓
Student.fromDocument(doc)
   ↓
Student object
   ├─ id: ObjectId
   ├─ name: String
   ├─ email: String
   ├─ age: int
   └─ course: String
```

---

## 📊 Table Update Flow

```
Database operation completes
   ↓
loadStudents() called
   ↓
tableModel.setRowCount(0)  // Clear existing rows
   ↓
Get all students from DAO
   ↓
For each student:
   ├─ Create Object[] row
   ├─ Add: [ID, Name, Email, Age, Course]
   └─ tableModel.addRow(row)
   ↓
Table displays updated data
   ↓
clearForm() called
   ├─ Clear all text fields
   ├─ Clear selectedStudent
   └─ Clear table selection
```

---

## 🎨 UI Component Hierarchy

```
JFrame (StudentManagementUI)
│
├─ Main Panel (BorderLayout)
│  ├─ NORTH: Header Panel
│  │  └─ Title + Subtitle
│  │
│  ├─ WEST: Form Panel (BoxLayout)
│  │  ├─ Form Title
│  │  ├─ Name Field
│  │  ├─ Email Field
│  │  ├─ Age Field
│  │  ├─ Course Field
│  │  └─ Button Panel (GridLayout)
│  │     ├─ Add Button
│  │     ├─ Update Button
│  │     ├─ Delete Button
│  │     └─ Clear Button
│  │
│  └─ CENTER: Table Panel (BorderLayout)
│     ├─ NORTH: Search Panel
│     │  ├─ Search Field
│     │  ├─ Search Button
│     │  └─ Refresh Button
│     │
│     └─ CENTER: JScrollPane
│        └─ JTable (Student Data)
│           └─ DefaultTableModel
│              ├─ Column: ID
│              ├─ Column: Name
│              ├─ Column: Email
│              ├─ Column: Age
│              └─ Column: Course
```

---

## 🚀 Complete Request-Response Cycle

```
USER                    UI LAYER              DAO LAYER            DATABASE
─────────────────────────────────────────────────────────────────────────

Click "Add"              →
                    Validate input
                    Create Student            →
                                         toDocument()
                                         createStudent()          →
                                                              insertOne()
                                                                  ↓
                                                              Success
                                         ← ObjectId created
                    ← Boolean (true)
Show success msg
Refresh table            →
                    loadStudents()            →
                                         getAllStudents()         →
                                                              find()
                                                                  ↓
                                                              Documents
                                         ← List<Student>
Update table view   ←
```

---

## 💡 Error Handling Flow

```
Operation attempted
   ↓
Try {
   Database operation
}
   ↓
Success? ──YES──→ Return success
   │              ↓
   │         Show success message
   │              ↓
   │         Refresh UI
   │
   NO
   ↓
Catch Exception
   ↓
Log error
   ↓
Show user-friendly error dialog
   ↓
Keep UI in consistent state
   ↓
Allow user to retry
```

---

This flow documentation helps visualize how all components work together! 🎯

