@echo off
echo ========================================
echo  Inventory Management System
echo ========================================
echo.
echo Compiling...
javac -encoding UTF-8 -cp "lib/sqlite-jdbc-3.36.0.3.jar" model/Product.java database/DatabaseManager.java service/InventoryService.java gui/ReportsDialog.java gui/InventoryGUI.java Main.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Compilation FAILED! Fix the errors above.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Launching application...
java -cp ".;lib/sqlite-jdbc-3.36.0.3.jar" Main
pause
