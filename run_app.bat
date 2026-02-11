@echo off
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

set JFX_LIB=C:\Users\med\.m2\repository\org\openjfx
set MYSQL_JAR=C:\Users\med\.m2\repository\mysql\mysql-connector-java\8.0.27\mysql-connector-java-8.0.27.jar

echo Cleaning old build...
rmdir /s /q out 2>nul
mkdir out

echo Compiling...
javac -encoding UTF-8 -d out -cp "src/main/java;%MYSQL_JAR%;%JFX_LIB%\javafx-controls\17.0.12\javafx-controls-17.0.12-win.jar;%JFX_LIB%\javafx-fxml\17.0.12\javafx-fxml-17.0.12-win.jar;%JFX_LIB%\javafx-base\17.0.12\javafx-base-17.0.12-win.jar;%JFX_LIB%\javafx-graphics\17.0.12\javafx-graphics-17.0.12-win.jar" ^
src/main/java/org/example/entities/*.java ^
src/main/java/org/example/utils/*.java ^
src/main/java/org/example/services/*.java ^
src/main/java/org/example/controllers/*.java ^
src/main/java/org/example/TransportApp.java ^
src/main/java/org/example/Launcher.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation Failed!
    exit /b %ERRORLEVEL%
)

echo Copying resources...
xcopy /s /y /q "src\main\resources\*" "out\"

echo Running Application...
java -cp "out;%MYSQL_JAR%;%JFX_LIB%\javafx-controls\17.0.12\javafx-controls-17.0.12-win.jar;%JFX_LIB%\javafx-fxml\17.0.12\javafx-fxml-17.0.12-win.jar;%JFX_LIB%\javafx-base\17.0.12\javafx-base-17.0.12-win.jar;%JFX_LIB%\javafx-graphics\17.0.12\javafx-graphics-17.0.12-win.jar" org.example.Launcher > error.log 2>&1
type error.log
