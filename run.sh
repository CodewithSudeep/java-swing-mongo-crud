#!/bin/bash

echo "===================================="
echo " Student Management System"
echo " Java Swing + MongoDB"
echo "===================================="
echo ""

# Check if MongoDB is running
echo "[1/3] Checking MongoDB connection..."
if mongosh --eval "db.version()" --quiet > /dev/null 2>&1; then
    echo "[OK] MongoDB is running"
else
    echo "[ERROR] MongoDB is not running!"
    echo "Please start MongoDB before running this application."
    echo "Run: sudo systemctl start mongod"
    exit 1
fi

echo ""
echo "[2/3] Building project..."
if mvn clean compile -q; then
    echo "[OK] Build successful"
else
    echo "[ERROR] Build failed!"
    exit 1
fi

echo ""
echo "[3/3] Starting application..."
echo ""
mvn exec:java -Dexec.mainClass="com.app.Main"

