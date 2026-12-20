@echo off
title Personal Expense Tracker
cd /d "%~dp0"

echo Starting Personal Expense Tracker...
echo.

if not exist "out\com\expensetracker\Main.class" (
    echo Application files are missing. Please compile the project first.
    pause
    exit /b 1
)

if not exist "lib\mysql-connector-j-9.5.0.jar" (
    echo MySQL Connector is missing.
    pause
    exit /b 1
)

java -cp "out;lib\mysql-connector-j-9.5.0.jar" com.expensetracker.Main

if errorlevel 1 pause
