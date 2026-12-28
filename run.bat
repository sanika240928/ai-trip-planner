@echo off
javac -encoding UTF-8 -d out src\*.java
if %errorlevel% neq 0 pause & exit /b
java -cp out Main
