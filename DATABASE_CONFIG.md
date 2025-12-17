# Database Configuration Guide

## Default Configuration

The application uses these default MongoDB settings:

- **Host**: localhost
- **Port**: 27017
- **Database**: studentdb
- **Collection**: students

## Changing Database Settings

If you need to connect to a different MongoDB instance, edit the file:
`src/main/java/com/app/config/MongoDBConnection.java`

### Examples

**1. MongoDB on a different port:**
```java
private static final String CONNECTION_STRING = "mongodb://localhost:27018";
```

**2. MongoDB on a remote server:**
```java
private static final String CONNECTION_STRING = "mongodb://192.168.1.100:27017";
```

**3. MongoDB Atlas (Cloud):**
```java
private static final String CONNECTION_STRING = 
    "mongodb+srv://username:password@cluster0.mongodb.net/studentdb?retryWrites=true&w=majority";
```

**4. MongoDB with authentication:**
```java
private static final String CONNECTION_STRING = 
    "mongodb://username:password@localhost:27017/studentdb?authSource=admin";
```

**5. Change database name:**
```java
private static final String DATABASE_NAME = "myschooldb";
```

## MongoDB Connection String Format

```
mongodb://[username:password@]host[:port][/database][?options]
```

### Common Options:

- `authSource=admin` - Authentication database
- `retryWrites=true` - Retry write operations
- `w=majority` - Write concern
- `ssl=true` - Enable SSL/TLS

## Testing Your Configuration

After changing the configuration:

1. Rebuild the project: `mvn clean compile`
2. Run the application: `mvn exec:java -Dexec.mainClass="com.app.Main"`
3. If connection fails, check the error message in the console

## MongoDB Shell Commands

To verify your MongoDB setup:

```bash
# Connect to MongoDB
mongosh "mongodb://localhost:27017"

# Or with authentication
mongosh "mongodb://username:password@localhost:27017"

# List all databases
show dbs

# Switch to studentdb
use studentdb

# List collections
show collections

# View all students
db.students.find().pretty()
```

## Troubleshooting

**Connection timeout:**
- Check if MongoDB is running: `mongosh`
- Verify port is correct and not blocked by firewall
- Ping the MongoDB host

**Authentication failed:**
- Verify username and password
- Check authSource parameter
- Ensure user has proper permissions

**Database not found:**
- MongoDB creates databases automatically when first accessed
- No need to create the database manually
- Just ensure MongoDB is running

## Security Best Practices

For production deployments:

1. ✅ Enable authentication
2. ✅ Use SSL/TLS connections
3. ✅ Store credentials in environment variables (not in code)
4. ✅ Use strong passwords
5. ✅ Limit network access with firewall rules
6. ✅ Regularly backup your database

Example with environment variables:

```java
private static final String CONNECTION_STRING = 
    System.getenv("MONGODB_URI") != null ? 
    System.getenv("MONGODB_URI") : 
    "mongodb://localhost:27017";
```

Then set the environment variable:
- Windows: `set MONGODB_URI=mongodb://localhost:27017`
- Linux/Mac: `export MONGODB_URI=mongodb://localhost:27017`

