# Quick Start Guide

## 🚀 Get Started in 3 Steps

### Step 1: Start MongoDB

Make sure MongoDB is running on your computer:

**Windows:**
- MongoDB should start automatically if installed as a service
- Or open Command Prompt and run: `"C:\Program Files\MongoDB\Server\7.0\bin\mongod.exe"`

**Verify MongoDB is running:**
```bash
mongosh
# You should see MongoDB shell prompt
```

### Step 2: Build the Project

Open Command Prompt/Terminal in the project folder and run:

```bash
mvn clean compile
```

This will download all dependencies and compile the Java code.

### Step 3: Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.app.Main"
```

The Student Management System window will open!

## 📝 Quick Usage

1. **Add a Student**: Fill the form on the left and click "Add"
2. **View Students**: All students appear in the table
3. **Edit a Student**: Click a row in the table, modify the form, click "Update"
4. **Delete a Student**: Click a row, click "Delete"
5. **Search**: Type a name in the search box and click "Search"

## ⚠️ Common Issues

**"Failed to connect to MongoDB"**
- Make sure MongoDB is running (Step 1)
- Check if port 27017 is available

**"mvn: command not found"**
- Install Maven from https://maven.apache.org/download.cgi
- Add Maven to your PATH

**Java version error**
- Install JDK 11 or higher from https://www.oracle.com/java/technologies/downloads/

## 💻 Using VS Code (Alternative)

If you're using **Visual Studio Code**, install these extensions for the best experience:

### Required Extensions:

1. **Extension Pack for Java** (by Microsoft)
   - Includes Java language support, debugging, testing, and Maven
   - Install: Open VS Code → Extensions (`Ctrl+Shift+X`) → Search "Extension Pack for Java"
   - Or install via command: `code --install-extension vscjava.vscode-java-pack`

2. **Maven for Java** (by Microsoft)
   - Already included in Extension Pack for Java
   - Provides Maven project management
   - View Maven projects in sidebar

### VS Code Quick Setup:

1. **Open the project:**
   - File → Open Folder → Select `javaproject` folder

2. **Wait for Java extension to load:**
   - VS Code will detect the Maven project automatically
   - Bottom right: "Resolving dependencies..." notification

3. **Run the application:**
   - **Method 1:** Open `src/main/java/com/app/Main.java` → Click "Run" button above `main` method
   - **Method 2:** Press `F5` → Select "Java" → Choose "Main"
   - **Method 3:** Open Command Palette (`Ctrl+Shift+P`) → Type "Java: Run" → Select Main class

4. **Maven commands in VS Code:**
   - Click on Maven icon in sidebar
   - Expand project → Lifecycle
   - Right-click `compile` → Run
   - Right-click `exec:java` → Run

### Useful VS Code Extensions (Optional):

- **MongoDB for VS Code** - View and manage MongoDB data directly in VS Code
- **GitLens** - Enhanced Git integration
- **Prettier** - Code formatting

---

## 🎯 First Time Setup Checklist

- [ ] JDK 11+ installed (`java -version`)
- [ ] Maven installed (`mvn -version`)
- [ ] MongoDB installed and running (`mongosh`)
- [ ] **If using VS Code:** Java Extension Pack installed
- [ ] Project compiled (`mvn clean compile`)
- [ ] Application runs (`mvn exec:java -Dexec.mainClass="com.app.Main"`)

That's it! Enjoy your Student Management System! 🎉

