@echo off
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

set JFX_LIB=C:\Users\med\.m2\repository\org\openjfx
set MYSQL_JAR=C:\Users\med\.m2\repository\mysql\mysql-connector-java\8.0.27\mysql-connector-java-8.0.27.jar
set MAIL_JAR=C:\Users\med\.m2\repository\com\sun\mail\jakarta.mail\1.6.7\jakarta.mail-1.6.7.jar
set PDF_JAR=libs\itextpdf-5.5.13.3.jar
:: Add all required JFX jars to a variable for readability
set JFX_CP=%JFX_LIB%\javafx-controls\17.0.12\javafx-controls-17.0.12-win.jar;%JFX_LIB%\javafx-fxml\17.0.12\javafx-fxml-17.0.12-win.jar;%JFX_LIB%\javafx-base\17.0.12\javafx-base-17.0.12-win.jar;%JFX_LIB%\javafx-graphics\17.0.12\javafx-graphics-17.0.12-win.jar;%JFX_LIB%\javafx-web\17.0.12\javafx-web-17.0.12-win.jar;%JFX_LIB%\javafx-media\17.0.12\javafx-media-17.0.12-win.jar;%MAIL_JAR%;%PDF_JAR%

echo Cleaning old build...
if exist out (
    rmdir /s /q out
)
mkdir out

echo Compiling everything...
javac -encoding UTF-8 -d out -cp "src/main/java;%MYSQL_JAR%;%JFX_CP%" src/main/java/org/example/entities/*.java src/main/java/org/example/utils/*.java src/main/java/org/example/services/*.java src/main/java/org/example/controllers/*.java src/main/java/org/example/TransportApp.java src/main/java/org/example/Launcher.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation Failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Copying resources...
xcopy /s /y /q "src\main\resources\*" "out\"

echo Running Application...
java -cp "out;%MYSQL_JAR%;%JFX_CP%" org.example.Launcher > console_output.log 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Application crashed or stopped with error.
    type console_output.log
    pause
)
