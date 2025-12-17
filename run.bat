@echo off
echo ====================================
echo  Student Management System
echo  Java Swing + MongoDB
echo ====================================
echo.

REM Check if MongoDB server (mongod) is running
echo [1/3] Checking MongoDB server...

tasklist /FI "IMAGENAME eq mongod.exe" 2>NUL | find /I /N "mongod.exe">NUL
if "%ERRORLEVEL%"=="0" (
    echo [OK] MongoDB server is running
) else (
    echo [ERROR] MongoDB server is not running!
    echo Please start MongoDB mongod.exe before running this application.
    echo.
    pause
    exit /b 1
)

echo.
echo [2/3] Building project...
call mvn clean compile -q
if %errorlevel% neq 0 (
    echo [ERROR] Build failed!
    pause
    exit /b 1
)
echo [OK] Build successful

echo.
echo [3/3] Starting application...
echo.
call mvn exec:java -Dexec.mainClass="com.app.Main"

pause

