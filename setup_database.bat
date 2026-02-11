@echo off
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
set MYSQL_JAR=C:\Users\med\.m2\repository\mysql\mysql-connector-java\8.0.27\mysql-connector-java-8.0.27.jar

echo Creating database tables...
echo.

java -cp "%MYSQL_JAR%" com.mysql.cj.jdbc.Driver -e "USE transport; SOURCE database_setup.sql" 2>nul

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Failed to run SQL automatically. Please run the SQL manually:
    echo.
    echo 1. Open MySQL Workbench or phpMyAdmin
    echo 2. Connect to your database 'transport'
    echo 3. Run the following SQL:
    echo.
    type database_setup.sql
    echo.
    pause
) else (
    echo.
    echo Database setup completed successfully!
    echo Default users created:
    echo   - User: user / user123
    echo   - Admin: admin / admin123
    echo.
    pause
)
