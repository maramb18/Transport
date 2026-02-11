@echo off
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

set MYSQL_JAR=C:\Users\med\.m2\repository\mysql\mysql-connector-java\8.0.27\mysql-connector-java-8.0.27.jar

echo Compiling...
javac -d out -cp "src/main/java;%MYSQL_JAR%" ^
src/main/java/org/example/utils/DatabaseConnection.java ^
src/test/java/org/example/TestDBConnection.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation Failed!
    exit /b %ERRORLEVEL%
)

echo Running Test...
java -cp "out;%MYSQL_JAR%" org.example.TestDBConnection
